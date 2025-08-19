package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* renamed from: X.0HM7, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HM7 {
    public static C0HM7 LIZ;

    public static Method LIZ(Class cls, String str, Class... clsArr) {
        try {
            return cls.getDeclaredMethod(str, clsArr);
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.b.mon.uti.unsafe.ref14", "gmet", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static Object LIZIZ(Method method, Object obj, Object... objArr) {
        if (method != null) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, objArr);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.mon.uti.unsafe.ref14", "inv1met", "java/lang/Exception", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }
        return null;
    }
}
