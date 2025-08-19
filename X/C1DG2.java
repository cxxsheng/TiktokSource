package X;

import com.bytedance.android.livesdkapi.ws.LiveWsConnectState;
import com.bytedance.android.livesdkapi.ws.LiveWsMessage;
import org.json.JSONObject;

/* renamed from: X.1DG2, reason: invalid class name */
/* loaded from: classes44.dex */
public interface C1DG2 {
    void LIZ(LiveWsMessage liveWsMessage);

    void onReceiveConnectEvent(LiveWsConnectState liveWsConnectState, JSONObject jSONObject);
}
