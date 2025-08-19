package X;

import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.02Pe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C625102Pe {
    public static Field LIZ(Class<?> cls, String str) {
        boolean z;
        int i = Build.VERSION.SDK_INT;
        if (i >= 28 || (i == 27 && Build.VERSION.PREVIEW_SDK_INT > 0)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                return LIZIZ(cls, str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.mon.collector.se.DoubleReflectHelper", "gfie", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        return C623902Os.LIZ(cls, str);
    }

    public static Field LIZIZ(Class<?> cls, String str) {
        try {
            Field field = (Field) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredField", String.class), cls, new Object[]{str});
            field.setAccessible(true);
            return field;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.collector.se.DoubleReflectHelper", "getFieldInner", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static Method LIZJ(Class<?> cls, String str, Class<?>... clsArr) {
        try {
            Method method = (Method) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class), cls, new Object[]{str, clsArr});
            method.setAccessible(true);
            return method;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.mon.collector.se.DoubleReflectHelper", "getMethodInner", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }
}
