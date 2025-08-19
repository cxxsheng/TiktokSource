package android.ss.com.vboost.utils;

import X.C2371831HmE;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes37.dex */
public final class RomUtils {

    public enum a {
        UNKNOWN,
        SS,
        CHRY,
        XM,
        OP,
        VO,
        MZ
    }

    public static String LIZ(String str) {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(FetchV3Method.METHOD_GET, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{str});
        } catch (Exception unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to read system property ");
            sb.append(str);
            StringBuilderCache.release(sb);
            C2371831HmE.LIZIZ("RomUtils");
            return null;
        }
    }
}
