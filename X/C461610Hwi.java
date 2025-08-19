package X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/* renamed from: X.0Hwi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461610Hwi {
    public static String LIZ;
    public static String LIZIZ;

    public static int LIZIZ(Context context) {
        boolean z;
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        int i = 0;
        while (true) {
            if (i < 15) {
                if (!Character.isWhitespace("com.oppo.market".charAt(i))) {
                    z = false;
                    break;
                }
                i++;
            } else {
                z = true;
                break;
            }
        }
        int i2 = -1;
        if (z) {
            return -1;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, "com.oppo.market", 0)) == null) {
                return -1;
            }
            i2 = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode;
            return i2;
        } catch (PackageManager.NameNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.mar10.rom4", "gappvecod", "android/content/pm/PackageManager$NameNotFoundException", ProfileManager.VERSION);
            return i2;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ug.sd.mar10.rom4", "gappvecod", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return i2;
        }
    }

    public static String LIZJ(String str) {
        BufferedReader bufferedReader;
        try {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getMethod(FetchV3Method.METHOD_GET, String.class), null, new Object[]{str});
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.mar10.rom4", "gpro4", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            try {
                Runtime runtime = Runtime.getRuntime();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getprop ");
                sb.append(str);
                bufferedReader = new BufferedReader(new InputStreamReader(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(runtime, StringBuilderCache.release(sb)).getInputStream()), 1024);
                try {
                    String line = bufferedReader.readLine();
                    bufferedReader.close();
                    try {
                        bufferedReader.close();
                        return line;
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ug.sd.mar10.rom4", "getPropByCmd", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                        return line;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.mar10.rom4", "getPropByCmd", "java/lang/Throwable", ProfileManager.VERSION);
                        if (bufferedReader == null) {
                            return null;
                        }
                        try {
                            bufferedReader.close();
                            return null;
                        } catch (Throwable th4) {
                            CatcherTrace.reportThrowable(th4, "c.b.ug.sd.mar10.rom4", "getPropByCmd", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th4);
                            return null;
                        }
                    } catch (Throwable th5) {
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                                throw th5;
                            } catch (Throwable th6) {
                                CatcherTrace.reportThrowable(th6, "c.b.ug.sd.mar10.rom4", "getPropByCmd", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th6);
                                throw th5;
                            }
                        }
                        throw th5;
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                bufferedReader = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(android.content.Context r7, java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C461610Hwi.LIZ(android.content.Context, java.lang.String):boolean");
    }
}
