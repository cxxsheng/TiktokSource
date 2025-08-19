package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.bdp.service.plug.network.ttnet.BdpTTNetHelper;
import com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseListener;
import com.bytedance.bdp.serviceapi.defaults.network.BdpWsClient;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.websocket.IMessageReceiveListener;
import com.bytedance.frameworks.baselib.network.http.cronet.websocket.IWsClient;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1C4H, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1C4H implements BdpNetworkService {
    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService
    public final String getLibName() {
        return "ttnet";
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService
    public BdpResponse request(Context context, BdpRequest bdpRequest) {
        throw null;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService
    public final int getNetQuality() {
        return BdpTTNetHelper.LJ();
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService
    public final String getNetType() {
        return BdpTTNetHelper.LJFF();
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService
    public final int getNetSpeed() {
        C13B7 c13b7;
        String str = BdpTTNetHelper.LIZ;
        try {
            c13b7 = TTNetInit.getNetworkQuality();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.n.ttn.bdp13", "gnet1worthr4kb", "java/lang/Exception", ProfileManager.VERSION);
            c13b7 = new C13B7();
        }
        return c13b7.LIZJ;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService
    public final void preConnect(String str) throws Exception {
        TTNetInit.preconnectUrl(str);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1C6c] */
    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService
    public final BdpWsClient createWsClient(final BdpWsClient.OnStateChangeListener onStateChangeListener) {
        try {
            final IWsClient iWsClientLIZ = LIZ(new IMessageReceiveListener() { // from class: X.1C6c
                public String LIZ;
                public String LIZIZ;

                @Override // com.bytedance.frameworks.baselib.network.http.cronet.websocket.IMessageReceiveListener
                public final void onFeedBackLog(String str) throws JSONException {
                    JSONObject jSONObjectSafeToJsonObj;
                    int iOptInt;
                    String str2;
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("bdp_BdpNetworkServiceTTNetImpl", "onFeedBackLog:", str);
                    }
                    if (onStateChangeListener == null || (iOptInt = (jSONObjectSafeToJsonObj = JsonUtils.safeToJsonObj(str)).optInt("ws_state", -1)) == -1) {
                        return;
                    }
                    if (iOptInt == 0) {
                        if (jSONObjectSafeToJsonObj.optBoolean("using_quic")) {
                            str2 = "quic";
                        } else {
                            str2 = "tcp";
                        }
                        JSONObject jSONObjectSafeToJsonObj2 = JsonUtils.safeToJsonObj(this.LIZIZ);
                        JsonUtils.safePutStr(jSONObjectSafeToJsonObj2, "__MP_RESP_HEADER", jSONObjectSafeToJsonObj.optString("response_header"));
                        JsonUtils.safePutStr(jSONObjectSafeToJsonObj2, "__MP_TRANSPORT_PROTOCOL", str2);
                        JsonUtils.safePutObj(jSONObjectSafeToJsonObj2, "__MP_LOG", jSONObjectSafeToJsonObj);
                        onStateChangeListener.onConnStateChange(4, this.LIZ, String.valueOf(jSONObjectSafeToJsonObj2));
                        return;
                    }
                    if (iOptInt == 3) {
                        onStateChangeListener.onConnStateChange(3, this.LIZ, jSONObjectSafeToJsonObj.optString("ws_error"));
                    } else {
                        if (iOptInt != 1) {
                            return;
                        }
                        onStateChangeListener.onConnStateChange(2, this.LIZ, jSONObjectSafeToJsonObj.optString("ws_error"));
                    }
                }

                @Override // com.bytedance.frameworks.baselib.network.http.cronet.websocket.IMessageReceiveListener
                public final void onMessage(byte[] bArr, int i) {
                    int i2 = 1;
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("bdp_BdpNetworkServiceTTNetImpl", "onMessage:", Integer.valueOf(i));
                    }
                    BdpWsClient.OnStateChangeListener onStateChangeListener2 = onStateChangeListener;
                    if (onStateChangeListener2 == null) {
                        return;
                    }
                    if (i != 1) {
                        if (i == 2) {
                            i2 = 2;
                        } else {
                            i2 = 0;
                        }
                    }
                    onStateChangeListener2.onMessage(bArr, i2);
                }

                @Override // com.bytedance.frameworks.baselib.network.http.cronet.websocket.IMessageReceiveListener
                public final void onConnection(int i, String str, JSONObject jSONObject) {
                    String strValueOf;
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("bdp_BdpNetworkServiceTTNetImpl", "onConnection:", Integer.valueOf(i));
                    }
                    if (onStateChangeListener == null) {
                        return;
                    }
                    if (jSONObject != null) {
                        strValueOf = String.valueOf(jSONObject);
                    } else {
                        strValueOf = "{}";
                    }
                    if (i != 4 && i != 3 && i != 2) {
                        onStateChangeListener.onConnStateChange(i, str, strValueOf);
                    } else {
                        this.LIZ = str;
                        this.LIZIZ = strValueOf;
                    }
                }
            });
            if (iWsClientLIZ == null) {
                return null;
            }
            return new BdpWsClient(iWsClientLIZ) { // from class: X.0nE6
                public final IWsClient LIZ;

                @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpWsClient
                public final boolean isConnected() {
                    return this.LIZ.isConnected();
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpWsClient
                public final void stopConnection() {
                    this.LIZ.stopConnection();
                }

                {
                    this.LIZ = iWsClientLIZ;
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpWsClient
                public final boolean sendMessage(byte[] bArr, int i) {
                    int i2;
                    try {
                        IWsClient iWsClient = this.LIZ;
                        if (i != 1) {
                            i2 = 2;
                            if (i != 2) {
                                i2 = 0;
                            }
                        } else {
                            i2 = 1;
                        }
                        return iWsClient.sendMessage(bArr, i2);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.n.ttn.bdp99", "senme", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("TmaWsClientImpl", e);
                        return false;
                    }
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpWsClient
                public final void onParameterChange(Map<String, String> map, Map<String, String> map2, List<String> list, boolean z, boolean z2) {
                    this.LIZ.onParameterChange(map, map2, list, z, z2);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpWsClient
                public final void openConnection(Map<String, String> map, Map<String, String> map2, List<String> list, boolean z, boolean z2) {
                    if (list != null && !list.isEmpty()) {
                        this.LIZ.openConnection(map, map2, list, z, z2);
                    }
                }
            };
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.se.plu1.n.ttn.bdp5", "cwscli", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static IWsClient LIZ(C2229071C6c c2229071C6c) throws IllegalAccessException, InstantiationException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("org.chromium.wschannel.WsClient");
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                Object objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredConstructor(IMessageReceiveListener.class).newInstance(c2229071C6c);
                if (!(objNewInstance instanceof IWsClient)) {
                    return null;
                }
                return (IWsClient) objNewInstance;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.se.plu1.n.ttn.bdp5", "trres5wscli", "java/lang/Throwable", ProfileManager.VERSION);
        }
        throw new ClassNotFoundException("org.chromium.wschannel.WsClient class not found");
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService
    public final void preConnect(String str, Map<String, String> map) throws Exception {
        TTNetInit.preconnectUrl(str, map);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.network.BdpNetworkService
    public final void request(final Context context, final BdpRequest bdpRequest, final BdpResponseListener bdpResponseListener) {
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).executeIO(new Runnable() { // from class: X.1C3h
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BdpResponse bdpResponseRequest = this.d.request(context, bdpRequest);
                BdpResponseListener bdpResponseListener2 = bdpResponseListener;
                if (bdpResponseListener2 != null) {
                    bdpResponseListener2.onResponse(bdpResponseRequest);
                }
            }
        });
    }
}
