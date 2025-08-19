package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.02Pa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C624702Pa {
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

    public static Object LJ(Object obj) {
        try {
            return LJFF(obj);
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.uti.jav1", "gfie", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        } catch (NoSuchFieldException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.liv4.uti.jav1", "gfie", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return null;
        }
    }

    public static Object LJFF(Object obj) throws NoSuchFieldException, SecurityException {
        Class<?> superclass = obj.getClass();
        Field declaredField = null;
        while (declaredField == null) {
            try {
                declaredField = superclass.getDeclaredField("view");
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv4.uti.jav1", "gfieorthr2", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                superclass = superclass.getSuperclass();
            }
            if (superclass == null) {
                throw new NoSuchFieldException();
            }
        }
        declaredField.setAccessible(true);
        return declaredField.get(obj);
    }

    public static Class<?>[] LJI(Object... objArr) {
        Class<?> cls;
        if (objArr == null || objArr.length <= 0) {
            return null;
        }
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj != null) {
                if (obj instanceof C624802Pb) {
                    clsArr[i] = ((C624802Pb) obj).LIZ;
                } else {
                    cls = obj.getClass();
                }
            } else {
                cls = null;
            }
            clsArr[i] = cls;
        }
        return clsArr;
    }

    public static Object[] LJII(Object... objArr) {
        if (objArr != null && objArr.length > 0) {
            Object[] objArr2 = new Object[objArr.length];
            for (int i = 0; i < objArr.length; i++) {
                Object obj = objArr[i];
                if (obj != null && (obj instanceof C624802Pb)) {
                    objArr2[i] = ((C624802Pb) obj).LIZIZ;
                } else {
                    objArr2[i] = obj;
                }
            }
            return objArr2;
        }
        return null;
    }

    public static <T> T LJIIIIZZ(Class<?> cls) {
        Object obj;
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        if (declaredConstructors != null && declaredConstructors.length != 0) {
            Constructor<?> constructor = declaredConstructors[0];
            constructor.setAccessible(true);
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            if (parameterTypes != null && parameterTypes.length != 0) {
                Object[] objArr = new Object[parameterTypes.length];
                for (int i = 0; i < parameterTypes.length; i++) {
                    Class<?> cls2 = parameterTypes[i];
                    if (!Integer.TYPE.equals(cls2) && !Integer.class.equals(cls2) && !Byte.TYPE.equals(cls2) && !Byte.class.equals(cls2) && !Short.TYPE.equals(cls2) && !Short.class.equals(cls2) && !Long.TYPE.equals(cls2) && !Long.class.equals(cls2) && !Double.TYPE.equals(cls2) && !Double.class.equals(cls2) && !Float.TYPE.equals(cls2) && !Float.class.equals(cls2)) {
                        if (!Boolean.TYPE.equals(cls2) && !Boolean.class.equals(cls2)) {
                            if (!Character.TYPE.equals(cls2) && !Character.class.equals(cls2)) {
                                obj = null;
                            } else {
                                obj = (char) 0;
                            }
                        } else {
                            obj = Boolean.FALSE;
                        }
                    } else {
                        obj = 0;
                    }
                    objArr[i] = obj;
                }
                return (T) constructor.newInstance(objArr);
            }
            return (T) constructor.newInstance(new Object[0]);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Can't get even one available constructor for ");
        sb.append(cls);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static Object LJIIIZ(String str, Object... objArr) {
        try {
            return LJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str), LJII(objArr));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.uti.jav1", "neins1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static <T> T LJIIJ(Class<?> cls, Object... objArr) {
        Constructor<?> constructor = cls.getConstructor(LJI(objArr));
        constructor.setAccessible(true);
        return (T) constructor.newInstance(LJII(objArr));
    }

    public static <T> T LIZ(Object obj, String str, Object... objArr) {
        try {
            return (T) LIZIZ(obj, str, objArr);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.uti.jav1", "calmet", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static <T> T LIZIZ(Object obj, String str, Object... objArr) {
        return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZLLL(obj.getClass(), str, LJI(objArr)), obj, LJII(objArr));
    }

    public static void LJIIJJI(Object obj, String str, Object obj2) throws SecurityException, IllegalArgumentException {
        try {
            LJIIL(obj, str, obj2);
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.uti.jav1", "sefie", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (NoSuchFieldException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.liv4.uti.jav1", "sefie", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public static <T> T LIZJ(String str, String str2, Object... objArr) {
        try {
            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str), str2, LJI(objArr)), null, LJII(objArr));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv4.uti.jav1", "calsta3met", "java/lang/Exception", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static void LJIIL(Object obj, String str, Object obj2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Class<?> superclass = obj.getClass();
        Field declaredField = null;
        do {
            try {
                declaredField = superclass.getDeclaredField(str);
            } catch (NoSuchFieldException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv4.uti.jav1", "sefieorthr2", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                superclass = superclass.getSuperclass();
                if (superclass == null) {
                    throw new NoSuchFieldException();
                }
            }
        } while (declaredField == null);
        declaredField.setAccessible(true);
        declaredField.set(obj, obj2);
    }

    public static Method LIZLLL(Class<?> cls, String str, Class<?>... clsArr) throws NoSuchMethodException, SecurityException {
        Method[] declaredMethods = cls.getDeclaredMethods();
        if (str != null) {
            for (Method method : declaredMethods) {
                if (method.getName().equals(str)) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    if (parameterTypes == null) {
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
                return LIZLLL(cls.getSuperclass(), str, clsArr);
            }
            throw new NoSuchMethodException();
        }
        throw new NullPointerException("Method name must not be null.");
    }
}
