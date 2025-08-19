package X;

import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;

/* renamed from: X.02PM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02PM {
    public static final HashMap<String, Method> LIZ = new HashMap<>();
    public static boolean LIZIZ = false;

    public static Method LIZ(String str) {
        Method methodLIZ;
        HashMap<String, Method> map = LIZ;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        try {
            methodLIZ = C624402Ox.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.agilelogger.ALog"), str, new Class[]{String.class, String.class});
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon1.log3.alo1", "gref1met", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            ExceptionUtil.handleException(e);
            methodLIZ = null;
        }
        LIZ.put(str, methodLIZ);
        return methodLIZ;
    }

    public static boolean LIZIZ(Method method, String str, String str2) throws SecurityException {
        boolean z;
        if (LIZIZ) {
            z = true;
        } else {
            try {
                Method methodLIZ = C624402Ox.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.agilelogger.ALog"), "isInitSuccess", null);
                methodLIZ.setAccessible(true);
                LIZIZ = ((Boolean) methodLIZ.invoke(null, null)).booleanValue();
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.mon1.log3.alo1", "chini1", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                ExceptionUtil.handleException(e);
            } catch (IllegalAccessException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.mon1.log3.alo1", "chini1", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            } catch (InvocationTargetException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.mon1.log3.alo1", "chini1", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
            z = LIZIZ;
        }
        if (z && method != null) {
            try {
                method.invoke(null, str, str2);
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon1.log3.alo1", "inv1met", "java/lang/Throwable", ProfileManager.VERSION);
                ExceptionUtil.handleException(th);
            }
        }
        return false;
    }
}
