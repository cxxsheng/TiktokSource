package X;

import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0BhE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C299130BhE {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mute", true);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.GuestLink, MultiTraceData$TraceEvent.GuestLinkerMedia, "guest_link_linkmic_player_mute_change", 0, null, jSONObject, 88);
    }

    public static void LIZIZ(String channelId) {
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("channel_id", channelId);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.GuestLink, MultiTraceData$TraceEvent.GuestLinkerLink, "guest_link_leave_rtc_room_finish", 0, null, jSONObject, 88);
    }

    public static void LIZ(String channelId, String errorMsg) {
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("channel_id", channelId);
        jSONObject.put("error", errorMsg);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.GuestLink, MultiTraceData$TraceEvent.GuestLinkerLink, "guest_link_join_rtc_room_finish", 0, null, jSONObject, 88);
    }

    public static void LIZLLL(String msgId, String reason, String toast) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(toast, "toast");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("msg_id", msgId);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, reason);
        jSONObject.put("toast", toast);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.GuestLink, MultiTraceData$TraceEvent.GuestLinkerLink, "guest_link_channel_finish_msg_receive", 0, null, jSONObject, 88);
    }
}
