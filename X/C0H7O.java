package X;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.FileReader;
import java.lang.reflect.Method;

/* renamed from: X.0H7O, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H7O {
    public static boolean LIZJ() {
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            return true;
        }
        return false;
    }

    public static String LIZ() {
        BufferedReader bufferedReader;
        if (Build.VERSION.SDK_INT >= 28) {
            return Application.getProcessName();
        }
        try {
            Method method = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.ActivityThread").getMethod("currentProcessName", new Class[0]);
            method.setAccessible(true);
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[0]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.agilelogger.uti4", "getProcessName", "java/lang/Exception", ProfileManager.VERSION);
            try {
                try {
                    bufferedReader = new BufferedReader(new FileReader("/proc/self/cmdline"));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.agilelogger.uti4", "getProcessName", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
                try {
                    String line = bufferedReader.readLine();
                    if (!TextUtils.isEmpty(line)) {
                        String strTrim = line.trim();
                        if (!TextUtils.isEmpty(strTrim)) {
                            try {
                                bufferedReader.close();
                                return strTrim;
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.a.agilelogger.uti4", "getProcessName", "java/lang/Exception", ProfileManager.VERSION);
                                return strTrim;
                            }
                        }
                    }
                    bufferedReader.close();
                    return null;
                } catch (Exception e4) {
                    e = e4;
                    CatcherTrace.reportThrowable(e, "c.s.a.agilelogger.uti4", "getProcessName", "java/lang/Exception", ProfileManager.VERSION);
                    if (bufferedReader != null) {
                        bufferedReader.close();
                        return null;
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                            throw th;
                        } catch (Exception e5) {
                            CatcherTrace.reportThrowable(e5, "c.s.a.agilelogger.uti4", "getProcessName", "java/lang/Exception", ProfileManager.VERSION);
                            throw th;
                        }
                    }
                    throw th;
                }
            } catch (Exception e6) {
                e = e6;
                bufferedReader = null;
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        }
    }

    public static boolean LIZIZ(Context context) {
        String strLIZ = LIZ();
        if (strLIZ == null || strLIZ.contains(Constants.COLON_SEPARATOR)) {
            return false;
        }
        if (!strLIZ.equals(context.getPackageName()) && !strLIZ.equals(context.getApplicationInfo().processName)) {
            return false;
        }
        return true;
    }
}
