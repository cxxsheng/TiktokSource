package X;

import android.content.Context;
import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.websocket.IMessageReceiveListener;
import com.bytedance.frameworks.baselib.network.http.cronet.websocket.IWsClient;
import com.bytedance.ies.xbridge.websocket.utils.SocketManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pD8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1507030pD8 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Context context, String containerID, String str, InterfaceC1507050pDA interfaceC1507050pDA) {
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerID, "containerID");
        SocketManager.LIZIZ.getValue().getClass();
        List listLIZ = SocketManager.LIZ(containerID, str);
        if (listLIZ != null) {
            Iterator it = ((ArrayList) listLIZ).iterator();
            while (it.hasNext()) {
                ((InterfaceC1507040pD9) it.next()).LIZ();
            }
            if (Unit.INSTANCE != null) {
                if (interfaceC1507050pDA != null) {
                    interfaceC1507050pDA.onOperateSuccess();
                    return;
                }
                return;
            }
        }
        if (str != null) {
            str2 = "The socketTaskID doesn't exist";
        } else {
            str2 = "The containerID doesn't exist";
        }
        if (interfaceC1507050pDA != null) {
            interfaceC1507050pDA.LIZ(str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0pD6] */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.1C6g] */
    public static String LIZ(Context context, String containerID, C970780bGD requestTask, InterfaceC1506940pCz callback) {
        C1506890pCu c1506890pCu;
        Unit unit;
        IWsClient iWsClientLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerID, "containerID");
        Intrinsics.checkNotNullParameter(requestTask, "requestTask");
        Intrinsics.checkNotNullParameter(callback, "callback");
        SocketManager value = SocketManager.LIZIZ.getValue();
        value.getClass();
        final C1507570pE0 c1507570pE0 = new C1507570pE0(context, requestTask);
        String string = null;
        try {
            iWsClientLIZ = C1512820pMT.LIZ(new IMessageReceiveListener() { // from class: X.1C6g
                public String LIZ;
                public String LIZIZ;

                @Override // com.bytedance.frameworks.baselib.network.http.cronet.websocket.IMessageReceiveListener
                public final void onFeedBackLog(String str) throws JSONException {
                    JSONObject jSONObject;
                    String str2;
                    JSONObject jSONObject2;
                    if (c1507570pE0 == null) {
                        return;
                    }
                    try {
                        jSONObject = new JSONObject(str);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.xb.web3.ut.ttn3", "saftjobj", "java/lang/Exception", ProfileManager.VERSION);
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
                            jSONObject2 = new JSONObject(this.LIZIZ);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.ie.xb.web3.ut.ttn3", "saftjobj", "java/lang/Exception", ProfileManager.VERSION);
                            jSONObject2 = new JSONObject();
                        }
                        try {
                            jSONObject2.put("__MP_RESP_HEADER", jSONObject.optString("response_header"));
                        } catch (Exception e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.ie.xb.web3.ut.ttn3", "safpustr2", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        try {
                            jSONObject2.put("__MP_TRANSPORT_PROTOCOL", str2);
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.b.ie.xb.web3.ut.ttn3", "safpustr2", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        try {
                            jSONObject2.put("__MP_LOG", jSONObject);
                        } catch (JSONException e5) {
                            CatcherTrace.reportThrowable(e5, "c.b.ie.xb.web3.ut.ttn3", "safpuobj", "org/json/JSONException", ProfileManager.VERSION);
                        }
                        c1507570pE0.onConnStateChange(4, this.LIZ, String.valueOf(jSONObject2));
                        return;
                    }
                    if (iOptInt == 1 || iOptInt == 3) {
                        c1507570pE0.onConnStateChange(3, this.LIZ, jSONObject.optString("ws_error"));
                    }
                }

                @Override // com.bytedance.frameworks.baselib.network.http.cronet.websocket.IMessageReceiveListener
                public final void onMessage(byte[] bArr, int i) {
                    InterfaceC2229141C6j interfaceC2229141C6j = c1507570pE0;
                    if (interfaceC2229141C6j == null) {
                        return;
                    }
                    int i2 = 1;
                    if (i != 1) {
                        i2 = 2;
                        if (i != 2) {
                            i2 = 0;
                        }
                    }
                    interfaceC2229141C6j.onMessage(bArr, i2);
                }

                @Override // com.bytedance.frameworks.baselib.network.http.cronet.websocket.IMessageReceiveListener
                public final void onConnection(int i, String str, JSONObject jSONObject) {
                    String strValueOf;
                    if (c1507570pE0 == null) {
                        return;
                    }
                    if (jSONObject != null) {
                        strValueOf = String.valueOf(jSONObject);
                    } else {
                        strValueOf = "{}";
                    }
                    if (i != 4 && i != 3 && i != 2) {
                        c1507570pE0.onConnStateChange(i, str, strValueOf);
                    } else {
                        this.LIZ = str;
                        this.LIZIZ = strValueOf;
                    }
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.xb.web3.ut.ttn3", "cwscli", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (iWsClientLIZ != null) {
            c1506890pCu = new C1506890pCu(iWsClientLIZ);
        } else {
            c1506890pCu = null;
        }
        if (c1506890pCu != null) {
            c1507570pE0.LJFF = c1506890pCu;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            c1507570pE0 = 0;
        }
        if (c1507570pE0 != 0) {
            string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            c1507570pE0.LIZJ(new InterfaceC1507590pE2(value, containerID, string, callback) { // from class: X.0pD6
                public final String LIZ;
                public final String LIZIZ;
                public final InterfaceC1506940pCz LIZJ;
                public final /* synthetic */ SocketManager LIZLLL;

                @Override // X.InterfaceC1507590pE2
                public final void onConnected() {
                    this.LIZJ.LIZ(new C1507000pD5("connected", this.LIZIZ).LIZ());
                }

                @Override // X.InterfaceC1507590pE2
                public final void onMessage(String text) {
                    Intrinsics.checkNotNullParameter(text, "text");
                    C1507000pD5 c1507000pD5 = new C1507000pD5("onMessaged", this.LIZIZ);
                    InterfaceC1506940pCz interfaceC1506940pCz = this.LIZJ;
                    c1507000pD5.LIZLLL = text;
                    c1507000pD5.LJ = "string";
                    interfaceC1506940pCz.LIZ(c1507000pD5.LIZ());
                }

                @Override // X.InterfaceC1507590pE2
                public final void onClosed(boolean z) {
                    C1507000pD5 c1507000pD5 = new C1507000pD5("closed", this.LIZIZ);
                    if (z) {
                        this.LIZJ.LIZ(c1507000pD5.LIZ());
                    }
                    SocketManager socketManager = this.LIZLLL;
                    String str = this.LIZ;
                    String str2 = this.LIZIZ;
                    socketManager.getClass();
                    SocketManager.LIZIZ(str, str2);
                }

                @Override // X.InterfaceC1507590pE2
                public final void onFailed(String reason) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    C1507000pD5 c1507000pD5 = new C1507000pD5("failed", this.LIZIZ);
                    InterfaceC1506940pCz interfaceC1506940pCz = this.LIZJ;
                    c1507000pD5.LIZJ = reason;
                    interfaceC1506940pCz.LIZ(c1507000pD5.LIZ());
                    SocketManager socketManager = this.LIZLLL;
                    String str = this.LIZ;
                    String str2 = this.LIZIZ;
                    socketManager.getClass();
                    SocketManager.LIZIZ(str, str2);
                }

                @Override // X.InterfaceC1507590pE2
                public final void onMessage(byte[] bytes) {
                    Intrinsics.checkNotNullParameter(bytes, "bytes");
                    C1507000pD5 c1507000pD5 = new C1507000pD5("onMessaged", this.LIZIZ);
                    String strEncodeToString = Base64.encodeToString(bytes, 0);
                    InterfaceC1506940pCz interfaceC1506940pCz = this.LIZJ;
                    c1507000pD5.LIZLLL = strEncodeToString;
                    c1507000pD5.LJ = "base64";
                    interfaceC1506940pCz.LIZ(c1507000pD5.LIZ());
                }

                {
                    Intrinsics.checkNotNullParameter(containerID, "containerID");
                    Intrinsics.checkNotNullParameter(string, "socketTaskID");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    this.LIZ = containerID;
                    this.LIZIZ = string;
                    this.LIZJ = callback;
                }
            });
            HashMap<String, HashMap<String, ? super InterfaceC1507040pD9>> map = SocketManager.LIZ;
            synchronized (map) {
                if (map.containsKey(containerID)) {
                    HashMap<String, ? super InterfaceC1507040pD9> map2 = map.get(containerID);
                    if (map2 != null) {
                        map2.put(string, c1507570pE0);
                    }
                } else {
                    HashMap<String, ? super InterfaceC1507040pD9> map3 = new HashMap<>();
                    map3.put(string, c1507570pE0);
                    map.put(containerID, map3);
                }
            }
            c1507570pE0.LIZLLL();
        }
        return string;
    }

    public static void LIZJ(Context context, String containerID, String socketTaskID, String txt, byte[] bArr, InterfaceC1507050pDA callback) {
        boolean z;
        InterfaceC1507040pD9 interfaceC1507040pD9;
        InterfaceC1507040pD9 interfaceC1507040pD92;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerID, "containerID");
        Intrinsics.checkNotNullParameter(socketTaskID, "socketTaskID");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (txt != null && txt.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String strSendMessage = "The socketTaskID doesn't exist";
        if (!z) {
            SocketManager.LIZIZ.getValue().getClass();
            Intrinsics.checkNotNullParameter(txt, "txt");
            List listLIZ = SocketManager.LIZ(containerID, socketTaskID);
            if (listLIZ == null || (interfaceC1507040pD92 = (InterfaceC1507040pD9) ((ArrayList) listLIZ).get(0)) == null || (strSendMessage = interfaceC1507040pD92.sendMessage(txt)) != null) {
                callback.LIZ(strSendMessage);
                return;
            }
            return;
        }
        if (bArr != null && bArr.length != 0) {
            SocketManager.LIZIZ.getValue().getClass();
            List listLIZ2 = SocketManager.LIZ(containerID, socketTaskID);
            if (listLIZ2 != null && (interfaceC1507040pD9 = (InterfaceC1507040pD9) ((ArrayList) listLIZ2).get(0)) != null && (strSendMessage = interfaceC1507040pD9.sendMessage(bArr)) == null) {
                return;
            }
            callback.LIZ(strSendMessage);
            return;
        }
        callback.LIZ("unknown error");
    }
}
