package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iY4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1250930iY4 {
    public static final /* synthetic */ int LIZ = 0;

    public static Field LIZ(Class cls, String str) throws NoSuchFieldException {
        Field declaredField = null;
        while (cls != null && (!Intrinsics.areEqual(cls.getName(), Object.class.getName()))) {
            try {
                declaredField = cls.getDeclaredField(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.route_monitor.ut.ref14", "gfie", "java/lang/Exception", ProfileManager.VERSION);
                declaredField = null;
            }
            if (declaredField != null) {
                break;
            }
            cls = cls.getSuperclass();
        }
        return declaredField;
    }

    public static Object LIZIZ(Object obj, String str) {
        try {
            Field fieldLIZ = LIZ(obj.getClass(), str);
            if (fieldLIZ != null) {
                fieldLIZ.setAccessible(true);
                return fieldLIZ.get(obj);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.ut.ref14", "getFieldValueRecursion", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
