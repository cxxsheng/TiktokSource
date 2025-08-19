package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.0IIm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C468450IIm {
    public static final Method LIZ;
    public static final Method LIZIZ;
    public static final Method LIZJ;

    static {
        try {
            for (Method method : GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getMethods()) {
                String name = method.getName();
                if (name.equals(FetchV3Method.METHOD_GET)) {
                    LIZ = method;
                } else if (!name.equals("set") && !name.equals("getLong")) {
                    if (name.equals("getInt")) {
                        LIZIZ = method;
                    } else if (name.equals("getBoolean")) {
                        LIZJ = method;
                    }
                }
            }
        } catch (ClassNotFoundException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static String LIZ(String str) {
        Method method = LIZ;
        if (method == null) {
            return "";
        }
        try {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{str, ""});
        } catch (IllegalAccessException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        } catch (IllegalArgumentException e2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return "";
        } catch (InvocationTargetException e3) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            return "";
        }
    }

    public static int LIZIZ(String str, int i) {
        Method method = LIZIZ;
        if (method == null) {
            return i;
        }
        try {
            return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{str, Integer.valueOf(i)})).intValue();
        } catch (IllegalAccessException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return i;
        } catch (IllegalArgumentException e2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return i;
        } catch (InvocationTargetException e3) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            return i;
        }
    }
}
