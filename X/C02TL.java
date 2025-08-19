package X;

import O.O;
import android.text.TextUtils;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.02TL, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02TL {
    public static final Map<String, Field> LIZ = new HashMap();

    public static Object LIZLLL(Class<?> cls, String str) throws NoSuchFieldException, SecurityException {
        Field fieldLIZ = LIZ(cls, str);
        if (fieldLIZ == null) {
            return null;
        }
        return LIZJ(fieldLIZ, null);
    }

    public static Object LIZIZ(Object obj, String str) throws NoSuchFieldException, SecurityException {
        C02TK.LIZ(obj, "target object must not be null");
        Field fieldLIZ = LIZ(obj.getClass(), str);
        if (fieldLIZ != null) {
            return LIZJ(fieldLIZ, obj);
        }
        return null;
    }

    public static Object LIZJ(Field field, Object obj) throws SecurityException {
        if (field != null) {
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            return field.get(obj);
        }
        throw new IllegalArgumentException("The field must not be null");
    }

    public static Field LIZ(Class<?> cls, String str) throws NoSuchFieldException, SecurityException {
        Field field;
        C02TK.LIZ(cls, "The class must not be null");
        if (!TextUtils.isEmpty(str)) {
            new StringBuilder();
            String strC = O.C(cls.toString(), "#", str);
            Map<String, Field> map = LIZ;
            synchronized (map) {
                field = (Field) ((HashMap) map).get(strC);
            }
            if (field != null) {
                if (!field.isAccessible()) {
                    field.setAccessible(true);
                }
                return field;
            }
            while (cls != null) {
                try {
                    Field declaredField = cls.getDeclaredField(str);
                    if (!declaredField.isAccessible()) {
                        declaredField.setAccessible(true);
                    }
                    Map<String, Field> map2 = LIZ;
                    synchronized (map2) {
                        continue;
                        ((HashMap) map2).put(strC, declaredField);
                    }
                    return declaredField;
                } catch (NoSuchFieldException unused) {
                    cls = cls.getSuperclass();
                }
            }
            return null;
        }
        throw new IllegalArgumentException("The field name must not be blank");
    }

    public static void LJFF(Field field, Object obj, Object obj2) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        if (!field.isAccessible()) {
            field.setAccessible(true);
        }
        field.set(obj, obj2);
    }

    public static void LJ(Object obj, String str, Object obj2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        C02TK.LIZ(obj, "target object must not be null");
        Field fieldLIZ = LIZ(obj.getClass(), str);
        if (fieldLIZ != null) {
            LJFF(fieldLIZ, obj, obj2);
        }
    }
}
