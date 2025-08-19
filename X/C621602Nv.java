package X;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.02Nv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C621602Nv {
    public static final Map<Class<?>, Class<?>> LIZ;

    static {
        HashMap map = new HashMap();
        LIZ = map;
        map.put(Boolean.class, Boolean.TYPE);
        map.put(Byte.class, Byte.TYPE);
        map.put(Character.class, Character.TYPE);
        map.put(Short.class, Short.TYPE);
        map.put(Integer.class, Integer.TYPE);
        map.put(Long.class, Long.TYPE);
        map.put(Double.class, Double.TYPE);
        map.put(Float.class, Float.TYPE);
    }

    public static Object LIZ(Object obj, Method method) {
        if (obj != null) {
            return obj;
        }
        Class<?> returnType = method.getReturnType();
        boolean zIsPrimitive = returnType.isPrimitive();
        Object obj2 = returnType;
        if (!zIsPrimitive) {
            Object obj3 = ((HashMap) LIZ).get(returnType);
            obj2 = obj3;
            if (obj3 == null) {
                return null;
            }
        }
        if (obj2 == Boolean.TYPE) {
            return Boolean.FALSE;
        }
        if (obj2 == Void.TYPE) {
            return new Object();
        }
        return 0;
    }
}
