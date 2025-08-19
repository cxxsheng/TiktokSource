package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.02Ro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C631302Ro {
    public static final Class LIZ;
    public static final Object LIZIZ;

    static {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("sun.misc.Unsafe");
            LIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
            LIZIZ = LIZIZ(LIZ(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "getUnsafe", new Class[0]), null, new Object[0]);
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.fw.LiveUnsafeProxy", "<clinit>", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static long LIZJ(Field field) {
        Object objLIZIZ = LIZIZ(LIZ(LIZ, "objectFieldOffset", Field.class), LIZIZ, field);
        if (objLIZIZ == null) {
            return 0L;
        }
        return ((Long) objLIZIZ).longValue();
    }

    public static Method LIZ(Class<?> cls, String str, Class<?>... clsArr) {
        try {
            return cls.getDeclaredMethod(str, clsArr);
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.b.fw.LiveUnsafeProxy", "gmet", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static Object LIZIZ(Method method, Object obj, Object... objArr) {
        if (method != null) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, objArr);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.fw.LiveUnsafeProxy", "inv1met", "java/lang/Exception", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }
        return null;
    }

    public static void LIZLLL(Object obj, long j, Object obj2) {
        Object objLIZIZ = LIZIZ(LIZ(LIZ, "putObject", Object.class, Long.TYPE, Object.class), LIZIZ, obj, Long.valueOf(j), obj2);
        if (objLIZIZ != null) {
            ((Long) objLIZIZ).longValue();
        }
    }
}
