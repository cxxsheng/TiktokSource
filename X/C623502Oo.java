package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.ReflectException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

/* renamed from: X.02Oo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C623502Oo {
    public final Object LIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        return this.LIZ.toString();
    }

    public C623502Oo(Object obj) {
        this.LIZ = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C623502Oo) {
            return this.LIZ.equals(((C623502Oo) obj).LIZ);
        }
        return false;
    }

    public static <T extends AccessibleObject> T LIZ(T t2) throws SecurityException {
        if (t2 == null) {
            return null;
        }
        if (t2 instanceof Member) {
            Member member = (Member) t2;
            if (Modifier.isPublic(member.getModifiers()) && Modifier.isPublic(member.getDeclaringClass().getModifiers())) {
                return t2;
            }
        }
        if (!t2.isAccessible()) {
            t2.setAccessible(true);
        }
        return t2;
    }

    public static Class<?> LJIIIZ(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        if (cls.isPrimitive()) {
            if (Boolean.TYPE == cls) {
                return Boolean.class;
            }
            if (Integer.TYPE == cls) {
                return Integer.class;
            }
            if (Long.TYPE == cls) {
                return Long.class;
            }
            if (Short.TYPE == cls) {
                return Short.class;
            }
            if (Byte.TYPE == cls) {
                return Byte.class;
            }
            if (Double.TYPE == cls) {
                return Double.class;
            }
            if (Float.TYPE == cls) {
                return Float.class;
            }
            if (Character.TYPE == cls) {
                return Character.class;
            }
            if (Void.TYPE == cls) {
                return Void.class;
            }
            return cls;
        }
        return cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.reflect.Method] */
    public final Method LJI(String str, Class<?>[] clsArr) throws SecurityException {
        try {
            return LIZJ(str, clsArr);
        } catch (NoSuchMethodException e) {
            String strLJIIIIZZ = ProfileManager.VERSION;
            CatcherTrace.reportThrowable(e, "c.b.fw.Reflect", "method", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            try {
                strLJIIIIZZ = LJIIIIZZ(str, clsArr);
                return strLJIIIIZZ;
            } catch (NoSuchMethodException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fw.Reflect", "method", "java/lang/NoSuchMethodException", strLJIIIIZZ);
                throw new ReflectException(e2);
            }
        }
    }

    public final C623502Oo LIZLLL(String str, Class<?>... clsArr) {
        try {
            return new C623502Oo(LJ(str, clsArr).get(this.LIZ));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.fw.Reflect", "field", "java/lang/Exception", ProfileManager.VERSION);
            throw new ReflectException(e);
        }
    }

    public final Method LIZJ(String str, Class<?>[] clsArr) throws NoSuchMethodException, SecurityException {
        Class<?>[] parameterTypes;
        Class<?> superclass = this.LIZ.getClass();
        try {
            return superclass.getMethod(str, clsArr);
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.b.fw.Reflect", "exactMethod", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            do {
                try {
                    return superclass.getDeclaredMethod(str, clsArr);
                } catch (NoSuchMethodException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.fw.Reflect", "exactMethod", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                    superclass = superclass.getSuperclass();
                }
            } while (superclass != null);
            for (Method method : this.LIZ.getClass().getMethods()) {
                if (str.equals(method.getName()) && (parameterTypes = method.getParameterTypes()) != null && parameterTypes.length == clsArr.length) {
                    return method;
                }
            }
            throw new NoSuchMethodException();
        }
    }

    public final Method LJIIIIZZ(String str, Class<?>[] clsArr) throws NoSuchMethodException, SecurityException {
        Class<?> superclass = this.LIZ.getClass();
        for (Method method : superclass.getMethods()) {
            if (LJFF(method, str, clsArr)) {
                return method;
            }
        }
        do {
            for (Method method2 : superclass.getDeclaredMethods()) {
                if (LJFF(method2, str, clsArr)) {
                    return method2;
                }
            }
            superclass = superclass.getSuperclass();
        } while (superclass != null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No similar method ");
        sb.append(str);
        sb.append(" with params ");
        sb.append(Arrays.toString(clsArr));
        sb.append(" could be found on type ");
        sb.append(this.LIZ.getClass());
        sb.append(".");
        throw new NoSuchMethodException(StringBuilderCache.release(sb));
    }

    public final Field LJ(String str, Class<?>... clsArr) {
        Class<?> superclass = this.LIZ.getClass();
        if (clsArr.length <= 0) {
            try {
                return superclass.getField(str);
            } catch (NoSuchFieldException e) {
                CatcherTrace.reportThrowable(e, "c.b.fw.Reflect", "field0", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                do {
                    try {
                        return (Field) LIZ(superclass.getDeclaredField(str));
                    } catch (NoSuchFieldException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.fw.Reflect", "field0", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        superclass = superclass.getSuperclass();
                        if (superclass != null) {
                            throw new ReflectException(e);
                        }
                    }
                } while (superclass != null);
                throw new ReflectException(e);
            }
        }
        do {
            try {
                for (Field field : superclass.getDeclaredFields()) {
                    Class<?> type = field.getType();
                    if (type != null && type.getName().equals(clsArr[0].getName()) && field.getName().equals(str)) {
                        return (Field) LIZ(field);
                    }
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.fw.Reflect", "field0", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
            superclass = superclass.getSuperclass();
        } while (superclass != null);
        throw new ReflectException("NoSuchFieldException");
    }

    public static boolean LJFF(Method method, String str, Class[] clsArr) {
        if (!method.getName().equals(str)) {
            return false;
        }
        Class<?>[] parameterTypes = method.getParameterTypes();
        if (parameterTypes.length != clsArr.length) {
            return false;
        }
        for (int i = 0; i < clsArr.length; i++) {
            if (clsArr[i] != C623602Op.class && !LJIIIZ(parameterTypes[i]).isAssignableFrom(LJIIIZ(clsArr[i]))) {
                return false;
            }
        }
        return true;
    }

    public static C623502Oo LJII(Object obj, Method method, Object... objArr) {
        try {
            LIZ(method);
            if (method.getReturnType() == Void.TYPE) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, objArr);
                return new C623502Oo(obj);
            }
            return new C623502Oo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, objArr));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.fw.Reflect", "on", "java/lang/Exception", ProfileManager.VERSION);
            throw new ReflectException(e);
        }
    }

    public final C623502Oo LIZIZ(String str, Class<?>[] clsArr, Object... objArr) throws SecurityException {
        try {
            return LJII(this.LIZ, LIZJ(str, clsArr), objArr);
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.b.fw.Reflect", "cal", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            try {
                return LJII(this.LIZ, LJIIIIZZ(str, clsArr), objArr);
            } catch (NoSuchMethodException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.fw.Reflect", "cal", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                throw new ReflectException(e2);
            }
        }
    }
}
