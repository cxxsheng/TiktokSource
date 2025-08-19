package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.websocket.IMessageReceiveListener;
import com.bytedance.frameworks.baselib.network.http.cronet.websocket.IWsClient;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.0oA6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1466710oA6 {
    public static final /* synthetic */ int LIZ = 0;

    public static IWsClient LIZ(C2229101C6f c2229101C6f) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("org.chromium.wschannel.WsClient");
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                Object objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredConstructor(IMessageReceiveListener.class).newInstance(c2229101C6f);
                if (!(objNewInstance instanceof IWsClient)) {
                    return null;
                }
                return (IWsClient) objNewInstance;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.web3.wsc1", "trres5wscli", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return null;
    }
}
