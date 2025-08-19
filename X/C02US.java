package X;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.02US, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02US {
    public static Field LIZ(Class cls, String str) {
        Field declaredField;
        Field field = null;
        try {
            declaredField = cls.getDeclaredField(str);
        } catch (Throwable unused) {
            declaredField = null;
        }
        try {
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused2) {
            if (declaredField != null) {
                return declaredField;
            }
            try {
                Method method = C02UR.LIZ;
                if (method != null) {
                    try {
                        field = (Field) method.invoke(cls, str);
                    } catch (Throwable unused3) {
                    }
                }
                try {
                    field.setAccessible(true);
                    return field;
                } catch (Throwable unused4) {
                    return field;
                }
            } catch (Throwable unused5) {
                return declaredField;
            }
        }
    }
}
