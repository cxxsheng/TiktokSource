package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.02ZJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02ZJ {
    public static final Method LIZ;
    public static final Method LIZIZ;
    public static final HashMap<String, Method> LIZJ = new HashMap<>();
    public static final Class<?>[] LIZLLL = new Class[0];
    public static final Map<Class<?>, Class<?>> LJ;
    public static final Map<Class<?>, Class<?>> LJFF;
    public static final Class<?>[] LJI;

    static {
        HashMap map = new HashMap();
        LJ = map;
        LJFF = new HashMap();
        Class<?> cls = Integer.TYPE;
        Class<?> cls2 = Long.TYPE;
        Class<?> cls3 = Float.TYPE;
        LJI = new Class[]{Byte.TYPE, Short.TYPE, Character.TYPE, cls, cls2, cls3, Double.TYPE};
        try {
            Class.class.getDeclaredMethod("getDeclaredField", String.class);
            LIZ = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            Class.class.getDeclaredMethod("getDeclaredMethods", new Class[0]);
            Class.class.getDeclaredMethod("getDeclaredConstructor", Class[].class);
            LIZIZ = Class.class.getDeclaredMethod("forName", String.class);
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
                    LJFF.put(cls6, cls5);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ut.DoubleReflector", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static String LJ(Class<?>... clsArr) {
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

    public static Object LIZ(Object obj, Object... objArr) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZIZ(obj.getClass(), objArr), obj, objArr);
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.all.ut.DoubleReflector", "callInstanceMethod", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            throw new IllegalAccessError(e.getMessage());
        } catch (IllegalArgumentException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.all.ut.DoubleReflector", "callInstanceMethod", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            throw e2;
        } catch (InvocationTargetException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.all.ut.DoubleReflector", "callInstanceMethod", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            throw new IllegalStateException(e3.getCause());
        }
    }

    public static Method LIZJ(Class cls, Class... clsArr) {
        new StringBuilder();
        String strC = O.C(cls.getName(), "#startService", LJ(clsArr), "#exact");
        HashMap<String, Method> map = LIZJ;
        if (map.containsKey(strC)) {
            Method method = map.get(strC);
            if (method != null) {
                return method;
            }
            throw new NoSuchMethodError(strC);
        }
        try {
            Method methodLJIIIIZZ = C02ZK.LJIIIIZZ(cls, "startService", clsArr);
            methodLJIIIIZZ.setAccessible(true);
            map.put(strC, methodLJIIIIZZ);
            return methodLJIIIIZZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ut.DoubleReflector", "findExactMethod", "java/lang/Throwable", ProfileManager.VERSION);
            LIZJ.put(strC, null);
            throw new NoSuchMethodError(strC);
        }
    }

    public static float LJFF(Class<?>[] clsArr, Class<?>[] clsArr2) {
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
                    obj = ((HashMap) LJFF).get(cls);
                } else {
                    f = 0.0f;
                    obj = cls;
                }
                int i2 = 0;
                Object obj2 = obj;
                while (obj2 != cls2) {
                    Object[] objArr = LJI;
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
                        if (cls2.isInterface() && LJI(superclass, cls2)) {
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

    /* JADX WARN: Removed duplicated region for block: B:52:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0086 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.reflect.Method LIZIZ(java.lang.Class r15, java.lang.Object... r16) throws java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C02ZJ.LIZIZ(java.lang.Class, java.lang.Object[]):java.lang.reflect.Method");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LJI(Class cls, Class cls2) {
        if (cls2 == 0) {
            return false;
        }
        if (cls == null) {
            return !cls2.isPrimitive();
        }
        if (cls.isPrimitive() && !cls2.isPrimitive() && cls.isPrimitive() && (cls = (Class) ((HashMap) LJ).get(cls)) == null) {
            return false;
        }
        if (cls2.isPrimitive() && !cls.isPrimitive() && (cls = (Class) ((HashMap) LJFF).get(cls)) == null) {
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

    public static Method LIZLLL(Class<?> cls, String str, Class<?>... clsArr) {
        if (cls != null) {
            Method method = LIZ;
            if (method != null) {
                try {
                    return (Method) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, cls, new Object[]{str, clsArr});
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.all.ut.DoubleReflector", "gmet", "java/lang/Throwable", ProfileManager.VERSION);
                    return null;
                }
            }
            return null;
        }
        throw new IllegalArgumentException("The class must not be null !!!");
    }
}
