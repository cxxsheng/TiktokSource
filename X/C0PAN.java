package X;

import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0PAN, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PAN {
    public static final /* synthetic */ int LIZ = 0;

    public static MultiTraceData$TraceBusiness LIZIZ() {
        if (LinkPanelUtilKt.LIZLLL() == 62) {
            return MultiTraceData$TraceBusiness.CONCERT;
        }
        return MultiTraceData$TraceBusiness.RTChorus;
    }

    public static void LIZ(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (str == null) {
            str = "";
        }
        jSONObject.put("link_id", str);
        C936650aNA.LIZIZ(LIZIZ(), MultiTraceData$TraceEvent.JoinChorus, "firstFrameCallback", 0, null, jSONObject, 88);
    }

    public static void LIZJ(float f, float f2, String userId, String source) throws JSONException {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(source, "source");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("user_id", userId);
        jSONObject.put("volume", Float.valueOf(f));
        jSONObject.put("ratio", Float.valueOf(f2));
        jSONObject.put("source", source);
        C936650aNA.LIZIZ(LIZIZ(), MultiTraceData$TraceEvent.JoinChorus, "setRemoteUserPlaybackVolume", 0, null, jSONObject, 88);
    }
}
