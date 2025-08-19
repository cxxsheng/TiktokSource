package com.amap.api.mapcore2d;

import O.O;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes41.dex */
public class dm {
    public static final String a = "/a/";
    public static final String b = "b";
    public static final String c = "c";
    public static final String d = "d";
    public static final String e = "i";
    public static final String f = "g";
    public static final String g = "h";
    public static final String h = "e";
    public static final String i = "f";
    public static final String j = "j";

    public static String a(Context context) {
        return c(context, e);
    }

    public static void b(final Context context) {
        try {
            ExecutorService executorServiceD = Cdo.d();
            if (executorServiceD != null && !executorServiceD.isShutdown()) {
                executorServiceD.submit(new Runnable() { // from class: com.amap.api.mapcore2d.dm.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            fc.a(context);
                            dp.b(context);
                            dp.d(context);
                            dp.c(context);
                            fg.a(context);
                            fe.a(context);
                        } catch (RejectedExecutionException unused) {
                        } catch (Throwable th) {
                            Cdo.c(th, "Lg", "proL");
                        }
                    }
                });
            }
        } catch (Throwable th) {
            Cdo.c(th, "Lg", "proL");
        }
    }

    public static List<da> c(Context context) {
        List<da> listA = null;
        try {
            synchronized (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                listA = new dy(context, false).a();
            }
            return listA;
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return listA;
        }
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str) || !str.contains("uncaughtException")) {
            return false;
        }
        return true;
    }

    public static String a(Context context, String str) {
        return KevaSpAopHook.getSharedPreferences(context, "AMSKLG_CFG", 0).getString(str, "");
    }

    public static boolean a(String[] strArr, String str) {
        if (strArr != null && str != null) {
            try {
                for (String str2 : str.split("\n")) {
                    String strTrim = str2.trim();
                    if (a(strTrim)) {
                        return false;
                    }
                    if (b(strArr, strTrim)) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return false;
    }

    public static void b(Context context, String str) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "AMSKLG_CFG", 0).edit();
        editorEdit.remove(str);
        editorEdit.apply();
    }

    public static String c(Context context, String str) {
        new StringBuilder();
        return O.C(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath(), a, str);
    }

    public static boolean b(String[] strArr, String str) {
        if (strArr != null && str != null) {
            try {
                for (String str2 : strArr) {
                    str = str.trim();
                    if (str.startsWith("at ")) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str2);
                        sb.append(".");
                        if (str.contains(StringBuilderCache.release(sb)) && str.endsWith(")") && !str.contains("uncaughtException")) {
                            return true;
                        }
                    }
                }
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return false;
    }

    public static void a(Context context, String str, String str2) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "AMSKLG_CFG", 0).edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }
}
