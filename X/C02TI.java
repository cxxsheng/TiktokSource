package X;

import android.text.TextUtils;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.02TI, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02TI {
    public static final Map<String, Method> LIZ = new HashMap();
    public static final HashMap<Class<?>, Class<?>> LIZIZ;

    static {
        HashMap<Class<?>, Class<?>> map = new HashMap<>();
        LIZIZ = map;
        map.put(Boolean.TYPE, Boolean.class);
        map.put(Byte.TYPE, Byte.class);
        map.put(Character.TYPE, Character.class);
        map.put(Short.TYPE, Short.class);
        map.put(Integer.TYPE, Integer.class);
        map.put(Long.TYPE, Long.class);
        map.put(Double.TYPE, Double.class);
        map.put(Float.TYPE, Float.class);
        map.put(Void.TYPE, Void.class);
    }

    public static int LIZIZ(Method method, Class<?> cls) {
        Class<?>[] parameterTypes;
        if (method != null && (parameterTypes = method.getParameterTypes()) != null && parameterTypes.length > 0) {
            for (int i = 0; i < parameterTypes.length; i++) {
                if (TextUtils.equals(cls.getName(), parameterTypes[i].getName())) {
                    return i;
                }
            }
            return -1;
        }
        return -1;
    }

    public static Object LIZLLL(Object obj, String str, Object... objArr) {
        if (objArr.length == 0) {
            objArr = C02TJ.LIZ;
        }
        return LJ(obj, str, objArr, C02TJ.LIZ(objArr));
    }

    public static Object LJFF(Class cls, String str, Object... objArr) throws NoSuchMethodException, SecurityException {
        if (objArr.length == 0) {
            objArr = C02TJ.LIZ;
        }
        Class<?>[] clsArrLIZ = C02TJ.LIZ(objArr);
        if (clsArrLIZ.length == 0) {
            clsArrLIZ = C02TJ.LIZIZ;
        }
        if (objArr.length == 0) {
            objArr = C02TJ.LIZ;
        }
        Method methodLIZ = LIZ(cls, str, clsArrLIZ);
        if (methodLIZ == null) {
            return null;
        }
        return methodLIZ.invoke(null, objArr);
    }

    public static <T> T LIZJ(Class<T> cls, Object[] objArr, Class<?>[] clsArr) throws NoSuchMethodException, SecurityException {
        Constructor<T> declaredConstructor;
        if (objArr.length == 0) {
            objArr = C02TJ.LIZ;
        }
        if (clsArr.length == 0) {
            clsArr = C02TJ.LIZIZ;
        }
        C02TK.LIZ(cls, "class cannot be null");
        try {
            declaredConstructor = cls.getDeclaredConstructor(clsArr);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
        } catch (NoSuchMethodException unused) {
            declaredConstructor = null;
        }
        if (declaredConstructor == null) {
            return null;
        }
        return declaredConstructor.newInstance(objArr);
    }

    public static Method LIZ(Class<?> cls, String str, Class<?>... clsArr) throws NoSuchMethodException, SecurityException {
        Method declaredMethod;
        Method[] declaredMethods;
        Class<?>[] parameterTypes;
        boolean zIsAssignableFrom;
        C02TK.LIZ(cls, "The class must not be null");
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb = new StringBuilder();
            sb.append(cls.toString());
            sb.append("#");
            sb.append(str);
            if (clsArr.length > 0) {
                for (Class<?> cls2 : clsArr) {
                    sb.append(cls2.toString());
                    sb.append("#");
                }
            } else {
                sb.append(Void.class.toString());
            }
            String string = sb.toString();
            Map<String, Method> map = LIZ;
            synchronized (map) {
                declaredMethod = (Method) ((HashMap) map).get(string);
            }
            if (declaredMethod != null) {
                if (!declaredMethod.isAccessible()) {
                    declaredMethod.setAccessible(true);
                }
                return declaredMethod;
            }
            while (cls != null) {
                try {
                    declaredMethod = cls.getDeclaredMethod(str, clsArr);
                } catch (NoSuchMethodException unused) {
                }
                if (declaredMethod == null && (declaredMethods = cls.getDeclaredMethods()) != null) {
                    for (Method method : declaredMethods) {
                        if (method != null && TextUtils.equals(method.getName(), str) && (parameterTypes = method.getParameterTypes()) != null && clsArr.length == parameterTypes.length) {
                            boolean z = true;
                            for (int i = 0; i < clsArr.length; i++) {
                                Class<?> cls3 = clsArr[i];
                                Class<?> cls4 = parameterTypes[i];
                                if (cls4 == null) {
                                    zIsAssignableFrom = false;
                                } else if (cls3 == null) {
                                    zIsAssignableFrom = !cls4.isPrimitive();
                                } else {
                                    if (cls3.isPrimitive() && !cls4.isPrimitive()) {
                                        cls3 = LIZIZ.get(cls3);
                                    }
                                    if (cls4.isPrimitive() && !cls3.isPrimitive()) {
                                        cls4 = LIZIZ.get(cls4);
                                    }
                                    zIsAssignableFrom = cls4.isAssignableFrom(cls3);
                                }
                                if (!zIsAssignableFrom) {
                                    z = false;
                                }
                            }
                            if (z) {
                                declaredMethod = method;
                            }
                        }
                    }
                }
                if (declaredMethod != null) {
                    declaredMethod.setAccessible(true);
                    Map<String, Method> map2 = LIZ;
                    synchronized (map2) {
                        ((HashMap) map2).put(string, declaredMethod);
                    }
                    return declaredMethod;
                }
                cls = cls.getSuperclass();
            }
            return null;
        }
        throw new IllegalArgumentException("The method name must not be blank");
    }

    public static Object LJ(Object obj, String str, Object[] objArr, Class<?>[] clsArr) throws NoSuchMethodException, SecurityException {
        if (clsArr.length == 0) {
            clsArr = C02TJ.LIZIZ;
        }
        if (objArr.length == 0) {
            objArr = C02TJ.LIZ;
        }
        Method methodLIZ = LIZ(obj.getClass(), str, clsArr);
        if (methodLIZ != null) {
            return methodLIZ.invoke(obj, objArr);
        }
        return null;
    }
}
