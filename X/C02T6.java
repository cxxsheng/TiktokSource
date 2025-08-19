package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.02T6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02T6 {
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

    public static Object LIZIZ(Class cls, String str, Object... objArr) throws NoSuchMethodException, SecurityException {
        Class<?>[] clsArr;
        Class<?> cls2;
        if (objArr.length == 0) {
            objArr = C02T9.LIZ;
        }
        if (objArr.length != 0) {
            clsArr = new Class[objArr.length];
            for (int i = 0; i < objArr.length; i++) {
                Object obj = objArr[i];
                if (obj == null) {
                    cls2 = null;
                } else {
                    cls2 = obj.getClass();
                }
                clsArr[i] = cls2;
            }
        } else {
            clsArr = C02T9.LIZIZ;
        }
        if (clsArr.length == 0) {
            clsArr = C02T9.LIZIZ;
        }
        if (objArr.length == 0) {
            objArr = C02T9.LIZ;
        }
        Method methodLIZ = LIZ(cls, str, clsArr);
        if (methodLIZ == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLIZ, null, objArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Method LIZ(Class<?> cls, String str, Class... clsArr) throws NoSuchMethodException, SecurityException {
        Method declaredMethod;
        Method[] declaredMethods;
        boolean zIsAssignableFrom;
        if (cls != null) {
            if (!TextUtils.isEmpty(str)) {
                StringBuilder sb = new StringBuilder();
                sb.append(cls.toString());
                sb.append("#");
                sb.append(str);
                if (clsArr.length > 0) {
                    for (Class cls2 : clsArr) {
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
                        if (!C02TA.LIZ() || (declaredMethod = C02T7.LIZIZ(cls, str, clsArr)) == null) {
                            declaredMethod = cls.getDeclaredMethod(str, clsArr);
                        }
                    } catch (NoSuchMethodException e) {
                        CatcherTrace.reportThrowable(e, "c.b.pla.horae.com.MethodUtils", "gacc4met", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                    }
                    if (declaredMethod == null && (declaredMethods = cls.getDeclaredMethods()) != null) {
                        for (Method method : declaredMethods) {
                            if (method != null && TextUtils.equals(method.getName(), str)) {
                                Class<?>[] parameterTypes = method.getParameterTypes();
                                if (clsArr.length == parameterTypes.length) {
                                    boolean z = true;
                                    for (int i = 0; i < clsArr.length; i++) {
                                        Class cls3 = clsArr[i];
                                        Class<?> cls4 = parameterTypes[i];
                                        if (cls4 == null) {
                                            zIsAssignableFrom = false;
                                        } else if (cls3 == null) {
                                            zIsAssignableFrom = !cls4.isPrimitive();
                                        } else {
                                            if (cls3.isPrimitive() && !cls4.isPrimitive()) {
                                                cls3 = (Class) LIZIZ.get(cls3);
                                            }
                                            boolean zIsPrimitive = cls4.isPrimitive();
                                            Class cls5 = cls4;
                                            if (zIsPrimitive) {
                                                cls5 = cls4;
                                                if (!cls3.isPrimitive()) {
                                                    cls5 = LIZIZ.get(cls4);
                                                }
                                            }
                                            zIsAssignableFrom = cls5.isAssignableFrom(cls3);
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
        throw new IllegalArgumentException("The class must not be null");
    }
}
