package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.livesdk.link.model.IAnchorPermitData;
import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
import com.bytedance.android.livesdk.link.model.ILinkReplyResult;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import org.json.JSONObject;

/* renamed from: X.16r5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20945616r5 {
    void LIZ(C20987116xm c20987116xm, ILinkReplyResult iLinkReplyResult, long j, JSONObject jSONObject);

    void LIZIZ(C20986916xk c20986916xk, ILinkInviteResult iLinkInviteResult, JSONObject jSONObject);

    void LIZJ(JSONObject jSONObject, LiveTracingMonitorKt.EventModule eventModule);

    void LIZLLL(ILinkerMessageBridge iLinkerMessageBridge, JSONObject jSONObject);

    void LJ(C20987816xt c20987816xt, IAnchorPermitData iAnchorPermitData, long j, JSONObject jSONObject);
}
