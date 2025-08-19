package X;

import android.content.Context;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.bridge.method.abs.ConnectSocketResultModel;
import com.bytedance.android.annie.websocket.SocketManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.websocket.IMessageReceiveListener;
import com.bytedance.frameworks.baselib.network.http.cronet.websocket.IWsClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0n0e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422410n0e extends AbstractC1411100miP<C1422420n0f, ConnectSocketResultModel> {
    public final IHybridComponent a;

    public C1422410n0e(IHybridComponent iHybridComponent) {
        this.a = iHybridComponent;
    }

    public C1422410n0e(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        IHybridComponent iHybridComponent = (IHybridComponent) contextProviderFactory.provideInstance(IHybridComponent.class);
        if (iHybridComponent != null) {
            this.a = iHybridComponent;
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.1C6f] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0pGX] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, final CallContext context) {
        IHybridComponent iHybridComponent;
        String strContainerId;
        C1422420n0f params = (C1422420n0f) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZJ = params.LIZJ();
        if (strLIZJ != null && !StringsKt__StringsKt.isBlank(strLIZJ) && (iHybridComponent = this.a) != null && (strContainerId = iHybridComponent.containerId()) != null && !StringsKt__StringsKt.isBlank(strContainerId)) {
            HashMap<String, HashMap<String, ? super InterfaceC1422200n0J>> map = SocketManager.LIZ;
            final SocketManager socketManagerLIZ = C1422160n0F.LIZ();
            Context context2 = context.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "context.context");
            IHybridComponent iHybridComponent2 = this.a;
            Intrinsics.checkNotNull(iHybridComponent2);
            final String containerID = iHybridComponent2.containerId();
            String strLIZJ2 = params.LIZJ();
            Intrinsics.checkNotNull(strLIZJ2);
            C967890bBY c967890bBY = new C967890bBY(strLIZJ2, params.LIZIZ(), params.LIZ());
            final ?? r1 = new InterfaceC1509180pGb(context) { // from class: X.0pGX
                public final CallContext LIZ;

                {
                    Intrinsics.checkNotNullParameter(context, "context");
                    this.LIZ = context;
                }

                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                @Override // X.InterfaceC1509180pGb
                public final void LIZ(C1509150pGY requestState) throws JSONException {
                    Intrinsics.checkNotNullParameter(requestState, "requestState");
                    String str = requestState.LIZ;
                    switch (str.hashCode()) {
                        case -1987107780:
                            if (str.equals("onMessaged")) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("socketTaskID", requestState.LIZIZ);
                                String str2 = requestState.LIZLLL;
                                if (str2 != null) {
                                    jSONObject.put("data", str2);
                                }
                                String str3 = requestState.LJ;
                                if (str3 != null) {
                                    jSONObject.put("dataType", str3);
                                }
                                this.LIZ.sendJsEvent("socketDataReceived", jSONObject);
                                break;
                            }
                            break;
                        case -1357520532:
                            if (str.equals("closed")) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("status", "closed");
                                jSONObject2.put("socketTaskID", requestState.LIZIZ);
                                this.LIZ.sendJsEvent("socketStatusChanged", jSONObject2);
                                break;
                            }
                            break;
                        case -1281977283:
                            if (str.equals("failed")) {
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("status", "failed");
                                jSONObject3.put("message", requestState.LIZJ);
                                jSONObject3.put("socketTaskID", requestState.LIZIZ);
                                this.LIZ.sendJsEvent("socketStatusChanged", jSONObject3);
                                break;
                            }
                            break;
                        case -579210487:
                            if (str.equals("connected")) {
                                JSONObject jSONObject4 = new JSONObject();
                                jSONObject4.put("status", "connected");
                                jSONObject4.put("socketTaskID", requestState.LIZIZ);
                                this.LIZ.sendJsEvent("socketStatusChanged", jSONObject4);
                                break;
                            }
                            break;
                    }
                }
            };
            socketManagerLIZ.getClass();
            Intrinsics.checkNotNullParameter(containerID, "containerID");
            final C1430720nE3 c1430720nE3 = new C1430720nE3(context2, c967890bBY);
            try {
                IWsClient iWsClientLIZ = C1466710oA6.LIZ(new IMessageReceiveListener() { // from class: X.1C6f
                    public String LIZ;

                    @Override // com.bytedance.frameworks.baselib.network.http.cronet.websocket.IMessageReceiveListener
                    public final void onFeedBackLog(String str) throws JSONException {
                        JSONObject jSONObject;
                        String str2;
                        JSONObject jSONObject2;
                        if (c1430720nE3 == null) {
                            return;
                        }
                        try {
                            jSONObject = new JSONObject(str);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.ann.web3.wsc1", "saftjobj", "java/lang/Exception", ProfileManager.VERSION);
                            jSONObject = new JSONObject();
                        }
                        int iOptInt = jSONObject.optInt("ws_state", -1);
                        if (iOptInt == -1) {
                            return;
                        }
                        if (iOptInt == 0) {
                            if (jSONObject.optBoolean("using_quic")) {
                                str2 = "quic";
                            } else {
                                str2 = "tcp";
                            }
                            try {
                                jSONObject2 = new JSONObject(this.LIZ);
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.ann.web3.wsc1", "saftjobj", "java/lang/Exception", ProfileManager.VERSION);
                                jSONObject2 = new JSONObject();
                            }
                            try {
                                jSONObject2.put("__MP_RESP_HEADER", jSONObject.optString("response_header"));
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.a.ann.web3.wsc1", "safpustr2", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            try {
                                jSONObject2.put("__MP_TRANSPORT_PROTOCOL", str2);
                            } catch (Exception e4) {
                                CatcherTrace.reportThrowable(e4, "c.b.a.ann.web3.wsc1", "safpustr2", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            try {
                                jSONObject2.put("__MP_LOG", jSONObject);
                            } catch (JSONException e5) {
                                CatcherTrace.reportThrowable(e5, "c.b.a.ann.web3.wsc1", "safpuobj", "org/json/JSONException", ProfileManager.VERSION);
                            }
                            c1430720nE3.LIZIZ(4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                            return;
                        }
                        if (iOptInt == 1) {
                            c1430720nE3.LIZIZ(3, jSONObject.optString("ws_error"));
                        }
                    }

                    @Override // com.bytedance.frameworks.baselib.network.http.cronet.websocket.IMessageReceiveListener
                    public final void onMessage(byte[] bArr, int i) {
                        InterfaceC2229131C6i interfaceC2229131C6i = c1430720nE3;
                        if (interfaceC2229131C6i == null) {
                            return;
                        }
                        interfaceC2229131C6i.onMessage(bArr, i);
                    }

                    @Override // com.bytedance.frameworks.baselib.network.http.cronet.websocket.IMessageReceiveListener
                    public final void onConnection(int i, String str, JSONObject jSONObject) {
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                        if (c1430720nE3 == null) {
                            return;
                        }
                        if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "{}";
                        }
                        if (i != 4 && i != 3 && i != 2) {
                            c1430720nE3.LIZIZ(i, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        } else {
                            this.LIZ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                        }
                    }
                });
                if (iWsClientLIZ != null) {
                    c1430720nE3.LJ = iWsClientLIZ;
                    if (Unit.INSTANCE != null) {
                        final String string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
                        c1430720nE3.LIZJ = new InterfaceC1430740nE5(socketManagerLIZ, containerID, string, r1) { // from class: X.0pGZ
                            public final String LIZ;
                            public final String LIZIZ;
                            public final InterfaceC1509180pGb LIZJ;
                            public final /* synthetic */ SocketManager LIZLLL;

                            @Override // X.InterfaceC1430740nE5
                            public final void onClosed() {
                                this.LIZJ.LIZ(new C1509170pGa("closed", this.LIZIZ).LIZ());
                                SocketManager socketManager = this.LIZLLL;
                                String str = this.LIZ;
                                String str2 = this.LIZIZ;
                                socketManager.getClass();
                                SocketManager.LIZJ(str, str2);
                            }

                            @Override // X.InterfaceC1430740nE5
                            public final void onConnected() {
                                this.LIZJ.LIZ(new C1509170pGa("connected", this.LIZIZ).LIZ());
                            }

                            @Override // X.InterfaceC1430740nE5
                            public final void onMessage(String text) {
                                Intrinsics.checkNotNullParameter(text, "text");
                                C1509170pGa c1509170pGa = new C1509170pGa("onMessaged", this.LIZIZ);
                                InterfaceC1509180pGb interfaceC1509180pGb = this.LIZJ;
                                c1509170pGa.LIZLLL = text;
                                c1509170pGa.LJ = "string";
                                interfaceC1509180pGb.LIZ(c1509170pGa.LIZ());
                            }

                            @Override // X.InterfaceC1430740nE5
                            public final void onFailed(String reason) {
                                Intrinsics.checkNotNullParameter(reason, "reason");
                                C1509170pGa c1509170pGa = new C1509170pGa("failed", this.LIZIZ);
                                InterfaceC1509180pGb interfaceC1509180pGb = this.LIZJ;
                                c1509170pGa.LIZJ = reason;
                                interfaceC1509180pGb.LIZ(c1509170pGa.LIZ());
                                SocketManager socketManager = this.LIZLLL;
                                String str = this.LIZ;
                                String str2 = this.LIZIZ;
                                socketManager.getClass();
                                SocketManager.LIZJ(str, str2);
                            }

                            @Override // X.InterfaceC1430740nE5
                            public final void onMessage(byte[] bytes) {
                                Intrinsics.checkNotNullParameter(bytes, "bytes");
                                C1509170pGa c1509170pGa = new C1509170pGa("onMessaged", this.LIZIZ);
                                String strEncodeToString = Base64.encodeToString(bytes, 0);
                                InterfaceC1509180pGb interfaceC1509180pGb = this.LIZJ;
                                c1509170pGa.LIZLLL = strEncodeToString;
                                c1509170pGa.LJ = "base64";
                                interfaceC1509180pGb.LIZ(c1509170pGa.LIZ());
                            }

                            {
                                Intrinsics.checkNotNullParameter(containerID, "containerID");
                                Intrinsics.checkNotNullParameter(string, "socketTaskID");
                                Intrinsics.checkNotNullParameter(r1, "callback");
                                this.LIZ = containerID;
                                this.LIZIZ = string;
                                this.LIZJ = r1;
                            }
                        };
                        HashMap<String, HashMap<String, ? super InterfaceC1422200n0J>> map2 = SocketManager.LIZ;
                        synchronized (map2) {
                            if (map2.containsKey(containerID)) {
                                HashMap<String, ? super InterfaceC1422200n0J> map3 = map2.get(containerID);
                                if (map3 != null) {
                                    map3.put(string, c1430720nE3);
                                }
                            } else {
                                HashMap<String, ? super InterfaceC1422200n0J> map4 = new HashMap<>();
                                map4.put(string, c1430720nE3);
                                map2.put(containerID, map4);
                            }
                        }
                        c1430720nE3.LIZLLL();
                        ConnectSocketResultModel connectSocketResultModel = new ConnectSocketResultModel();
                        connectSocketResultModel.LIZIZ(string);
                        connectSocketResultModel.LIZ(ConnectSocketResultModel.Code.Success);
                        finishWithResult(connectSocketResultModel);
                        if (Unit.INSTANCE != null) {
                            return;
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann.web3.wsc1", "cwscli", "java/lang/Throwable", ProfileManager.VERSION);
            }
            finishWithFailure();
            return;
        }
        finishWithFailure();
    }
}
