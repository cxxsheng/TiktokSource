package X;

import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.scene.Scene;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0BUd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C293120BUd {
    public static void LIZ(String panelType) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, String.valueOf(LinkPanelUtilKt.LIZJ()));
        jSONObject.put("ui_layout", String.valueOf(LinkPanelUtilKt.LIZLLL()));
        jSONObject.put("index", panelType);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.ChatRoom, MultiTraceData$TraceEvent.LinkmicPanelOpen, "open", 0, null, jSONObject, 88);
    }
}
