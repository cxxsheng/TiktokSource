package X;

import O.O;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.02Pl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C625802Pl {
    public static Class<?> LIZ(String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.qmi.ref24.DoubleReflectHelper", "getClazz", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static Object LJI(Field field, Object obj) {
        if (field == null) {
            return null;
        }
        try {
            return field.get(obj);
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.qmi.ref24.DoubleReflectHelper", "readField", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static Field LIZJ(Class<?> cls, String str) {
        try {
            Field field = (Field) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredField", String.class), cls, new Object[]{str});
            field.setAccessible(true);
            return field;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.qmi.ref24.DoubleReflectHelper", "getFieldInner", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static Field LIZIZ(Class<?> cls, String str) throws NoSuchFieldException, SecurityException {
        boolean z;
        Field field;
        int i = Build.VERSION.SDK_INT;
        if (i >= 28 || (i == 27 && Build.VERSION.PREVIEW_SDK_INT > 0)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                return LIZJ(cls, str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.qmi.ref24.DoubleReflectHelper", "gfie", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        new StringBuilder();
        String strC = O.C(cls.toString(), "#", str);
        Map<String, Field> map = C625902Pm.LIZ;
        synchronized (map) {
            field = (Field) ((HashMap) map).get(strC);
        }
        if (field != null) {
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            return field;
        }
        while (cls != null) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
                Map<String, Field> map2 = C625902Pm.LIZ;
                synchronized (map2) {
                    ((HashMap) map2).put(strC, declaredField);
                }
                return declaredField;
            } catch (NoSuchFieldException e) {
                CatcherTrace.reportThrowable(e, "c.b.qmi.ref24.FieldUtils", "gfie", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    public static Method LIZLLL(Class<?> cls, String str, Class<?>... clsArr) {
        try {
            return cls.getDeclaredMethod(str, clsArr);
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.b.qmi.ref24.DoubleReflectHelper", "gmet", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static Object LJFF(Method method, Object obj, Object... objArr) {
        if (method != null) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, objArr);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.qmi.ref24.DoubleReflectHelper", "inv1met", "java/lang/Exception", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }
        return null;
    }

    public static Method LJ(Class<?> cls, String str, Class<?>... clsArr) {
        try {
            Method method = (Method) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class), cls, new Object[]{str, clsArr});
            method.setAccessible(true);
            return method;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.qmi.ref24.DoubleReflectHelper", "getMethodInner", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }
}
