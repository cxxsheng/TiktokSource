package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.02OY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02OY {
    public static Field LIZ(Class<?> cls, String str) {
        try {
            Field field = (Field) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredField", String.class), cls, new Object[]{str});
            field.setAccessible(true);
            return field;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pla.horae.com.DoubleReflectTool", "gfie", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static Method LIZIZ(Class<?> cls, String str, Class<?>... clsArr) {
        try {
            Method method = (Method) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class), cls, new Object[]{str, clsArr});
            method.setAccessible(true);
            return method;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pla.horae.com.DoubleReflectTool", "gmet", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }
}
