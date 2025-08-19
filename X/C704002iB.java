package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02iB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C704002iB {
    public static final /* synthetic */ int LIZ = 0;

    public static Field LIZ(Object obj, String fieldName) throws SecurityException {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        Class<?> clazz = obj.getClass();
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        do {
            Field[] declaredFields = clazz.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            for (Field field : declaredFields) {
                if (Intrinsics.areEqual(field.getName(), fieldName)) {
                    field.setAccessible(true);
                    return field;
                }
            }
            clazz = clazz.getSuperclass();
        } while (clazz != null);
        return null;
    }

    public static Method LIZIZ(Object obj, String methodName, Class... parameterTypes) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(parameterTypes, "parameterTypes");
        for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
            try {
                Method declaredMethod = superclass.getDeclaredMethod(methodName, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.a.cac.com.asy.ut.ref2", "gmet", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
