package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;

/* renamed from: X.02PK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02PK {
    public static Field LIZ(Object obj, String str) throws NoSuchFieldException, SecurityException {
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Field declaredField = superclass.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                    return declaredField;
                }
                return declaredField;
            } catch (NoSuchFieldException e) {
                CatcherTrace.reportThrowable(e, "c.b.hot3.ru.ut.ref14", "finfie", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            }
        }
        throw new NoSuchFieldException("Field " + str + " not found in " + obj.getClass());
    }

    public static Method LIZIZ(Object obj, Class... clsArr) throws NoSuchMethodException, SecurityException {
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Method declaredMethod = superclass.getDeclaredMethod("makePathElements", clsArr);
                if (!declaredMethod.isAccessible()) {
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                }
                return declaredMethod;
            } catch (NoSuchMethodException e) {
                CatcherTrace.reportThrowable(e, "c.b.hot3.ru.ut.ref14", "finmet", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            }
        }
        throw new NoSuchMethodException("Method makePathElements with parameters " + Arrays.asList(clsArr) + " not found in " + obj.getClass());
    }
}
