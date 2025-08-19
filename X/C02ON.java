package X;

import com.GlobalProxyLancet;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.02ON, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02ON {
    public static final Map<Class<?>, Class<?>> LIZ;

    static {
        HashMap map = new HashMap();
        LIZ = map;
        Class cls = Boolean.TYPE;
        map.put(Boolean.class, cls);
        map.put(Byte.class, Byte.TYPE);
        map.put(Character.class, Character.TYPE);
        map.put(Short.class, Short.TYPE);
        Class cls2 = Integer.TYPE;
        map.put(Integer.class, cls2);
        Class cls3 = Float.TYPE;
        map.put(Float.class, cls3);
        Class cls4 = Long.TYPE;
        map.put(Long.class, cls4);
        map.put(Double.class, Double.TYPE);
        map.put(cls, cls);
        Class cls5 = Byte.TYPE;
        map.put(cls5, cls5);
        Class cls6 = Character.TYPE;
        map.put(cls6, cls6);
        Class cls7 = Short.TYPE;
        map.put(cls7, cls7);
        map.put(cls2, cls2);
        map.put(cls3, cls3);
        map.put(cls4, cls4);
        Class cls8 = Double.TYPE;
        map.put(cls8, cls8);
    }

    public static Object LIZ(Object obj, Object... objArr) {
        Class[] clsArr;
        Class<?> cls;
        Class<?> cls2 = obj.getClass();
        Object[] objArr2 = null;
        if (objArr.length > 0) {
            clsArr = new Class[objArr.length];
            for (int i = 0; i < objArr.length; i++) {
                Object obj2 = objArr[i];
                if (obj2 != null) {
                    if (obj2 instanceof C02OO) {
                        clsArr[i] = null;
                    } else {
                        cls = obj2.getClass();
                    }
                } else {
                    cls = null;
                }
                clsArr[i] = cls;
            }
        } else {
            clsArr = null;
        }
        Method methodLIZIZ = LIZIZ(cls2, clsArr);
        if (objArr.length > 0) {
            Object[] objArr3 = new Object[objArr.length];
            for (int i2 = 0; i2 < objArr.length; i2++) {
                Object obj3 = objArr[i2];
                if (obj3 != null && (obj3 instanceof C02OO)) {
                    objArr3[i2] = null;
                } else {
                    objArr3[i2] = obj3;
                }
            }
            objArr2 = objArr3;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLIZIZ, obj, objArr2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Method LIZIZ(Class cls, Class... clsArr) throws NoSuchMethodException, SecurityException {
        for (Method method : cls.getDeclaredMethods()) {
            if (method.getName().equals("getInputMethodWindowVisibleHeight")) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes == 0) {
                    if (clsArr == null || clsArr.length == 0) {
                        method.setAccessible(true);
                        return method;
                    }
                } else if (clsArr == null) {
                    if (parameterTypes.length == 0) {
                        method.setAccessible(true);
                        return method;
                    }
                } else {
                    if (parameterTypes.length == clsArr.length) {
                        for (int i = 0; i < parameterTypes.length; i++) {
                            if (!parameterTypes[i].isAssignableFrom(clsArr[i])) {
                                HashMap map = (HashMap) LIZ;
                                if (!map.containsKey(parameterTypes[i]) || !map.get(parameterTypes[i]).equals(map.get(clsArr[i]))) {
                                    break;
                                }
                            }
                        }
                        method.setAccessible(true);
                        return method;
                    }
                    continue;
                }
            }
        }
        if (cls.getSuperclass() != null) {
            return LIZIZ(cls.getSuperclass(), clsArr);
        }
        throw new NoSuchMethodException();
    }
}
