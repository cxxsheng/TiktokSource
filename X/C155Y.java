package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.ttnet.org.chromium.net.impl.CronetFrontierClient;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.155Y, reason: invalid class name */
/* loaded from: classes37.dex */
public class C155Y implements CronetFrontierClient.IServiceMessageReceiver {
    public final /* synthetic */ C1HW3 LIZ;

    public C155Y(C1HW3 c1hw3) {
        this.LIZ = c1hw3;
    }

    @Override // com.ttnet.org.chromium.net.impl.CronetFrontierClient.IServiceMessageReceiver
    public final void onServiceReady(int i, String str) {
        boolean z;
        Logger.debug();
        if (!this.LIZ.LJIIJ) {
            this.LIZ.LJIIJ = true;
            C1HW3 c1hw3 = this.LIZ;
            if (c1hw3.LJII != null && c1hw3.LJIIIZ != -1) {
                C1HW3 c1hw32 = this.LIZ;
                CronetFrontierClient cronetFrontierClient = c1hw32.LJII;
                if (c1hw32.LJIIIZ == 1) {
                    z = true;
                } else {
                    z = false;
                }
                cronetFrontierClient.reportAppStateChange(z);
            }
        }
        ((ConcurrentHashMap) this.LIZ.LJI).put(Integer.valueOf(i), Boolean.TRUE);
        if (this.LIZ.LJIIIIZZ.get() && this.LIZ.LIZJ.get() && this.LIZ.LIZLLL()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", 1);
                jSONObject.put("private_protocol_enable", 1);
                jSONObject.put("state", 4);
                jSONObject.put("url", C1HW3.LJIILL);
                Logger.debug();
                this.LIZ.LIZ.onConnection(jSONObject);
            } catch (Throwable unused) {
            }
        }
        this.LIZ.LIZ.onServiceConnectEvent(i, true, "");
    }

    @Override // com.ttnet.org.chromium.net.impl.CronetFrontierClient.IServiceMessageReceiver
    public final void onError(int i, int i2, String str) {
        Logger.debug();
        this.LIZ.LIZ.onServiceConnectEvent(i, false, "");
    }

    @Override // com.ttnet.org.chromium.net.impl.CronetFrontierClient.IServiceMessageReceiver
    public final void onReceivedMessage(int i, Map<String, String> map, byte[] bArr) {
        if (this.LIZ.LIZJ.get()) {
            Logger.debug();
            this.LIZ.LIZ.onMessage(bArr);
            return;
        }
        Logger.debug();
        WsChannelMsg wsChannelMsg = new WsChannelMsg();
        wsChannelMsg.setService(i);
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                if (entry.getKey().equals("method_id")) {
                    try {
                        wsChannelMsg.setMethod(Integer.valueOf(entry.getValue()).intValue());
                    } catch (NumberFormatException e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                } else if (entry.getKey().equalsIgnoreCase("payload_encoding")) {
                    wsChannelMsg.setPayloadEncoding(entry.getValue());
                } else if (entry.getKey().equalsIgnoreCase("payload_type")) {
                    wsChannelMsg.setPayloadType(entry.getValue());
                } else if (entry.getKey().equalsIgnoreCase("msg_id")) {
                    wsChannelMsg.setMsgId(entry.getValue());
                } else if (entry.getKey().equalsIgnoreCase("server_timing")) {
                    wsChannelMsg.setServerTiming(entry.getValue());
                } else {
                    WsChannelMsg.MsgHeader msgHeader = new WsChannelMsg.MsgHeader();
                    msgHeader.setKey(entry.getKey());
                    msgHeader.setValue(entry.getValue());
                    arrayList.add(msgHeader);
                }
            }
        }
        wsChannelMsg.setMsgHeaders(arrayList);
        wsChannelMsg.setPayload(bArr);
        if (wsChannelMsg.getPayloadEncoding() == null) {
            wsChannelMsg.setPayloadEncoding("");
        }
        if (wsChannelMsg.getPayloadType() == null) {
            wsChannelMsg.setPayloadType("");
        }
        Logger.debug();
        this.LIZ.LIZ.onMessage(wsChannelMsg);
    }

    @Override // com.ttnet.org.chromium.net.impl.CronetFrontierClient.IServiceMessageReceiver
    public final void onReceivedAck(int i, long j, String str, Boolean bool) {
        Logger.debug();
    }
}
