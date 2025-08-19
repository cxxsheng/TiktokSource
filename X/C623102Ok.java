package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.utils.ReflectException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

/* renamed from: X.02Ok, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C623102Ok {
    public final Class<?> LIZ;
    public final Object LIZIZ;

    public C623102Ok() {
        throw null;
    }

    public final int hashCode() {
        return this.LIZIZ.hashCode();
    }

    public final String toString() {
        return String.valueOf(this.LIZIZ);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C623102Ok) {
            return this.LIZIZ.equals(((C623102Ok) obj).LIZIZ);
        }
        return false;
    }

    public static Class<?> LIZLLL(Class<?> cls) {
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

    public final Method LIZJ(Class[] clsArr) {
        Class<?> superclass = this.LIZ;
        for (Method method : superclass.getMethods()) {
            if (LIZ(method, clsArr)) {
                return method;
            }
        }
        do {
            for (Method method2 : superclass.getDeclaredMethods()) {
                if (LIZ(method2, clsArr)) {
                    return method2;
                }
            }
            superclass = superclass.getSuperclass();
        } while (superclass != null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No similar method ");
        sb.append("currentApplication");
        sb.append(" with params ");
        sb.append(Arrays.toString(clsArr));
        sb.append(" could be found on type ");
        sb.append(this.LIZ);
        sb.append(".");
        throw new NoSuchMethodException(StringBuilderCache.release(sb));
    }

    public C623102Ok(Class<?> cls, Object obj) {
        this.LIZ = cls;
        this.LIZIZ = obj;
    }

    public static boolean LIZ(Method method, Class[] clsArr) {
        if (!method.getName().equals("currentApplication")) {
            return false;
        }
        Class<?>[] parameterTypes = method.getParameterTypes();
        if (parameterTypes.length != clsArr.length) {
            return false;
        }
        for (int i = 0; i < clsArr.length; i++) {
            if (clsArr[i] != C623202Ol.class && !LIZLLL(parameterTypes[i]).isAssignableFrom(LIZLLL(clsArr[i]))) {
                return false;
            }
        }
        return true;
    }

    public static C623102Ok LIZIZ(Object obj, Method method, Object... objArr) {
        Class<?> cls;
        Class<?> cls2;
        if (method != null) {
            try {
                if ((!Modifier.isPublic(method.getModifiers()) || !Modifier.isPublic(method.getDeclaringClass().getModifiers())) && !method.isAccessible()) {
                    method.setAccessible(true);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.ut.Reflect", "on", "java/lang/Exception", ProfileManager.VERSION);
                throw new ReflectException(e);
            }
        }
        if (method.getReturnType() == Void.TYPE) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, objArr);
            if (obj == null) {
                cls2 = Object.class;
            } else {
                cls2 = obj.getClass();
            }
            return new C623102Ok(cls2, obj);
        }
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, objArr);
        if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke == null) {
            cls = Object.class;
        } else {
            cls = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.getClass();
        }
        return new C623102Ok(cls, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
    }
}
