package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.room.apm.ILiveRoomMonitorHelper;
import com.bytedance.android.livesdk.config.LIVE_FIX_START_ROOM_CONTEXT_ERROR;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.04SL, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04SL implements ILiveRoomMonitorHelper {
    public static final C04SL LIZ = new C04SL();

    @Override // com.bytedance.android.live.room.apm.ILiveRoomMonitorHelper
    public final void monitorStartRoomError() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (LIVE_FIX_START_ROOM_CONTEXT_ERROR.INSTANCE.getValue().booleanValue()) {
            jSONObject.put(MiPushCommandMessage.KEY_REASON, "context_is_null_after_fix");
        } else {
            jSONObject.put(MiPushCommandMessage.KEY_REASON, "context_is_null");
        }
        JSONObject jSONObject2 = new JSONObject();
        LiveTracingMonitor.LJ("ttlive_start_room_error", LiveTracingMonitor.EventModule.INTERACTION_OPT, jSONObject, new JSONObject(), jSONObject2);
    }

    @Override // com.bytedance.android.live.room.apm.ILiveRoomMonitorHelper
    public final boolean isUserExit(EndReason endReason) {
        Intrinsics.checkNotNullParameter(endReason, "endReason");
        if (!Intrinsics.areEqual(endReason, EndReason.FINAL_CLEANUP.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.JUMP_TO_OTHER.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.JUMP_TO_OTHER_MIX_ROOM.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.USER_CLOSE.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.STOP_WITHOUT_RELEASE_PLAYER.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.SLIDE_OUT.INSTANCE)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.room.apm.ILiveRoomMonitorHelper
    public final String getEnterRoomErrorCode(EndReason endReason) {
        if (endReason == null) {
            return "unknown";
        }
        if (Intrinsics.areEqual(endReason, EndReason.ENTER_FAILED.INSTANCE)) {
            return "enter_request_error";
        }
        if (Intrinsics.areEqual(endReason, EndReason.AUDIENCE_BAN.INSTANCE)) {
            return "audience_ban_error";
        }
        if (Intrinsics.areEqual(endReason, EndReason.EMPTY_URL.INSTANCE)) {
            return "empty_url";
        }
        if (Intrinsics.areEqual(endReason, EndReason.PING_KICK_OUT.INSTANCE)) {
            return "ping_kick_out";
        }
        if (Intrinsics.areEqual(endReason, EndReason.PING_LOST_FOCUS.INSTANCE)) {
            return "ping_lost_focus";
        }
        if (Intrinsics.areEqual(endReason, EndReason.BACKGROUND_TIMEOUT.INSTANCE)) {
            return "background_timeout";
        }
        if (Intrinsics.areEqual(endReason, EndReason.MEDIA_END.INSTANCE)) {
            return "media_end";
        }
        if (Intrinsics.areEqual(endReason, EndReason.USER_CLOSE.INSTANCE)) {
            return "user_close";
        }
        if (Intrinsics.areEqual(endReason, EndReason.USER_KICK_OUT.INSTANCE)) {
            return "user_kick_out";
        }
        if (Intrinsics.areEqual(endReason, EndReason.WATCHER_KIT_OUT.INSTANCE)) {
            return "watcher_kit_out";
        }
        if (Intrinsics.areEqual(endReason, EndReason.JUMP_TO_OTHER.INSTANCE)) {
            return "jump_to_other";
        }
        if (Intrinsics.areEqual(endReason, EndReason.JUMP_TO_OTHER_MIX_ROOM.INSTANCE)) {
            return "jump_to_other_mix_room";
        }
        if (Intrinsics.areEqual(endReason, EndReason.STOP_WITHOUT_RELEASE_PLAYER.INSTANCE)) {
            return "scroll_to_other_room";
        }
        if (Intrinsics.areEqual(endReason, EndReason.PLAYER_ERROR.INSTANCE)) {
            return "player_error";
        }
        if (Intrinsics.areEqual(endReason, EndReason.FINAL_CLEANUP.INSTANCE)) {
            return "final_cleanup";
        }
        if (endReason instanceof EndReason.FETCH_FAILED) {
            return "invalid_data_error";
        }
        if (endReason instanceof EndReason.LIVE_END) {
            return "live_end";
        }
        if (endReason instanceof EndReason.LIVE_END_NO_INTERCEPT) {
            return "live_end_no_intercept";
        }
        if (endReason instanceof EndReason.SECRET_KICK_OUT) {
            return "live_secret_kick_out";
        }
        if (endReason instanceof EndReason.PAD_SPLIT_REPEAT) {
            return "pad_split_repeat";
        }
        if (endReason instanceof EndReason.FORCE_LOGIN_CANCEL) {
            return "force_login_cancel";
        }
        if (endReason instanceof EndReason.KICK_OUT_AFTER_LOGIN) {
            return "kick_out_after_login";
        }
        if (endReason instanceof EndReason.SLIDE_OUT) {
            return "slide_out";
        }
        if (!(endReason instanceof EndReason.DETAIL_SCROLL)) {
            return "unknown";
        }
        return "detail_scroll";
    }
}
