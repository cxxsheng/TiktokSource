package com.amap.api.mapcore2d;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes41.dex */
public class bg {
    public static bg a;
    public static SharedPreferences b;

    public static bg a() {
        if (a == null) {
            a = new bg();
        }
        return a;
    }

    public static String a(String str) {
        return b.getString(str, null);
    }

    public static void a(Context context) {
        a = new bg();
        b = KevaSpAopHook.getSharedPreferences(context, "amap_preferences", 0);
    }

    public static void b(String str, boolean z) {
        SharedPreferences sharedPreferences = b;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putBoolean(str, z).commit();
        }
    }

    public int a(String str, int i) {
        return b.getInt(str, i);
    }

    public static String a(String str, String str2) {
        return b.getString(str, str2);
    }

    public void b(String str, int i) {
        SharedPreferences.Editor editorEdit = b.edit();
        editorEdit.putInt(str, i);
        editorEdit.commit();
    }

    public static boolean a(String str, boolean z) {
        return b.getBoolean(str, z);
    }

    public void b(String str, String str2) {
        SharedPreferences.Editor editorEdit = b.edit();
        editorEdit.putString(str, str2);
        editorEdit.commit();
    }
}
