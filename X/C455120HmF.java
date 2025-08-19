package X;

import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HmF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C455120HmF {
    public static String LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;

    public static boolean LIZIZ() {
        String str = Build.MANUFACTURER;
        if (!TextUtils.isEmpty(str) && str.toLowerCase().contains("honor")) {
            return true;
        }
        String str2 = Build.BRAND;
        if (!TextUtils.isEmpty(str2) && str2.toLowerCase().contains("honor")) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        if (!LIZJ) {
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("miui.os.Build") != null) {
                    LIZIZ = true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.use88.dat.com.uti.dev30", "ismiu", "java/lang/Exception", ProfileManager.VERSION);
            }
            LIZJ = true;
        }
        return LIZIZ;
    }

    public static boolean LJ() {
        String str = Build.BRAND;
        if (!TextUtils.isEmpty(str) && str.toLowerCase().contains("vivo")) {
            return true;
        }
        String str2 = Build.MODEL;
        if (!TextUtils.isEmpty(str2) && str2.toLowerCase().contains("vivo")) {
            return true;
        }
        String str3 = Build.MANUFACTURER;
        if (!TextUtils.isEmpty(str3) && str3.toLowerCase().contains("vivo")) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL() {
        String strTrim;
        String str = LIZ;
        if (str != null) {
            return str.equals("OPPO");
        }
        if (!TextUtils.isEmpty(LIZ("ro.miui.ui.version.name"))) {
            LIZ = "MIUI";
        } else if (!TextUtils.isEmpty(LIZ("ro.build.version.emui"))) {
            LIZ = "EMUI";
        } else if (!TextUtils.isEmpty(LIZ("ro.build.version.opporom"))) {
            LIZ = "OPPO";
        } else if (!TextUtils.isEmpty(LIZ("ro.vivo.os.version"))) {
            LIZ = "VIVO";
        } else if (!TextUtils.isEmpty(LIZ("ro.smartisan.version"))) {
            LIZ = "SMARTISAN";
        } else if (!TextUtils.isEmpty(LIZ("ro.gn.sv.version"))) {
            LIZ = "QIONEE";
        } else if (!TextUtils.isEmpty(LIZ("ro.lenovo.lvp.version"))) {
            LIZ = "LENOVO";
        } else {
            String str2 = Build.MANUFACTURER;
            String strTrim2 = "";
            if (str2 == null) {
                strTrim = "";
            } else {
                strTrim = str2.trim();
            }
            if (strTrim.toLowerCase().contains("samsung")) {
                LIZ = "samsung";
            } else {
                if (str2 != null) {
                    strTrim2 = str2.trim();
                }
                if (strTrim2.toLowerCase().contains("zte")) {
                    LIZ = "zte";
                } else if (Build.DISPLAY.toUpperCase().contains("FLYME")) {
                    LIZ = "FLYME";
                } else {
                    LIZ = str2.toUpperCase();
                }
            }
        }
        return LIZ.equals("OPPO");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0053 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r8) throws java.lang.Throwable {
        /*
            java.lang.String r6 = "1"
            java.lang.String r5 = "java/io/IOException"
            java.lang.String r4 = "gpro4"
            java.lang.String r3 = "c.b.use88.dat.com.uti.dev30"
            r7 = 0
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L49
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L49
            java.lang.String r0 = "getprop "
            r1.append(r0)     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L49
            r1.append(r8)     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L49
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L49
            java.lang.Process r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(r2, r0)     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L49
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L49
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L49
            java.io.InputStream r0 = r0.getInputStream()     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L49
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L49
            r0 = 1024(0x400, float:1.435E-42)
            r2.<init>(r1, r0)     // Catch: java.lang.Throwable -> L47 java.io.IOException -> L49
            java.lang.String r1 = r2.readLine()     // Catch: java.io.IOException -> L45 java.lang.Throwable -> L4f
            r2.close()     // Catch: java.io.IOException -> L45 java.lang.Throwable -> L4f
            r2.close()     // Catch: java.io.IOException -> L3c
            goto L44
        L3c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            return r1
        L44:
            return r1
        L45:
            r0 = move-exception
            goto L4b
        L47:
            r1 = move-exception
            goto L51
        L49:
            r0 = move-exception
            r2 = r7
        L4b:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L4f
            goto L5f
        L4f:
            r1 = move-exception
            r7 = r2
        L51:
            if (r7 == 0) goto L5e
            r7.close()     // Catch: java.io.IOException -> L57
            throw r1
        L57:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L5e:
            throw r1
        L5f:
            if (r2 == 0) goto L6c
            r2.close()     // Catch: java.io.IOException -> L65
            return r7
        L65:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r3, r4, r5, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L6c:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C455120HmF.LIZ(java.lang.String):java.lang.String");
    }
}
