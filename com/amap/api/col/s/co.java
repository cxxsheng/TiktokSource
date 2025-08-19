package com.amap.api.col.s;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Arrays;

/* loaded from: classes41.dex */
public final class co {
    public static byte[] a;
    public static byte[] b;
    public String c;

    public static byte[] a(Context context, byte[] bArr) {
        try {
            return bp.b(a(context), bArr, b(context));
        } catch (Throwable unused) {
            return new byte[0];
        }
    }

    public static byte[] a(Context context) {
        if (context == null) {
            return new byte[0];
        }
        byte[] bArr = a;
        if (bArr != null && bArr.length > 0) {
            return bArr;
        }
        byte[] bytes = bk.f(context).getBytes();
        a = bytes;
        return bytes;
    }

    public static String a(Context context, String str, String str2) {
        if (context == null) {
            return "";
        }
        try {
            return bw.a(b(context, bw.d(KevaSpAopHook.getSharedPreferences(context, str, 0).getString(str2, ""))));
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void a(SharedPreferences.Editor editor, String str, boolean z) {
        try {
            editor.putBoolean(str, z);
        } catch (Throwable th) {
            cl.c(th, "csp", "setPrefsStr");
        }
    }

    public static void a(SharedPreferences.Editor editor, String str, String str2) {
        if (editor != null) {
            try {
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                    return;
                }
                editor.putString(str, str2);
            } catch (Throwable th) {
                ci.a(th, "sp", "ps");
            }
        }
    }

    public co(String str) {
        this.c = bs.a(TextUtils.isDigitsOnly(str) ? "SPUtil" : str);
    }

    public static byte[] b(Context context) {
        byte[] bArr = b;
        if (bArr != null && bArr.length > 0) {
            return bArr;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(a(context), 0, a(context).length / 2);
        b = bArrCopyOfRange;
        return bArrCopyOfRange;
    }

    public static void a(SharedPreferences.Editor editor) {
        if (editor == null) {
            return;
        }
        try {
            editor.apply();
        } catch (Throwable th) {
            ci.a(th, "sp", "cm");
        }
    }

    public static SharedPreferences.Editor a(Context context, String str) {
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return KevaSpAopHook.getSharedPreferences(context, str, 0).edit();
                }
            } catch (Throwable th) {
                ci.a(th, "sp", "ge");
            }
        }
        return null;
    }

    public static byte[] b(Context context, byte[] bArr) {
        try {
            return bp.a(a(context), bArr, b(context));
        } catch (Exception unused) {
            return new byte[0];
        }
    }

    public static void a(SharedPreferences.Editor editor, String str) {
        if (editor != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    editor.remove(str);
                }
            } catch (Throwable th) {
                ci.a(th, "sp", "rk");
            }
        }
    }

    public static void a(SharedPreferences.Editor editor, String str, int i) {
        try {
            editor.putInt(str, i);
        } catch (Throwable th) {
            cl.c(th, "csp", "putPrefsInt");
        }
    }

    public static long b(Context context, String str, String str2) {
        try {
            return KevaSpAopHook.getSharedPreferences(context, str, 0).getLong(str2, 0L);
        } catch (Throwable th) {
            cl.c(th, "csp", "glv");
            return 0L;
        }
    }

    public static void a(SharedPreferences.Editor editor, String str, long j) {
        if (editor != null && !TextUtils.isEmpty(str)) {
            try {
                editor.putLong(str, j);
            } catch (Throwable th) {
                cl.c(th, "csp", "plv");
            }
        }
    }

    public static String b(Context context, String str, String str2, String str3) {
        if (context == null) {
            return null;
        }
        try {
            return KevaSpAopHook.getSharedPreferences(context, str, 0).getString(str2, str3);
        } catch (Throwable th) {
            cl.c(th, "csp", "gsv");
            return str3;
        }
    }

    public static void a(Context context, String str, String str2, String str3) {
        if (context != null && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            try {
                SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, str, 0).edit();
                editorEdit.putString(str2, bw.g(a(context, bw.a(str3))));
                a(editorEdit);
            } catch (Throwable unused) {
            }
        }
    }

    public static boolean a(Context context, String str, String str2, boolean z) {
        try {
            return KevaSpAopHook.getSharedPreferences(context, str, 0).getBoolean(str2, z);
        } catch (Throwable th) {
            cl.c(th, "csp", "gbv");
            return z;
        }
    }

    public static int a(Context context, String str, String str2, int i) {
        try {
            return KevaSpAopHook.getSharedPreferences(context, str, 0).getInt(str2, i);
        } catch (Throwable th) {
            cl.c(th, "csp", "giv");
            return i;
        }
    }
}
