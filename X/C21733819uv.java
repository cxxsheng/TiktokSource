package X;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.19uv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21733819uv {
    public static Object LIZLLL(Field field, Object obj) throws IllegalAccessException, IllegalArgumentException {
        Object obj2 = null;
        if (field == null) {
            return null;
        }
        try {
            obj2 = field.get(obj);
            return obj2;
        } catch (Exception unused) {
            return obj2;
        }
    }

    public static Constructor<?> LIZ(Class cls, Class<?>... clsArr) {
        Constructor<?> declaredConstructor;
        Constructor<?> constructor = null;
        try {
            declaredConstructor = cls.getDeclaredConstructor(clsArr);
            try {
                declaredConstructor.setAccessible(true);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            declaredConstructor = null;
        }
        if (declaredConstructor != null) {
            return declaredConstructor;
        }
        try {
            Method method = C21733919uw.LIZJ;
            if (method != null) {
                try {
                    constructor = (Constructor) method.invoke(cls, clsArr);
                } catch (Throwable unused3) {
                }
            }
            try {
                constructor.setAccessible(true);
                return constructor;
            } catch (Throwable unused4) {
                return constructor;
            }
        } catch (Throwable unused5) {
            return declaredConstructor;
        }
    }

    public static Field LIZIZ(Class cls, String str) {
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
                Method method = C21733919uw.LIZ;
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

    public static Method LIZJ(Class cls, String str, Class<?>... clsArr) {
        Method declaredMethod;
        Method method = null;
        try {
            declaredMethod = cls.getDeclaredMethod(str, clsArr);
            try {
                declaredMethod.setAccessible(true);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            declaredMethod = null;
        }
        if (declaredMethod != null) {
            return declaredMethod;
        }
        try {
            Method method2 = C21733919uw.LIZIZ;
            if (method2 != null) {
                try {
                    method = (Method) method2.invoke(cls, str, clsArr);
                } catch (Throwable unused3) {
                }
            }
            try {
                method.setAccessible(true);
                return method;
            } catch (Throwable unused4) {
                return method;
            }
        } catch (Throwable unused5) {
            return declaredMethod;
        }
    }
}
