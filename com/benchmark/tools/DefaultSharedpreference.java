package com.benchmark.tools;

import X.C1784050wPw;
import X.C2268001Dj9;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes3.dex */
public class DefaultSharedpreference {
    public static DefaultSharedpreference sInstance;
    public String sFileName;

    public DefaultSharedpreference() {
        setFileName("default_config");
    }

    private boolean checkFileName() {
        return !TextUtils.isEmpty(this.sFileName);
    }

    public static DefaultSharedpreference getInstance() {
        if (sInstance == null) {
            synchronized (DefaultSharedpreference.class) {
                if (sInstance == null) {
                    sInstance = new DefaultSharedpreference();
                }
            }
        }
        return sInstance;
    }

    public void setFileName(String str) {
        this.sFileName = str;
    }

    private boolean checkFileName(String str) {
        return !TextUtils.isEmpty(str);
    }

    public boolean getBoolean(Context context, String str) {
        return getBoolean(context, this.sFileName, str, false);
    }

    public float getFloat(Context context, String str) {
        return getFloat(context, this.sFileName, str, 0.0f);
    }

    public int getInt(Context context, String str) {
        SharedPreferences sp = getSp(context, this.sFileName);
        if (sp == null) {
            return 0;
        }
        return sp.getInt(str, 0);
    }

    public String getString(Context context, String str) {
        return getString(context, this.sFileName, str, "");
    }

    private SharedPreferences getSp(Context context, String str) {
        if (context == null || !checkFileName(str)) {
            return null;
        }
        return KevaSpAopHook.getSharedPreferences(context, str, 0);
    }

    public long getLong(Context context, String str) {
        return getLong(context, this.sFileName, str, 0L);
    }

