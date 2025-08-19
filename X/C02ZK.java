package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.02ZK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02ZK {
    public static final Method LIZ;
    public static final Method LIZIZ;
    public static final Method LIZJ;
    public static final Method LIZLLL;
    public static final Method LJ;
    public static final HashMap<String, Method> LJFF = new HashMap<>();
    public static final Class<?>[] LJI = new Class[0];
    public static final Map<Class<?>, Class<?>> LJII;
    public static final Map<Class<?>, Class<?>> LJIIIIZZ;
    public static final Class<?>[] LJIIIZ;

    static {
        HashMap map = new HashMap();
        LJII = map;
        LJIIIIZZ = new HashMap();
        Class<?> cls = Integer.TYPE;
        Class<?> cls2 = Long.TYPE;
        Class<?> cls3 = Float.TYPE;
        LJIIIZ = new Class[]{Byte.TYPE, Short.TYPE, Character.TYPE, cls, cls2, cls3, Double.TYPE};
        try {
            LIZ = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            LIZIZ = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            LIZJ = Class.class.getDeclaredMethod("getDeclaredMethods", new Class[0]);
            LIZLLL = Class.class.getDeclaredMethod("getDeclaredConstructor", Class[].class);
            LJ = Class.class.getDeclaredMethod("forName", String.class);
            map.put(Boolean.TYPE, Boolean.class);
            map.put(Byte.TYPE, Byte.class);
            map.put(Character.TYPE, Character.class);
            map.put(Short.TYPE, Short.class);
            map.put(cls, Integer.class);
            map.put(cls2, Long.class);
            map.put(Double.TYPE, Double.class);
            map.put(cls3, Float.class);
            Class cls4 = Void.TYPE;
            map.put(cls4, cls4);
            for (Map.Entry entry : map.entrySet()) {
                Class<?> cls5 = (Class) entry.getKey();
                Class<?> cls6 = (Class) entry.getValue();
                if (!cls5.equals(cls6)) {
                    LJIIIIZZ.put(cls6, cls5);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ut.DoubleReflectUtils", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static Class<?> LJFF(String str) {
        Method method = LJ;
        if (method != null) {
            try {
                return (Class) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{str});
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pus.ut.DoubleReflectUtils", "getClass", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public static Method[] LJIIIZ(Class<?> cls) {
        if (cls != null) {
            Method method = LIZJ;
            if (method != null) {
                try {
                    return (Method[]) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, cls, new Object[0]);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pus.ut.DoubleReflectUtils", "gmet5", "java/lang/Throwable", ProfileManager.VERSION);
                    return null;
                }
            }
            return null;
        }
        throw new IllegalArgumentException("The class must not be null !!!");
    }

    public static String LJIIJ(Class<?>... clsArr) {
        StringBuilder sb = new StringBuilder("(");
        boolean z = true;
        for (Class<?> cls : clsArr) {
            if (z) {
                z = false;
            } else {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            if (cls != null) {
                sb.append(cls.getCanonicalName());
            } else {
                sb.append("null");
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public static Method LIZIZ(Class cls, Object... objArr) {
        Class<?> cls2;
        Class[] clsArr = new Class[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj != null) {
                cls2 = obj.getClass();
            } else {
                cls2 = null;
            }
            clsArr[i] = cls2;
        }
        return LIZ(cls, "enqueueNotificationWithTag", clsArr);
    }

    public static Field LIZLLL(Class<?> cls, String str) throws SecurityException {
        Field fieldLJI = LJI(cls, str);
        if (fieldLJI != null && !fieldLJI.isAccessible()) {
            fieldLJI.setAccessible(true);
        }
        return fieldLJI;
    }

    public static Object LJII(Object obj, String str) {
        try {
            Field fieldLIZLLL = LIZLLL(obj.getClass(), str);
            if (fieldLIZLLL == null) {
                return null;
            }
            return fieldLIZLLL.get(obj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ut.DoubleReflectUtils", "gfieva", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static Field LJI(Class<?> cls, String str) {
        if (cls != null) {
            Method method = LIZ;
            if (method != null) {
                try {
                    return (Field) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, cls, new Object[]{str});
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pus.ut.DoubleReflectUtils", "gfie", "java/lang/Throwable", ProfileManager.VERSION);
                    return null;
                }
            }
            return null;
        }
        throw new IllegalArgumentException("The class must not be null !!!");
    }

    public static float LJIIJJI(Class<?>[] clsArr, Class<?>[] clsArr2) {
        float f;
        Object obj;
        int length = clsArr.length;
        float f2 = 0.0f;
        for (int i = 0; i < length; i++) {
            Class<?> cls = clsArr[i];
            Class<?> cls2 = clsArr2[i];
            if (cls2.isPrimitive()) {
                if (!cls.isPrimitive()) {
                    f = 0.1f;
                    obj = ((HashMap) LJIIIIZZ).get(cls);
                } else {
                    f = 0.0f;
                    obj = cls;
                }
                int i2 = 0;
                Object obj2 = obj;
                while (obj2 != cls2) {
                    Object[] objArr = LJIIIZ;
                    if (i2 < objArr.length) {
                        if (obj2 == objArr[i2]) {
                            f += 0.1f;
                            if (i2 < objArr.length - 1) {
                                obj2 = objArr[i2 + 1];
                            }
                        }
                        i2++;
                        obj2 = obj2;
                    }
                }
            } else {
                f = 0.0f;
                Class<?> superclass = cls;
                while (true) {
                    if (superclass != null) {
                        if (cls2.equals(superclass)) {
                            break;
                        }
                        if (cls2.isInterface() && LJIIL(superclass, cls2)) {
                            f += 0.25f;
                            break;
                        }
                        f += 1.0f;
                        superclass = superclass.getSuperclass();
                    } else {
                        f += 1.5f;
                        break;
                    }
                }
            }
            f2 += f;
        }
        return f2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LJIIL(Class cls, Class cls2) {
        if (cls2 == 0) {
            return false;
        }
        if (cls == null) {
            return !cls2.isPrimitive();
        }
        if (cls.isPrimitive() && !cls2.isPrimitive() && cls.isPrimitive() && (cls = (Class) ((HashMap) LJII).get(cls)) == null) {
            return false;
        }
        if (cls2.isPrimitive() && !cls.isPrimitive() && (cls = (Class) ((HashMap) LJIIIIZZ).get(cls)) == null) {
            return false;
        }
        if (cls.equals(cls2)) {
            return true;
        }
        if (cls.isPrimitive()) {
            if (!cls2.isPrimitive()) {
                return false;
            }
            Class cls3 = Integer.TYPE;
            if (cls3.equals(cls)) {
                if (!Long.TYPE.equals(cls2) && !Float.TYPE.equals(cls2) && !Double.TYPE.equals(cls2)) {
                    return false;
                }
                return true;
            }
            Class cls4 = Long.TYPE;
            if (cls4.equals(cls)) {
                if (!Float.TYPE.equals(cls2) && !Double.TYPE.equals(cls2)) {
                    return false;
                }
                return true;
            }
            if (Boolean.TYPE.equals(cls) || Double.TYPE.equals(cls)) {
                return false;
            }
            Class cls5 = Float.TYPE;
            if (cls5.equals(cls)) {
                return Double.TYPE.equals(cls2);
            }
            if (Character.TYPE.equals(cls)) {
                if (!cls3.equals(cls2) && !cls4.equals(cls2) && !cls5.equals(cls2) && !Double.TYPE.equals(cls2)) {
                    return false;
                }
                return true;
            }
            if (Short.TYPE.equals(cls)) {
                if (!cls3.equals(cls2) && !cls4.equals(cls2) && !cls5.equals(cls2) && !Double.TYPE.equals(cls2)) {
                    return false;
                }
                return true;
            }
            if (!Byte.TYPE.equals(cls)) {
                return false;
            }
            if (!Short.TYPE.equals(cls2) && !cls3.equals(cls2) && !cls4.equals(cls2) && !cls5.equals(cls2) && !Double.TYPE.equals(cls2)) {
                return false;
            }
            return true;
        }
        return cls2.isAssignableFrom(cls);
    }

    public static Method LJ(Class<?> cls, String str, Class<?>... clsArr) throws SecurityException {
        Method methodLJIIIIZZ = LJIIIIZZ(cls, str, clsArr);
        if (methodLJIIIIZZ != null && !methodLJIIIIZZ.isAccessible()) {
            methodLJIIIIZZ.setAccessible(true);
        }
        return methodLJIIIIZZ;
    }

    public static Method LJIIIIZZ(Class<?> cls, String str, Class<?>... clsArr) {
        if (cls != null) {
            Method method = LIZIZ;
            if (method != null) {
                try {
                    return (Method) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, cls, new Object[]{str, clsArr});
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pus.ut.DoubleReflectUtils", "gmet", "java/lang/Throwable", ProfileManager.VERSION);
                    return null;
                }
            }
            return null;
        }
        throw new IllegalArgumentException("The class must not be null !!!");
    }

    public static Method LIZJ(Class<?> cls, String str, Class<?>... clsArr) {
        new StringBuilder();
        String strC = O.C(cls.getName(), '#', str, LJIIJ(clsArr), "#exact");
        HashMap<String, Method> map = LJFF;
        if (map.containsKey(strC)) {
            Method method = map.get(strC);
            if (method != null) {
                return method;
            }
            throw new NoSuchMethodError(strC);
        }
        try {
            Method methodLJIIIIZZ = LJIIIIZZ(cls, str, clsArr);
            methodLJIIIIZZ.setAccessible(true);
            map.put(strC, methodLJIIIIZZ);
            return methodLJIIIIZZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ut.DoubleReflectUtils", "findExactMethod", "java/lang/Throwable", ProfileManager.VERSION);
            LJFF.put(strC, null);
            throw new NoSuchMethodError(strC);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x006f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.reflect.Method LIZ(java.lang.Class<?> r13, java.lang.String r14, java.lang.Class<?>... r15) throws java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C02ZK.LIZ(java.lang.Class, java.lang.String, java.lang.Class[]):java.lang.reflect.Method");
    }
}
