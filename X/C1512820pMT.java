package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.websocket.IMessageReceiveListener;
import com.bytedance.frameworks.baselib.network.http.cronet.websocket.IWsClient;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.0pMT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1512820pMT {
    public static final String LIZ = C1512820pMT.class.getSimpleName();

    public static IWsClient LIZ(C2229111C6g c2229111C6g) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("org.chromium.wschannel.WsClient");
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                Object objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredConstructor(IMessageReceiveListener.class).newInstance(c2229111C6g);
                if (!(objNewInstance instanceof IWsClient)) {
                    return null;
                }
                return (IWsClient) objNewInstance;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xb.web3.ut.ttn3", "trres5wscli", "java/lang/Throwable", ProfileManager.VERSION);
        }
        throw new ClassNotFoundException("org.chromium.wschannel.WsClient class not found");
    }
}