    public static boolean Contains(String str, String str2) {
        boolean zContains = getInstance().contains(C2268001Dj9.LJIJI.LIZ, str, str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getString key: ");
        sb.append(str2);
        sb.append(",value: ");
        sb.append(zContains);
        StringBuilderCache.release(sb);
        C1784050wPw.LIZ("DefaultSharedpreference");
        return zContains;
    }

    public boolean getBoolean(Context context, String str, boolean z) {
        return getBoolean(context, this.sFileName, str, z);
    }

    public float getFloat(Context context, String str, float f) {
        return getFloat(context, this.sFileName, str, f);
    }

    public String getString(Context context, String str, String str2) {
        return getString(context, this.sFileName, str, str2);
    }

    public void setFloat(Context context, String str, float f) {
        setFloat(context, this.sFileName, str, f);
    }

    public void setString(Context context, String str, String str2) {
        setString(context, this.sFileName, str, str2);
    }

    public boolean contains(Context context, String str, String str2) {
        SharedPreferences sp = getSp(context, str);
        if (sp == null) {
            return false;
        }
        return sp.contains(str2);
    }

    public void setLong(Context context, String str, long j) {
        setLong(context, this.sFileName, str, j);
    }

    public int getInt(Context context, String str, int i) {
        SharedPreferences sp = getSp(context, this.sFileName);
        if (sp == null) {
            return 0;
        }
        return sp.getInt(str, i);
    }

    public void setInt(Context context, String str, int i) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, this.sFileName, 0).edit();
        editorEdit.putInt(str, i);
        editorEdit.apply();
    }

    public static boolean getBoolean(String str, String str2, boolean z) {
        boolean z2 = getInstance().getBoolean(C2268001Dj9.LJIJI.LIZ, str, str2, z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFloat key: ");
        sb.append(str2);
        sb.append(",value: ");
        sb.append(z2);
        StringBuilderCache.release(sb);
        C1784050wPw.LIZ("DefaultSharedpreference");
        return z2;
    }

    public static float getFloat(String str, String str2, float f) {
        float f2 = getInstance().getFloat(C2268001Dj9.LJIJI.LIZ, str, str2, f);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFloat key: ");
        sb.append(str2);
        sb.append(",value: ");
        sb.append(f2);
        StringBuilderCache.release(sb);
        C1784050wPw.LIZ("DefaultSharedpreference");
        return f2;
    }

    public static String getString(String str, String str2, String str3) {
        String string = getInstance().getString(C2268001Dj9.LJIJI.LIZ, str, str2, str3);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getString key: ");
        sb.append(str2);
        sb.append(",value: ");
        sb.append(string);
        StringBuilderCache.release(sb);
        C1784050wPw.LIZ("DefaultSharedpreference");
        return string;
    }

    public static void storeBoolean(String str, String str2, boolean z) {
        Context context = C2268001Dj9.LJIJI.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storeFloat key: ");
        sb.append(str2);
        sb.append(",value: ");
        sb.append(z);
        StringBuilderCache.release(sb);
        C1784050wPw.LIZ("DefaultSharedpreference");
        getInstance().setBoolean(context, str, str2, z);
    }

    public static void storeFloat(String str, String str2, float f) {
        Context context = C2268001Dj9.LJIJI.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storeFloat key: ");
        sb.append(str2);
        sb.append(",value: ");
        sb.append(f);
        StringBuilderCache.release(sb);
        C1784050wPw.LIZ("DefaultSharedpreference");
        getInstance().setFloat(context, str, str2, f);
    }

    public static void storeLong(String str, String str2, long j) {
        Context context = C2268001Dj9.LJIJI.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storeFloat key: ");
        sb.append(str2);
        sb.append(",value: ");
        sb.append(j);
        StringBuilderCache.release(sb);
        C1784050wPw.LIZ("DefaultSharedpreference");
        getInstance().setLong(context, str, str2, j);
    }

    public static void storeString(String str, String str2, String str3) {
        Context context = C2268001Dj9.LJIJI.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storeString key: ");
        sb.append(str2);
        sb.append(",value: ");
        sb.append(str3);
        StringBuilderCache.release(sb);
        C1784050wPw.LIZ("DefaultSharedpreference");
        getInstance().setString(context, str, str2, str3);
    }

    public long getLong(Context context, String str, long j) {
        return getLong(context, this.sFileName, str, j);
    }

    public void setBoolean(Context context, String str, boolean z) {
        SharedPreferences sp = getSp(context, this.sFileName);
        if (sp == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sp.edit();
        editorEdit.putBoolean(str, z);
        editorEdit.apply();
    }

    public static long getLong(String str, String str2, long j) {
        long j2 = getInstance().getLong(C2268001Dj9.LJIJI.LIZ, str, str2, j);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFloat key: ");
        sb.append(str2);
        sb.append(",value: ");
        sb.append(j2);
        StringBuilderCache.release(sb);
        C1784050wPw.LIZ("DefaultSharedpreference");
        return j2;
    }

    public long getLong(Context context, String str, String str2, long j) {
        SharedPreferences sp = getSp(context, str);
        if (sp == null) {
            return j;
        }
        return sp.getLong(str2, j);
    }

    public boolean getBoolean(Context context, String str, String str2, boolean z) {
        SharedPreferences sp = getSp(context, str);
        if (sp == null) {
            return z;
        }
        return sp.getBoolean(str2, z);
    }

    public float getFloat(Context context, String str, String str2, float f) {
        SharedPreferences sp = getSp(context, str);
        if (sp == null) {
            return f;
        }
        return sp.getFloat(str2, f);
    }

    public String getString(Context context, String str, String str2, String str3) {
        SharedPreferences sp = getSp(context, str);
        if (sp == null) {
            return str3;
        }
        return sp.getString(str2, str3);
    }

    public void setBoolean(Context context, String str, String str2, boolean z) {
        SharedPreferences sp = getSp(context, str);
        if (sp == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sp.edit();
        editorEdit.putBoolean(str2, z);
        editorEdit.apply();
    }

    public void setFloat(Context context, String str, String str2, float f) {
        SharedPreferences sp = getSp(context, str);
        if (sp == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sp.edit();
        editorEdit.putFloat(str2, f);
        editorEdit.apply();
    }

    public void setLong(Context context, String str, String str2, long j) {
        SharedPreferences sp = getSp(context, str);
        if (sp == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sp.edit();
        editorEdit.putLong(str2, j);
        editorEdit.apply();
    }

    public void setString(Context context, String str, String str2, String str3) {
        SharedPreferences sp = getSp(context, str);
        if (sp == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = sp.edit();
        editorEdit.putString(str2, str3);
        editorEdit.apply();
    }
}
