package X;

import com.GlobalProxyLancet;
import com.bytedance.apm.util.ReflectException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;

/* renamed from: X.02Ot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C624002Ot {
    public final Object LIZ;
    public final Class<?> LIZIZ;
    public final boolean LIZJ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        return this.LIZ.toString();
    }

    public final Class<?> LJIIIIZZ() {
        Class<?> cls = this.LIZIZ;
        if (cls != null) {
            return cls;
        }
        if (this.LIZJ) {
            return (Class) this.LIZ;
        }
        return this.LIZ.getClass();
    }

    public C624002Ot(Class<?> cls) {
        this.LIZ = cls;
        this.LIZIZ = cls;
        this.LIZJ = true;
    }

    public C624002Ot(Object obj) {
        Class<?> cls;
        this.LIZ = obj;
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        this.LIZIZ = cls;
        this.LIZJ = false;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C624002Ot) {
            return this.LIZ.equals(((C624002Ot) obj).LIZ);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(AccessibleObject accessibleObject) throws SecurityException {
        if (!accessibleObject.isAccessible()) {
            accessibleObject.setAccessible(true);
        }
        if (accessibleObject instanceof Member) {
            Member member = (Member) accessibleObject;
            if (Modifier.isPublic(member.getModifiers())) {
                Modifier.isPublic(member.getDeclaringClass().getModifiers());
            }
        }
    }

    public final Field LIZJ(String str) {
        Class<?> clsLJIIIIZZ = LJIIIIZZ();
        try {
            Field field = clsLJIIIIZZ.getField(str);
            LIZ(field);
            return field;
        } catch (NoSuchFieldException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.ReflectionUtils", "field0", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            do {
                try {
                    Field declaredField = clsLJIIIIZZ.getDeclaredField(str);
                    LIZ(declaredField);
                    return declaredField;
                } catch (NoSuchFieldException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.apm.uti.ReflectionUtils", "field0", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                    clsLJIIIIZZ = clsLJIIIIZZ.getSuperclass();
                }
            } while (clsLJIIIIZZ != null);
            throw new ReflectException(e);
        }
    }

    public final <T> T LIZLLL(String str) {
        try {
            T t2 = (T) LIZJ(str).get(this.LIZ);
            new C624002Ot(t2);
            return t2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.ReflectionUtils", "field", "java/lang/Exception", ProfileManager.VERSION);
            throw new ReflectException(e);
        }
    }

    public static Class<?> LJIIIZ(Class<?> cls) {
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

    public final C624002Ot LIZIZ(String str, Object... objArr) {
        Method declaredMethod;
        Class<?> cls;
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj == null) {
                cls = C624102Ou.class;
            } else {
                cls = obj.getClass();
            }
            clsArr[i] = cls;
        }
        try {
            Class<?> clsLJIIIIZZ = LJIIIIZZ();
            try {
                declaredMethod = clsLJIIIIZZ.getMethod(str, clsArr);
                LIZ(declaredMethod);
            } catch (NoSuchMethodException e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.uti.ReflectionUtils", "exactMethod", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                do {
                    try {
                        declaredMethod = clsLJIIIIZZ.getDeclaredMethod(str, clsArr);
                        LIZ(declaredMethod);
                    } catch (NoSuchMethodException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.apm.uti.ReflectionUtils", "exactMethod", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                        clsLJIIIIZZ = clsLJIIIIZZ.getSuperclass();
                    }
                } while (clsLJIIIIZZ != null);
                throw new NoSuchMethodException(e.getMessage());
            }
            return LJI(this.LIZ, declaredMethod, objArr);
        } catch (NoSuchMethodException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.apm.uti.ReflectionUtils", "cal", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            try {
                return LJI(this.LIZ, LJII(str, clsArr), objArr);
            } catch (NoSuchMethodException e4) {
                CatcherTrace.reportThrowable(e4, "c.b.apm.uti.ReflectionUtils", "cal", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                throw new ReflectException(e4);
            }
        }
    }

    public final Method LJII(String str, Class<?>[] clsArr) throws NoSuchMethodException, SecurityException {
        Class<?> clsLJIIIIZZ = LJIIIIZZ();
        try {
            for (Method method : clsLJIIIIZZ.getMethods()) {
                if (LJFF(method, str, clsArr)) {
                    LIZ(method);
                    return method;
                }
            }
        } catch (NoClassDefFoundError e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.ReflectionUtils", "similarMethod", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
        }
        do {
            try {
                for (Method method2 : clsLJIIIIZZ.getDeclaredMethods()) {
                    if (LJFF(method2, str, clsArr)) {
                        LIZ(method2);
                        return method2;
                    }
                }
            } catch (NoClassDefFoundError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.apm.uti.ReflectionUtils", "similarMethod", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
            }
            clsLJIIIIZZ = clsLJIIIIZZ.getSuperclass();
        } while (clsLJIIIIZZ != null);
        throw new NoSuchMethodException("No similar method " + str + " with params " + Arrays.toString(clsArr) + " could be found on type " + LJIIIIZZ() + ".");
    }

    public static <T> T LJ(Object obj, String str) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Object[] objArr;
        Field declaredField;
        Object obj2 = obj;
        if (obj2 == null) {
            objArr = null;
        } else {
            String[] strArrSplit = str.split("[.]");
            Class<?> cls = obj2.getClass();
            objArr = new Object[2];
            int length = strArrSplit.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                String str2 = strArrSplit[i2];
                i++;
                try {
                    declaredField = cls.getDeclaredField(str2);
                    e = null;
                } catch (NoSuchFieldException e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.b.apm.uti.ReflectionUtils", "getField_", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                    declaredField = null;
                }
                if (e != null) {
                    Class<?> superclass = cls;
                    do {
                        superclass = superclass.getSuperclass();
                        if (superclass != null) {
                            try {
                                Field declaredField2 = superclass.getDeclaredField(str2);
                                try {
                                    declaredField2.setAccessible(true);
                                    declaredField = declaredField2;
                                } catch (NoSuchFieldException e2) {
                                    e = e2;
                                    CatcherTrace.reportThrowable(e, "c.b.apm.uti.ReflectionUtils", "getField_", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                                }
                            } catch (NoSuchFieldException e3) {
                                e = e3;
                            }
                        }
                    } while (superclass.getSuperclass() != null);
                    throw e;
                }
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                    objArr[0] = declaredField;
                    objArr[1] = obj2;
                    obj2 = declaredField.get(obj2);
                    if (obj2 == null) {
                        if (i < strArrSplit.length) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("can not getFieldValue as field '");
                            sb.append(str2);
                            sb.append("' value is null in '");
                            sb.append(cls.getName());
                            sb.append("'");
                            throw new IllegalAccessException(StringBuilderCache.release(sb));
                        }
                    } else {
                        cls = obj2.getClass();
                    }
                }
                i2++;
            }
        }
        if (objArr != null) {
            return (T) ((Field) objArr[0]).get(objArr[1]);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("field:");
        sb2.append(str);
        throw new NoSuchFieldException(StringBuilderCache.release(sb2));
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
            if (clsArr[i] != C624102Ou.class && !LJIIIZ(parameterTypes[i]).isAssignableFrom(LJIIIZ(clsArr[i]))) {
                return false;
            }
        }
        return true;
    }

    public static C624002Ot LJI(Object obj, Method method, Object... objArr) {
        try {
            LIZ(method);
            if (method.getReturnType() == Void.TYPE) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, objArr);
                return new C624002Ot(obj);
            }
            return new C624002Ot(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, objArr));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.uti.ReflectionUtils", "on", "java/lang/Exception", ProfileManager.VERSION);
            throw new ReflectException(e);
        }
    }
}
