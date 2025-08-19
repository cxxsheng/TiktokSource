package X;

import O.O;
import android.os.Build;
import com.GlobalProxyLancet;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.02Ow, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C624302Ow {
    public static final Map<String, Field> LIZ = new HashMap();

    public static Object LIZIZ(Object obj) throws NoSuchFieldException, SecurityException {
        boolean z;
        Field declaredField;
        Class<?> superclass = obj.getClass();
        int i = Build.VERSION.SDK_INT;
        if (i >= 28 || (i == 27 && Build.VERSION.PREVIEW_SDK_INT > 0)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                declaredField = (Field) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredField", String.class), superclass, new Object[]{"mSurface"});
                declaredField.setAccessible(true);
            } catch (Throwable th) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                } catch (Throwable unused) {
                }
            }
        } else {
            new StringBuilder();
            String strC = O.C(superclass.toString(), "#mSurface");
            Map<String, Field> map = LIZ;
            synchronized (map) {
                declaredField = (Field) ((HashMap) map).get(strC);
            }
            if (declaredField != null) {
                if (!declaredField.isAccessible()) {
                    declaredField.setAccessible(true);
                }
            } else {
                while (superclass != null) {
                    try {
                        declaredField = superclass.getDeclaredField("mSurface");
                        if (!declaredField.isAccessible()) {
                            declaredField.setAccessible(true);
                        }
                        Map<String, Field> map2 = LIZ;
                        synchronized (map2) {
                            continue;
                            ((HashMap) map2).put(strC, declaredField);
                        }
                        break;
                    } catch (NoSuchFieldException unused2) {
                        superclass = superclass.getSuperclass();
                    }
                }
                declaredField = null;
            }
        }
        try {
            return declaredField.get(obj);
        } catch (IllegalAccessException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static Method LIZ(Class cls, Class... clsArr) {
        try {
            Method method = (Method) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class), cls, new Object[]{"setVivoFrameRate", clsArr});
            method.setAccessible(true);
            return method;
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }
}
