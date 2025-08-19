package X;

import com.bytedance.ug.sdk.luckydog.link.ws.LiveWsConnectState;
import com.bytedance.ug.sdk.luckydog.link.ws.LiveWsMessage;
import org.json.JSONObject;

/* renamed from: X.1DFX, reason: invalid class name */
/* loaded from: classes44.dex */
public interface C1DFX {
    void LIZ(LiveWsMessage liveWsMessage);

    void onReceiveConnectEvent(LiveWsConnectState liveWsConnectState, JSONObject jSONObject);
}
