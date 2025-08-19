package X;

import android.os.Build;
import com.GlobalProxyLancet;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* renamed from: X.02Px, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C627002Px {
    public static final Method LIZ;
    public static final Method LIZIZ;
    public static final Method LIZJ;

    static {
        try {
            Class.class.getDeclaredMethod("getDeclaredField", String.class);
            LIZ = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
            LIZIZ = Class.class.getDeclaredMethod("getDeclaredConstructor", Class[].class);
            LIZJ = Class.class.getDeclaredMethod("forName", String.class);
        } catch (Throwable unused) {
        }
    }

    public static Class<?> LIZ(String str) {
        Method method;
        Class<?> cls;
        return (Build.VERSION.SDK_INT < 29 || (method = LIZJ) == null || (cls = (Class) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{str})) == null) ? GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str) : cls;
    }

    public static Constructor LIZIZ(Class<?> cls, Class<?>... clsArr) {
        Method method;
        Constructor constructor;
        return (Build.VERSION.SDK_INT < 29 || (method = LIZIZ) == null || (constructor = (Constructor) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, cls, new Object[]{clsArr})) == null) ? cls.getDeclaredConstructor(clsArr) : constructor;
    }

    public static Method LIZJ(Class<?> cls, String str, Class<?>... clsArr) {
        Method method;
        Method method2;
        return (Build.VERSION.SDK_INT < 29 || (method = LIZ) == null || (method2 = (Method) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, cls, new Object[]{str, clsArr})) == null) ? cls.getDeclaredMethod(str, clsArr) : method2;
    }
}
