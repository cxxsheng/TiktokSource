package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import java.lang.reflect.Method;

/* renamed from: X.0H5K, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H5K {
    public static Method LIZ;

    public static int LIZIZ(String str, int i) {
        try {
            return Integer.parseInt(LIZ(str, Integer.toString(i)));
        } catch (Exception unused) {
            return i;
        }
    }

    public static String LIZ(String str, String str2) {
        try {
            if (LIZ == null) {
                LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getMethod(FetchV3Method.METHOD_GET, String.class, String.class);
            }
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZ, null, new Object[]{str, str2});
        } catch (Exception unused) {
            return str2;
        }
    }
}
