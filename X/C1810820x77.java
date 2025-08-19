package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* renamed from: X.0x77, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1810820x77 {
    public static AbstractC2339021GaP LIZ(String str, C2338961GaJ c2338961GaJ, JSONObject jSONObject) {
        Method method;
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null && (method = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("create", InterfaceC1683130tnA.class, JSONObject.class)) != null) {
                return (AbstractC2339021GaP) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, null, new Object[]{c2338961GaJ, jSONObject});
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.mix27.plu.MixRenderPluginFactory", "createPluginFromRemote", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }
}
