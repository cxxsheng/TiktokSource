package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import java.lang.reflect.Method;

/* renamed from: X.02U2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02U2 {
    public static Method LIZ;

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
