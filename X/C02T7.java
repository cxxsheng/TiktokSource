package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.02T7, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02T7 {
    public static Field LIZ(Class<?> cls, String str) {
        if (C02TA.LIZ()) {
            try {
                return C02OY.LIZ(cls, str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pla.horae.com.DoubleReflectHelper", "gfie", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        return C02T8.LIZ(cls, str);
    }

    public static Method LIZIZ(Class<?> cls, String str, Class<?>... clsArr) {
        if (C02TA.LIZ()) {
            try {
                return C02OY.LIZIZ(cls, str, clsArr);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pla.horae.com.DoubleReflectHelper", "gmet", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        return C02T6.LIZ(cls, str, clsArr);
    }
}
