package X;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.IMiddlewareMicRoomService;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.backroom.LiveBackRoomStackManager;
import com.bytedance.android.livesdk.config.LIVE_ROOM_PARAMS_TRANSFER;
import com.bytedance.android.livesdk.config.VS_ROOM_DRAWER_CONFIG;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.paramtransfer.utils.LiveEntranceTag;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Adi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C271470Adi implements InterfaceC1117404In, InterfaceC1445020nb7 {
    public final C271890AeO a;
    public final C1161304Zk b;

    @Override // X.InterfaceC1117404In
    public void Bi(FeedItem feedItem) {
    }

    @Override // X.InterfaceC1117404In
    public void H5(FeedItem feedItem, Room room, Bundle bundle, Long l, int i, Function1<Boolean, Unit> function1) {
    }

    @Override // X.InterfaceC1117404In
    public void JM(FeedItem feedItem, Room room, Bundle bundle, Long l) {
    }

    @Override // X.InterfaceC1117404In
    public void Mg() {
    }

    @Override // X.InterfaceC1117404In
    public boolean PS() {
        return false;
    }

    @Override // X.InterfaceC1117404In
    public boolean dl() {
        return false;
    }

    @Override // X.InterfaceC1117404In
    /* renamed from: do */
    public int mo1do() {
        return 0;
    }

    @Override // X.InterfaceC1117404In
    public void e1(boolean z) {
    }

    @Override // X.InterfaceC1117404In
    public void enableViewPagerCache(long j, String str) {
    }

    @Override // X.InterfaceC1117404In
    public void mI() {
    }

    @Override // X.InterfaceC1117404In
    public void oS(Room room) {
    }

    @Override // X.InterfaceC1117404In
    public void playNext(boolean z) {
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.C04NO
    public final void tk() {
    }

    @Override // X.InterfaceC1117404In
    public final void Cg(String str) {
        this.a.LJJ.exitRoom();
    }

    @Override // X.InterfaceC1117404In
    public final void Y6(C285720B1r c285720B1r) {
        Bundle bundleLIZ;
        Activity activity;
        int i;
        C1161304Zk c1161304Zk = this.b;
        c285720B1r.LIZLLL.putLong("live.intent.extra.ENTER_LIVE_TIME", RoomBundleUtilsKt.getEnterLiveExtra(c1161304Zk.LJIIIIZZ).getLong("live.intent.extra.ENTER_LIVE_TIME", 0L));
        c285720B1r.LIZLLL.putString("live.intent.extra.WINDOW_MODE", "full_screen");
        c285720B1r.LIZLLL.putBoolean("live.intent.extra.IS_BACK_PRE_ROOM_NOW", c285720B1r.LJ);
        if (c285720B1r.LJ && C278500Ap3.LIZ.getValue().LIZ()) {
            Lazy lazy = LiveBackRoomStackManager.LIZ;
            bundleLIZ = C072Y.LIZIZ(LiveBackRoomStackManager.LIZLLL(c1161304Zk.LJIIJJI).LIZ(), c285720B1r.LIZ, c285720B1r.LIZIZ, c285720B1r.LIZLLL);
        } else {
            bundleLIZ = C072Y.LIZ(c285720B1r.LIZ, c285720B1r.LIZIZ, c285720B1r.LIZLLL);
        }
        bundleLIZ.putString("extra_live_enter_room_handle_schema", c285720B1r.LIZLLL.getString("extra_live_enter_room_handle_schema"));
        try {
            ((InterfaceC272850Afw) c1161304Zk.LIZ(InterfaceC272850Afw.class)).SP(bundleLIZ, c285720B1r);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.h.ses11", "jump2Other", "java/lang/Exception", ProfileManager.VERSION);
        }
        InterfaceC275220Ajl currentFragment = ((InterfaceC272500AfN) c1161304Zk.LIZ(InterfaceC272500AfN.class)).getCurrentFragment();
        int iLIZIZ = 0;
        bundleLIZ.putInt("orientation", c285720B1r.LIZLLL.getInt("orientation", 0));
        if (currentFragment != null && currentFragment.getFragment() != null) {
            long j = currentFragment.getFragment().getArguments().getLong("live.intent.extra.ROOM_ID", 0L);
            if (j != 0) {
                bundleLIZ.putLong("live.intent.extra.FROM_ROOM_ID", j);
            }
            Object obj = currentFragment.getFragment().getArguments().get("live.intent.extra.USER_ID");
            if (obj != null && bundleLIZ.get("live.intent.extra.USER_ID") == null) {
                bundleLIZ.putString("live.intent.extra.USER_ID", String.valueOf(obj));
            }
            bundleLIZ.putString("enter_live_from_page", currentFragment.getFragment().getArguments().getString("enter_live_from_page"));
        }
        Bundle bundle = c285720B1r.LIZLLL;
        if (c285720B1r.LJII) {
            bundleLIZ.putBoolean("live.intent.extra.FORCE_NEW_ACTIVITY_WHEN_JUMP_ROOM", true);
        }
        long j2 = bundle.getLong("live.intent.extra.latest_watch_time", 0L);
        if (j2 != 0) {
            bundleLIZ.putLong("live.intent.extra.latest_watch_time", j2);
            bundle.remove("live.intent.extra.latest_watch_time");
        }
        if (bundle.getBoolean("is_mic_room_refresh", false)) {
            bundleLIZ.putBoolean("is_mic_room_refresh", true);
        }
        if (bundle.getBoolean("mic_room_block", false)) {
            bundleLIZ.putBoolean("mic_room_block", true);
        }
        if (bundle.getBoolean("live.intent.extra.IS_LOYAL_AUDIENCE", false)) {
            bundleLIZ.putBoolean("live.intent.extra.IS_LOYAL_AUDIENCE", true);
        }
        if (bundle.getBoolean("from_mic_room", false)) {
            bundleLIZ.putBoolean("live.intent.extra.IS_PSEUDO_LIVING", true);
        }
        long j3 = bundle.getLong("mic_room_pre_pull_room_id", 0L);
        if (j3 != 0) {
            bundleLIZ.putLong("mic_room_pre_pull_room_id", j3);
        }
        String pullStreamData = RoomBundleUtilsKt.getPullStreamData(bundle);
        if (pullStreamData != null) {
            bundleLIZ.putString("live.intent.extra.PULL_STREAM_DATA", pullStreamData);
        }
        if (bundle.containsKey("live.intent.extra.story.type.array")) {
            bundleLIZ.putIntArray("live.intent.extra.story.type.array", bundle.getIntArray("live.intent.extra.story.type.array"));
        }
        if (bundle.containsKey("click_red_packet_from_preview")) {
            bundleLIZ.putBoolean("click_red_packet_from_preview", bundle.getBoolean("click_red_packet_from_preview", false));
        }
        if (bundle.containsKey("click_red_packet_from_preview_id")) {
            bundleLIZ.putLong("click_red_packet_from_preview_id", bundle.getLong("click_red_packet_from_preview_id", 0L));
        }
        if (bundle.containsKey("click_lottery_from_preview")) {
            bundleLIZ.putBoolean("click_lottery_from_preview", bundle.getBoolean("click_lottery_from_preview", false));
        }
        if (bundle.containsKey("preview_lottery_id")) {
            bundleLIZ.putLong("preview_lottery_id", bundle.getLong("preview_lottery_id", 1L));
        }
        if (bundle.getBoolean("finish_current_activity", false)) {
            bundleLIZ.putBoolean("finish_current_activity", true);
        }
        if (!c285720B1r.LJ) {
            C276910AmU.LIZ(bundleLIZ, c1161304Zk.LJIILJJIL);
            bundleLIZ.putLongArray("live.intent.extra.ENTER_ROOM_IDS", bundle.getLongArray("live.intent.extra.ENTER_ROOM_IDS"));
            bundleLIZ.putString("extra_live_new_room_back_source", c285720B1r.LJIIIIZZ);
        } else {
            bundleLIZ.putString("extra_live_new_room_back_source", "jump_source_room_back");
        }
        bundleLIZ.putAll(C072Y.LJ(bundle));
        int i2 = bundleLIZ.getInt("live.intent.extra.ITEM_TYPE", -1);
        if (i2 != 15 && i2 != 14 && i2 != 16) {
            if (VS_ROOM_DRAWER_CONFIG.INSTANCE.getValue().getFixedReplayJump() && i2 == 25) {
                if (c1161304Zk.LJIIJJI.getResources().getConfiguration() != null) {
                    i = c1161304Zk.LJIIJJI.getResources().getConfiguration().orientation;
                } else {
                    i = 1;
                }
                bundleLIZ.putInt("live.intent.extra.SCREEN_ORIENTATION", OrientationUtils.LIZJ(i, false));
            } else {
                bundleLIZ.putInt("live.intent.extra.SCREEN_ORIENTATION", OrientationUtils.LIZIZ());
            }
        }
        bundleLIZ.putString("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_TYPE", "type_inner");
        bundleLIZ.remove("live.intent.extra.EXTRA_LIVE_PRE_PULL_STREAM");
        bundleLIZ.remove("live.intent.extra.EXTRA_LIVE_SCHEMA_ENTER_REQUEST_PULL");
        if (bundle.get("previous_page") != null) {
            bundleLIZ.putString("previous_page", bundle.getString("previous_page"));
        }
        if (bundle.get("auto_link_mic") != null) {
            bundleLIZ.putString("auto_link_mic", bundle.getString("auto_link_mic"));
        }
        if (bundle.get("action") != null) {
            bundleLIZ.putString("action", bundle.getString("action"));
        }
        if (bundle.get("from_user_id") != null) {
            bundleLIZ.putString("from_user_id", bundle.getString("from_user_id"));
        }
        if (bundle.get("content_type") != null) {
            bundleLIZ.putString("content_type", bundle.getString("content_type"));
        }
        if (bundle.get("token_form") != null) {
            bundleLIZ.putString("token_form", bundle.getString("token_form"));
        }
        if (bundle.get("from_user_type") != null) {
            bundleLIZ.putString("from_user_type", bundle.getString("from_user_type"));
        }
        if (bundle.get("apply_type") != null) {
            bundleLIZ.putInt("apply_type", bundle.getInt("apply_type"));
        }
        if (bundle.get("action") != null) {
            bundleLIZ.putString("action", bundle.getString("action"));
        }
        if (bundle.get("apply_source") != null) {
            bundleLIZ.putString("apply_source", bundle.getString("apply_source"));
        }
        if (bundle.getBoolean("live.intent.extra.FORCE_JUMP", false)) {
            bundleLIZ.putBoolean("live.intent.extra.FORCE_JUMP", true);
        }
        if (bundle.getString("im_channel_invite_id") != null) {
            bundleLIZ.putString("im_channel_invite_id", bundle.getString("im_channel_invite_id"));
        }
        if (C286110B3e.LIZ() && bundle.getInt("live.intent.extra.SCREEN_ORIENTATION", -1) != -1) {
            bundleLIZ.putBoolean("live.intent.extra.is_game_live", bundle.getBoolean("live.intent.extra.is_game_live"));
            bundleLIZ.putInt("live.intent.extra.SCREEN_ORIENTATION", bundle.getInt("live.intent.extra.SCREEN_ORIENTATION"));
        } else if (C286110B3e.LIZ() && RoomContext.vo1() != null) {
            boolean zBooleanValue = RoomContext.vo1().LJJJJZI().getValue().booleanValue();
            bundleLIZ.putBoolean("live.intent.extra.is_game_live", false);
            bundleLIZ.putInt("live.intent.extra.SCREEN_ORIENTATION", zBooleanValue ? 1 : 0);
        }
        int i3 = bundle.getInt("live.intent.extra.EXTRA_VS_CAMERA_STYLE", -1);
        if (RoomContext.vo1() != null && i3 != -1) {
            VS_ROOM_DRAWER_CONFIG vs_room_drawer_config = VS_ROOM_DRAWER_CONFIG.INSTANCE;
            if (vs_room_drawer_config.getValue().getEnableLandJump()) {
                if (c1161304Zk.LJIIJJI != null && vs_room_drawer_config.getValue().getFixedAutoSwitchOrientation()) {
                    iLIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(c1161304Zk.LJIIJJI);
                }
                if (RoomContext.vo1().LJJJJZI().getValue().booleanValue() || i3 != 1) {
                    iLIZIZ = OrientationUtils.LIZIZ();
                }
                bundleLIZ.putInt("live.intent.extra.SCREEN_ORIENTATION", iLIZIZ);
            }
        }
        if (LIVE_ROOM_PARAMS_TRANSFER.INSTANCE.getValue().booleanValue() && ServiceManager.getService(IMiddlewareRoomService.class) != null) {
            HashSet hashSet = new HashSet();
            hashSet.add(LiveEntranceTag.TAG_JUMP_IN_ROOM);
            ((IMiddlewareRoomService) ServiceManager.getService(IMiddlewareRoomService.class)).configRoomParamsProducer(Long.valueOf(c285720B1r.LIZ), hashSet, bundleLIZ);
        }
        if (!TextUtils.isEmpty(c285720B1r.LJIIIZ)) {
            bundleLIZ.putString("source_btm_token", c285720B1r.LJIIIZ);
        }
        if (bundle.get("live.intent.extra.LIVE_JUMP_EXTRA") != null) {
            bundleLIZ.putString("live.intent.extra.LIVE_JUMP_EXTRA", bundle.getString("live.intent.extra.LIVE_JUMP_EXTRA"));
        }
        ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZ().startLive(this.b.LJIILIIL, c285720B1r.LIZ, bundleLIZ);
        if (this.a.LIZLLL && (activity = this.b.LJIIJJI) != null) {
            activity.finish();
            C187O.LIZJ().LIZIZ();
        }
    }

    public C271470Adi(C271890AeO c271890AeO, C1161304Zk c1161304Zk) {
        this.a = c271890AeO;
        this.b = c1161304Zk;
    }

    @Override // X.InterfaceC1117404In
    public void gK(Room room, Long l, Long l2) {
        long id;
        OfficialChannelInfo officialChannelInfo;
        if (room == null) {
            return;
        }
        if (ServiceManager.getService(IMicRoomService.class) != null && ((IMiddlewareMicRoomService) ServiceManager.getService(IMicRoomService.class)).isMicRoom(room) && !((IMiddlewareMicRoomService) ServiceManager.getService(IMicRoomService.class)).isLoyalAudience() && (officialChannelInfo = room.officialChannelInfo) != null) {
            id = officialChannelInfo.backupRoomId;
        } else {
            id = room.getId();
        }
        C04OO c04oo = this.a.LJJ;
        if (c04oo != null && c04oo.LIZIZ(id)) {
            return;
        }
        if (this.a.LJJI != null) {
            this.a.LJJI.LJIIZILJ(room.getIdStr());
        }
        if (this.a.LJJI != null) {
            this.a.LJJI.LJIIZILJ(room.getIdStr());
        }
    }
}
