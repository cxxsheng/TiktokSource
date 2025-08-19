package X;

import O.O;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.02Us, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C639502Us {
    public static Field[] LIZ(Class<?> cls) {
        try {
            return (Field[]) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredFields", new Class[0]), cls, new Object[0]);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            CatcherTrace.reportThrowable(e, "c.b.cat15.ut.DoubleReflectHelper", "getDeclaredFields", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            C14RF.LIZIZ("Cathy", O.C("getDeclaredFields  ", cls.getSimpleName(), " fail"), e);
            return null;
        }
    }

    public static Field LIZJ(Class<?> cls, String str) {
        try {
            Field field = (Field) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredField", String.class), cls, new Object[]{str});
            field.setAccessible(true);
            return field;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cat15.ut.DoubleReflectHelper", "getFieldInner", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getFieldInner ");
            sb.append(cls.getSimpleName());
            sb.append("#");
            sb.append(str);
            sb.append("fail");
            C14RF.LIZIZ("Cathy", StringBuilderCache.release(sb), th);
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
                CatcherTrace.reportThrowable(th, "c.b.cat15.ut.DoubleReflectHelper", "gfie", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        new StringBuilder();
        String strC = O.C(cls.toString(), "#", str);
        Map<String, Field> map = C639602Ut.LIZ;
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
                Map<String, Field> map2 = C639602Ut.LIZ;
                synchronized (map2) {
                    ((HashMap) map2).put(strC, declaredField);
                }
                return declaredField;
            } catch (NoSuchFieldException e) {
                CatcherTrace.reportThrowable(e, "c.b.cat15.ut.FieldUtils", "gfie", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                cls = cls.getSuperclass();
            }
        }
        return null;
    }

    public static Method LIZLLL(Class<?> cls, String str, Class<?>... clsArr) {
        try {
            Method method = (Method) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class), cls, new Object[]{str, clsArr});
            method.setAccessible(true);
            return method;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cat15.ut.DoubleReflectHelper", "getMethodInner", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getMethodInner ");
            sb.append(cls.getSimpleName());
            sb.append("#");
            sb.append(str);
            sb.append("() fail");
            C14RF.LIZIZ("Cathy", StringBuilderCache.release(sb), th);
            return null;
        }
    }
}
