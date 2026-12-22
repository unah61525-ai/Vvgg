package com.smoothui.optimizer;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.*;

import java.io.File;

public class MainActivity extends Activity {
    private final int bg = Color.rgb(10, 10, 12);
    private final int panel = Color.rgb(27, 27, 31);
    private final int yellow = Color.rgb(255, 220, 0);
    private LinearLayout root;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().getDecorView().setSystemUiVisibility(0);
        buildUi();
    }

    private void buildUi() {
        ScrollView scroll = new ScrollView(this);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(18), dp(22), dp(18), dp(24));
        root.setBackgroundColor(bg);
        scroll.addView(root);

        TextView title = text("SMOOTH UI\nOPTIMIZER", 30, yellow, true);
        title.setGravity(Gravity.CENTER);
        root.addView(title);
        TextView subtitle = text("LANCAR  •  STABIL  •  TERKONTROL", 12, Color.LTGRAY, true);
        subtitle.setGravity(Gravity.CENTER);
        root.addView(subtitle);
        space(20);

        card("OPTIMIZER LAYAR", "Terapkan skala animasi 0.5x agar transisi terasa lebih ringan.", "APPLY SMOOTH UI", v -> applySmooth());
        card("CLEAR RAM / CACHE", "Android membatasi pembersihan RAM aplikasi lain. Tombol ini membersihkan cache aplikasi ini dan membuka pengaturan penyimpanan.", "BERSIHKAN CACHE", v -> clearOwnCache());
        card("RESOLUTION CHANGER", "Preset contoh 720 × 1600. Gunakan reset untuk kembali ke resolusi bawaan.", "SET 720 × 1600", v -> setResolution());
        card("RESET RESOLUSI", "Kembalikan resolusi layar ke pengaturan sistem.", "RESET DEFAULT", v -> resetResolution());

        TextView note = text("CATATAN: Perubahan resolusi memerlukan akses shell/ADB atau Shizuku. Versi ini menyediakan antarmuka dan tombol aman; fitur sistem lanjutan belum diaktifkan.", 12, Color.LTGRAY, false);
        note.setPadding(dp(8), dp(16), dp(8), dp(8));
        root.addView(note);

        setContentView(scroll);
    }

    private void card(String heading, String desc, String action, android.view.View.OnClickListener click) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(16), dp(16), dp(16), dp(16));
        box.setBackgroundColor(panel);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.bottomMargin = dp(13);
        root.addView(box, p);

        TextView h = text(heading, 19, yellow, true);
        box.addView(h);
        TextView d = text(desc, 13, Color.WHITE, false);
        d.setPadding(0, dp(8), 0, dp(12));
        box.addView(d);
        Button b = new Button(this);
        b.setText(action);
        b.setTextColor(Color.BLACK);
        b.setTextSize(13);
        b.setAllCaps(false);
        b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(yellow));
        b.setOnClickListener(click);
        box.addView(b);
    }

    private void applySmooth() {
        // No privileged system settings are changed by this starter build.
        new AlertDialogBuilder(this).show("Smooth UI", "Untuk mengubah skala animasi sistem, aplikasi memerlukan akses Shizuku/ADB. Belum ada perubahan sistem yang dilakukan.");
    }

    private void clearOwnCache() {
        long before = folderSize(getCacheDir());
        deleteContents(getCacheDir());
        long after = folderSize(getCacheDir());
        new AlertDialogBuilder(this).show("Cache aplikasi", "Cache aplikasi ini dibersihkan. Android tidak mengizinkan aplikasi biasa menghapus cache aplikasi lain.");
    }

    private void setResolution() {
        new AlertDialogBuilder(this).show("Resolution changer", "Preset 720 × 1600 belum diterapkan. Perubahan resolusi sistem membutuhkan akses Shizuku/ADB yang belum dihubungkan pada starter build.");
    }

    private void resetResolution() {
        new AlertDialogBuilder(this).show("Reset resolusi", "Tidak ada perubahan resolusi sistem yang dibuat oleh versi ini.");
    }

    private long folderSize(File f) {
        if (f == null || !f.exists()) return 0;
        if (f.isFile()) return f.length();
        long n = 0; File[] a = f.listFiles();
        if (a != null) for (File x : a) n += folderSize(x);
        return n;
    }
    private void deleteContents(File f) {
        File[] a = f.listFiles();
        if (a != null) for (File x : a) {
            if (x.isDirectory()) { deleteContents(x); x.delete(); } else x.delete();
        }
    }
    private TextView text(String s, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(s); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }
    private void space(int h) { TextView v = new TextView(this); root.addView(v, new LinearLayout.LayoutParams(1, dp(h))); }
    private int dp(int x) { return (int)(x * getResources().getDisplayMetrics().density + 0.5f); }

    private static class AlertDialogBuilder {
        private final Activity a;
        AlertDialogBuilder(Activity a) { this.a = a; }
        void show(String title, String message) {
            new android.app.AlertDialog.Builder(a).setTitle(title).setMessage(message)
                .setPositiveButton("OK", null).show();
        }
    }
}
