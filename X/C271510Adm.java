package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.paramtransfer.RoomParamsConsumeStage;
import com.bytedance.android.livesdk.room.Task.api.LiveTaskType;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdkapi.enterparam.CommonEnterParamsData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Adm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C271510Adm extends C0BC0<C1161304Zk, LiveContext> {
    @Override // X.InterfaceC2270431Dn4
    public final String taskID() {
        return "RoomSessionTaskConst_SessionContainerIntentInitTask";
    }

    @Override // X.InterfaceC2270431Dn4
    public final LiveTaskType taskType() {
        return LiveTaskType.MAIN;
    }

    @Override // X.InterfaceC2270431Dn4
    public final void run() {
        C271670Ae2 c271670Ae2;
        C275840Akl c275840Akl;
        C275840Akl c275840Akl2;
        C275840Akl c275840Akl3;
        try {
            c271670Ae2 = (C271670Ae2) LJI().LIZIZ("RoomSessionTaskConst_live_room_inner_feed_data");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.boo2.ses.tas.SessionContainerIntentInitTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
            c271670Ae2 = null;
        }
        C271890AeO c271890AeO = (C271890AeO) LJI().LIZIZ("RoomSessionTaskConst_live_room_container_data");
        C1161304Zk c1161304ZkLJI = LJI();
        Bundle bundle = LJI().LJIILJJIL;
        String string = bundle.getString("live.intent.extra.ENTER_LIVE_SOURCE");
        Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
        if (string != null) {
            c1161304ZkLJI.LJ = string;
        }
        if (enterLiveExtra != null) {
            c1161304ZkLJI.LJ = enterLiveExtra.getString("enter_from_merge");
            c1161304ZkLJI.LJFF = enterLiveExtra.getString("enter_method");
        } else {
            enterLiveExtra = new Bundle();
        }
        if (enterLiveExtra.getBoolean("live.intent.extra.IS_MULTI", false)) {
            bundle.putBoolean("live.intent.extra.IS_MULTI", true);
        }
        if (enterLiveExtra.getInt("live.intent.extra.POSITION", 0) != 0) {
            bundle.putInt("live.intent.extra.POSITION", enterLiveExtra.getInt("live.intent.extra.POSITION", 0));
        }
        if (bundle.getInt("is_auto_enter", -1) != -1) {
            enterLiveExtra.putInt("is_auto_enter", bundle.getInt("is_auto_enter"));
        }
        if (bundle.getInt("live.intent.extra.ENTER_LIVE_ORDER", -1) != -1) {
            enterLiveExtra.putInt("live.intent.extra.ENTER_LIVE_ORDER", bundle.getInt("live.intent.extra.ENTER_LIVE_ORDER", -1));
        }
        if (TextUtils.isEmpty(bundle.getString("isInnerFromDrawer"))) {
            bundle.putString("isInnerFromDrawer", enterLiveExtra.getString("isInnerFromDrawer", ""));
        }
        if (bundle.getInt("from_drawer", 0) == 0) {
            bundle.putInt("from_drawer", enterLiveExtra.getInt("from_drawer", 0));
        }
        if (TextUtils.isEmpty(bundle.getString("origin_enter_from"))) {
            bundle.putString("origin_enter_from", enterLiveExtra.getString("origin_enter_from", ""));
        }
        if (TextUtils.isEmpty(bundle.getString("origin_enter_method"))) {
            bundle.putString("origin_enter_method", enterLiveExtra.getString("origin_enter_method", ""));
        }
        if (bundle.getBoolean("open_merge_drawer", false)) {
            enterLiveExtra.putBoolean("open_merge_drawer", true);
        }
        if (bundle.getLong("similar_room_id", 0L) != 0) {
            enterLiveExtra.putLong("similar_room_id", bundle.getLong("similar_room_id"));
        }
        if (!enterLiveExtra.containsKey("enter_from_merge")) {
            enterLiveExtra.putString("enter_from_merge", bundle.getString("enter_from_merge"));
        }
        enterLiveExtra.putString("page_type", bundle.getString("page_type", ""));
        enterLiveExtra.putString("module_name", bundle.getString("module_name", ""));
        boolean z = bundle.getBoolean("is_from_match_room", false);
        enterLiveExtra.putBoolean("is_from_match_room", z);
        C278020AoH.LJIILL().LJIILJJIL = z;
        enterLiveExtra.putString("live_cell_position", bundle.getString("live_cell_position"));
        enterLiveExtra.putString("extra_live_notice_video_room_info", bundle.getString("extra_live_notice_video_room_info"));
        enterLiveExtra.putString("reflow_version_id", bundle.getString("reflow_version_id"));
        if (!enterLiveExtra.containsKey("locallife_live_params")) {
            enterLiveExtra.putString("locallife_live_params", bundle.getString("locallife_live_params"));
        }
        if (!enterLiveExtra.containsKey("locallife_live_env_params")) {
            enterLiveExtra.putString("locallife_live_env_params", bundle.getString("locallife_live_env_params"));
        }
        if (StringUtils.isEmpty(enterLiveExtra.getString("live.intent.extra.WINDOW_MODE", ""))) {
            enterLiveExtra.putString("live.intent.extra.WINDOW_MODE", bundle.getString("live.intent.extra.WINDOW_MODE", ""));
        }
        String uidStrFromBundle = UserIdCompat.CC.readUidStrFromBundle(bundle, "anchor_id");
        if (UserIdCompat.CC.isValidUid(uidStrFromBundle)) {
            enterLiveExtra.putString("anchor_id", uidStrFromBundle);
        }
        if (!TextUtils.isEmpty(bundle.getString("from_push_room_id", ""))) {
            enterLiveExtra.putString("from_push_room_id", bundle.getString("from_push_room_id"));
        }
        if (!TextUtils.isEmpty(bundle.getString("live.intent.extra.REQUEST_ID", ""))) {
            enterLiveExtra.putString("request_id", bundle.getString("live.intent.extra.REQUEST_ID", ""));
        }
        if (TextUtils.isEmpty(bundle.getString("aggregate_banner_id"))) {
            bundle.putString("aggregate_banner_id", enterLiveExtra.getString("aggregate_banner_id", "0"));
        }
        if (TextUtils.isEmpty(bundle.getString("aggregate_column_title"))) {
            bundle.putString("aggregate_column_title", enterLiveExtra.getString("aggregate_column_title", ""));
        }
        if (!TextUtils.isEmpty(bundle.getString("livesdk_live_play_btm_id", ""))) {
            enterLiveExtra.putString("livesdk_live_play_btm_id", bundle.getString("livesdk_live_play_btm_id", ""));
        }
        if (enterLiveExtra.getBoolean("open_merge_drawer", false)) {
            bundle.putBoolean("open_merge_drawer", true);
            enterLiveExtra.putLong("merge_enter_room_id", bundle.getLong("live.intent.extra.ROOM_ID", 0L));
            if (c271670Ae2 != null && (c275840Akl3 = c271670Ae2.LIZLLL) != null) {
                c275840Akl3.e = true;
                c275840Akl3.i = true;
                c275840Akl3.g = bundle.getLong("live.intent.extra.ROOM_ID", 0L);
            }
        }
        if (enterLiveExtra.getLong("similar_room_id", 0L) != 0 && c271670Ae2 != null && (c275840Akl2 = c271670Ae2.LIZLLL) != null) {
            c275840Akl2.e = true;
            c275840Akl2.f = true;
        }
        if (!TextUtils.isEmpty(bundle.getString("pre_entry_chat_string", ""))) {
            enterLiveExtra.putString("pre_entry_chat_string", bundle.getString("pre_entry_chat_string", ""));
        }
        if (bundle.getLong("pre_entry_fast_emoji_id", -1L) > 0) {
            enterLiveExtra.putLong("pre_entry_fast_emoji_id", bundle.getLong("pre_entry_fast_emoji_id", -1L));
        }
        if (bundle.getBoolean("pre_entry_like_event", false)) {
            enterLiveExtra.putBoolean("pre_entry_like_event", bundle.getBoolean("pre_entry_like_event", false));
        }
        if (bundle.getBoolean("pre_entry_open_chat", false)) {
            enterLiveExtra.putBoolean("pre_entry_open_chat", bundle.getBoolean("pre_entry_open_chat", false));
        }
        if (bundle.getString("isInnerFromDrawer", "").equals("true") && c271670Ae2 != null && (c275840Akl = c271670Ae2.LIZLLL) != null) {
            c275840Akl.r.postValue(Boolean.TRUE);
        }
        CommonEnterParamsData commonEnterParamsDataLIZ = C275890Akq.LIZ(c1161304ZkLJI.LJIILJJIL);
        if (commonEnterParamsDataLIZ != null) {
            enterLiveExtra.putBundle("live.intent.extra.live_common_param", CommonEnterParamsData.LJ(commonEnterParamsDataLIZ.c));
        }
        C271460Adh.LJFF(c1161304ZkLJI.LJIILJJIL, RoomParamsConsumeStage.ROOM_FRAGMENT_HANDLE_INTENT);
        String string2 = bundle.getString("enter_from_ad_type");
        if (!TextUtils.isEmpty(string2)) {
            enterLiveExtra.putString("enter_from_ad_type", string2);
        }
        c271890AeO.LIZJ = enterLiveExtra;
    }
}
