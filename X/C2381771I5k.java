package X;

import com.bytedance.android.live.fifa.core.IChannelLinkService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1I5k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2381771I5k {
    public static final /* synthetic */ int LIZ = 0;

    public static long LJIIIZ(long j) {
        if (j <= 0 || j >= System.currentTimeMillis()) {
            return 0L;
        }
        return System.currentTimeMillis() - j;
    }

    public static void LJIIJJI(OperateType operateType) throws JSONException {
        Intrinsics.checkNotNullParameter(operateType, "operateType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("operate_type", operateType);
        jSONObject.put("link_type", 2);
        jSONObject.put("check_result", "success");
        LJIILJJIL(LinkMonitorData.ChannelLinkCheckPermission, jSONObject);
    }

    public static void LJIILJJIL(LinkMonitorData linkMonitorData, JSONObject jSONObject) {
        C0CKT.LJIJJ(linkMonitorData, jSONObject, 0, null, false, 28);
    }

    public static void LJIILIIL(String lifecycle, String reason) throws JSONException {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(reason, "reason");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("lifecycle", lifecycle);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, reason);
        LJIILJJIL(LinkMonitorData.ChannelLinkLifecycleChanged, jSONObject);
    }

    public static void LJIIJ(OperateType operateType, BaseCheckException exception) throws JSONException {
        Intrinsics.checkNotNullParameter(operateType, "operateType");
        Intrinsics.checkNotNullParameter(exception, "exception");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("operate_type", operateType);
        jSONObject.put("link_type", 2);
        jSONObject.put("check_type", exception.getCheckType());
        jSONObject.put("detail_msg", exception.getDetailMessage());
        jSONObject.put("check_result", "failure");
        LJIILJJIL(LinkMonitorData.ChannelLinkCheckPermission, jSONObject);
    }

    public static void LJIIZILJ(boolean z, BaseCheckException baseCheckException) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", z);
        if (baseCheckException != null) {
            jSONObject.put("link_type", baseCheckException.getLinkType());
            jSONObject.put("check_type", baseCheckException.getCheckType());
            jSONObject.put("operate_type", baseCheckException.getOperateType());
            jSONObject.put("error_msg", baseCheckException.getDetailMessage());
        }
        LJIILJJIL(LinkMonitorData.ChannelTryResumeSelfLinkStatus, jSONObject);
    }

    public static void LJIJ(IChannelLinkService.ICurrentUserLinkStatus newLinkStatus, String iconStatus) {
        Intrinsics.checkNotNullParameter(newLinkStatus, "newLinkStatus");
        Intrinsics.checkNotNullParameter(iconStatus, "iconStatus");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("icon_status", iconStatus);
        jSONObject.put("link_status", newLinkStatus.getLinkStatus());
        jSONObject.put("silence_status", newLinkStatus.getSilenceStatus());
        jSONObject.put("volume_level", newLinkStatus.LIZ());
        jSONObject.put("rtc_user_id", newLinkStatus.getRtcUserId());
        jSONObject.put("rtc_user_role", newLinkStatus.LIZIZ());
        jSONObject.put("local_audio_capture_state", newLinkStatus.LIZLLL());
        jSONObject.put("local_audio_publish_state", newLinkStatus.LIZJ());
        LJIILJJIL(LinkMonitorData.ChannelLinkStatusIconChanged, jSONObject);
    }

    public static void LJI(long j, long j2, String reason) throws JSONException {
        Intrinsics.checkNotNullParameter(reason, "reason");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_room_id", j);
        jSONObject.put("target_channel_id", j2);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, reason);
        LJIILJJIL(LinkMonitorData.ChannelApiStartLeaveLinkChannel, jSONObject);
    }

    public static void LJIIL(IChannelLinkService.ICurrentUserLinkStatus iCurrentUserLinkStatus, boolean z, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        if (iCurrentUserLinkStatus != null) {
            jSONObject.put("curr_user", iCurrentUserLinkStatus.getUser());
            jSONObject.put("link_status", iCurrentUserLinkStatus.getLinkStatus());
            jSONObject.put("silence_status", iCurrentUserLinkStatus.getSilenceStatus());
            jSONObject.put("volume_level", iCurrentUserLinkStatus.LIZ());
            jSONObject.put("rtc_user_id", iCurrentUserLinkStatus.getRtcUserId());
            jSONObject.put("rtc_user_role", iCurrentUserLinkStatus.LIZIZ());
            jSONObject.put("local_audio_capture_state", iCurrentUserLinkStatus.LIZLLL());
            jSONObject.put("local_audio_publish_state", iCurrentUserLinkStatus.LIZJ());
        }
        jSONObject.put("is_link_audience", z);
        jSONObject.put("is_linkWaitingUser", z2);
        LJIILJJIL(LinkMonitorData.ChannelLinkStatusIconClicked, jSONObject);
    }

    public static void LJIILL(LinkMonitorData linkMonitorData, long j, Throwable th, JSONObject jSONObject) {
        C0CKT.LIZ.LJJ(linkMonitorData, C0CKT.LJIIZILJ(), j, th, jSONObject, false);
    }

    public static void LJIILLIIL(LinkMonitorData linkMonitorData, long j, String str, JSONObject jSONObject) {
        C0CKT.LJJIFFI(linkMonitorData, null, j, str, jSONObject, 98);
    }

    public static void LJII(long j, long j2, String reason, LinkMonitorData linkMonitorData) throws JSONException {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(linkMonitorData, "linkMonitorData");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_room_id", j);
        jSONObject.put("target_channel_id", j2);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, reason);
        LJIILJJIL(linkMonitorData, jSONObject);
    }

    public static void LJIIIIZZ(long j, long j2, String toUserId, LinkMonitorData linkMonitorData) throws JSONException {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(linkMonitorData, "linkMonitorData");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_room_id", j);
        jSONObject.put("target_channel_id", j2);
        jSONObject.put("target_user_id", toUserId);
        LJIILJJIL(linkMonitorData, jSONObject);
    }

    public static void LIZ(long j, long j2, String reason, long j3, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(reason, "reason");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_room_id", j);
        jSONObject.put("target_channel_id", j2);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, reason);
        LJIILL(LinkMonitorData.ChannelApiLeaveLinkChannel, LJIIIZ(j3), th, jSONObject);
    }

    public static void LIZIZ(long j, long j2, long j3, String reason, String logId) throws JSONException {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_room_id", j);
        jSONObject.put("target_channel_id", j2);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, reason);
        LJIILLIIL(LinkMonitorData.ChannelApiLeaveLinkChannel, LJIIIZ(j3), logId, jSONObject);
    }

    public static void LIZJ(long j, long j2, String reason, LinkMonitorData linkMonitorData, long j3, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(linkMonitorData, "linkMonitorData");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_room_id", j);
        jSONObject.put("target_channel_id", j2);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, reason);
        LJIILL(linkMonitorData, LJIIIZ(j3), th, jSONObject);
    }

    public static void LIZLLL(long j, long j2, String reason, LinkMonitorData linkMonitorData, long j3, String logId) throws JSONException {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(linkMonitorData, "linkMonitorData");
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_room_id", j);
        jSONObject.put("target_channel_id", j2);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, reason);
        LJIILLIIL(linkMonitorData, LJIIIZ(j3), logId, jSONObject);
    }

    public static void LJ(long j, long j2, String toUserId, LinkMonitorData linkMonitorData, long j3, Throwable th) throws JSONException {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(linkMonitorData, "linkMonitorData");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_room_id", j);
        jSONObject.put("target_channel_id", j2);
        jSONObject.put("target_user_id", toUserId);
        LJIILL(linkMonitorData, LJIIIZ(j3), th, jSONObject);
    }

    public static void LJFF(long j, long j2, String toUserId, LinkMonitorData linkMonitorData, long j3, String logId) throws JSONException {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(linkMonitorData, "linkMonitorData");
        Intrinsics.checkNotNullParameter(logId, "logId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("target_room_id", j);
        jSONObject.put("target_channel_id", j2);
        jSONObject.put("target_user_id", toUserId);
        LJIILLIIL(linkMonitorData, LJIIIZ(j3), logId, jSONObject);
    }
}
