package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.02PN, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02PN {
    public static Class<?> LIZ;

    public static Class<?> LIZIZ() {
        Class<?> cls;
        synchronized (C02PN.class) {
            if (LIZ == null) {
                LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.pandora.ttlicense2.LicenseManager");
            }
            cls = LIZ;
        }
        return cls;
    }

    public static int LIZ(String str) {
        try {
            Class<?> clsLIZIZ = LIZIZ();
            Method declaredMethod = clsLIZIZ.getDeclaredMethod("getInstance", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
            Method declaredMethod2 = clsLIZIZ.getDeclaredMethod("checkFeatureAuth", String.class, String.class);
            declaredMethod2.setAccessible(true);
            return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod2, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, new Object[]{"live_pull", str})).intValue();
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.license.LicenseManagerClassHelper", "checkFeatureAuth", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 0;
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.vid8.liv16.license.LicenseManagerClassHelper", "checkFeatureAuth", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return 0;
        } catch (NoSuchMethodException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.vid8.liv16.license.LicenseManagerClassHelper", "checkFeatureAuth", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            return 0;
        } catch (InvocationTargetException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.vid8.liv16.license.LicenseManagerClassHelper", "checkFeatureAuth", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
            return 0;
        }
    }
}
