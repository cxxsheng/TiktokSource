package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.compat.p.HackHelper;
import com.bytedance.mira.log.MiraLogger;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: X.02TM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02TM {
    public static final Method LIZ;
    public static final Method LIZIZ;
    public static final Method LIZJ;

    static {
        try {
            LIZ = Class.class.getDeclaredMethod("getDeclaredField", String.class);
            LIZIZ = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            LIZJ = Class.class.getDeclaredMethod("getDeclaredConstructor", Class[].class);
            Class.class.getDeclaredMethod("forName", String.class);
        } catch (Throwable th) {
            MiraLogger.LIZIZ("mira/init", "DoubleReflectorinit failed", th);
        }
    }

    public static Field LIZIZ(Class<?> cls, String str) {
        while (cls != null) {
            try {
                return (Field) LIZ.invoke(cls, str);
            } catch (Throwable unused) {
                cls = cls.getSuperclass();
            }
        }
        return HackHelper.getField(cls, str);
    }

    public static Field LIZ(Class<?> cls, String str) {
        Field field;
        C02TK.LIZ(cls, "The class must not be null !!!");
        Method method = LIZ;
        if (method != null) {
            try {
                field = (Field) method.invoke(cls, str);
            } catch (Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DoubleReflector");
                sb.append(String.format("getField %s#%s failed !!!", cls.getName(), str));
                MiraLogger.LJFF("mira", StringBuilderCache.release(sb), th);
            }
        } else {
            field = null;
        }
        if (field == null) {
            return HackHelper.getField(cls, str);
        }
        return field;
    }

    public static Method LIZJ(Class<?> cls, String str, Class<?>... clsArr) {
        Method method;
        Method method2 = LIZIZ;
        if (method2 != null) {
            try {
                method = (Method) method2.invoke(cls, str, clsArr);
            } catch (Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DoubleReflector");
                sb.append(String.format("getMethod %s#%s failed !!!", cls.getName(), str));
                MiraLogger.LJFF("mira", StringBuilderCache.release(sb), th);
            }
        } else {
            method = null;
        }
        if (method == null) {
            return HackHelper.getMethod(cls, str, clsArr);
        }
        return method;
    }
}
