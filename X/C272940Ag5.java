package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IBcmSearchTrack;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveDrawerLog;
import com.bytedance.android.livesdk.log.model.LiveEndPageLog;
import com.bytedance.android.livesdk.log.model.LiveSearchLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdk.log.model.LiveVSLog;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Ag5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C272940Ag5 {
    @JvmStatic
    public static final void LIZ(Bundle bundle, C272950Ag6 ecLogShowData, C271670Ae2 c271670Ae2, C271890AeO liveRoomContainerContext, C1161304Zk sessionContext, String enterType) {
        Room room;
        C921690Zz2 c921690Zz2;
        Bundle bundle2;
        long j;
        String string;
        String str;
        String str2;
        Bundle bundle3;
        String string2;
        String string3;
        Object obj;
        String string4;
        String string5;
        int compoundSceneType;
        String string6;
        LiveVerticalViewPager liveVerticalViewPager;
        Map<String, String> map;
        IBcmSearchTrack iBcmSearchTrack;
        LiveVSLog liveVSLog;
        Map<String, String> map2;
        C275840Akl c275840Akl;
        String string7;
        Object obj2;
        AbstractC272200Aet abstractC272200Aet;
        List<Room> listLJJIIJ;
        Intrinsics.checkNotNullParameter(sessionContext, "sessionContext");
        Intrinsics.checkNotNullParameter(liveRoomContainerContext, "liveRoomContainerContext");
        Intrinsics.checkNotNullParameter(ecLogShowData, "ecLogShowData");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        if (bundle == null || bundle.getBoolean("mic_room_block", false)) {
            return;
        }
        Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
        if (enterLiveExtra == null) {
            enterLiveExtra = new Bundle();
        }
        long j2 = bundle.getLong("live.intent.extra.ROOM_ID", 0L);
        if (c271670Ae2 != null && (abstractC272200Aet = c271670Ae2.LIZJ) != null && (listLJJIIJ = abstractC272200Aet.LJJIIJ()) != null) {
            room = (Room) C950980akH.LJI(sessionContext.LJIILL, listLJJIIJ);
        } else {
            room = null;
        }
        String string8 = bundle.getString("enter_from_merge", "");
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(Room.class);
        if (filter instanceof C921690Zz2) {
            c921690Zz2 = (C921690Zz2) filter;
        } else {
            c921690Zz2 = null;
        }
        HashMap map3 = new HashMap();
        String string9 = bundle.getString("live.intent.extra.REQUEST_ID");
        if (TextUtils.isEmpty(string9) && (string9 = enterLiveExtra.getString("request_id")) == null) {
            string9 = "";
        }
        String string10 = enterLiveExtra.getString("request_page");
        if (string10 == null) {
            string10 = "";
        }
        String string11 = enterLiveExtra.getString("anchor_type");
        if (string11 == null) {
            string11 = "";
        }
        String string12 = enterLiveExtra.getString("enter_room_operation_label");
        if (string12 == null) {
            string12 = "";
        }
        String string13 = enterLiveExtra.getString("operation_type");
        if (string13 == null) {
            string13 = "";
        }
        String string14 = bundle.getString("life_expand_product_sku_id");
        String string15 = bundle.getString("life_expand_type");
        String string16 = bundle.getString("live.intent.extra.LOG_PB");
        if (TextUtils.isEmpty(string16)) {
            string16 = bundle.getString("log_pb");
        }
        int i = bundle.getInt("is_show_distant_module");
        int i2 = bundle.getInt("is_same_city");
        int i3 = bundle.getInt("distinct_level");
        String string17 = bundle.getString("distant_km");
        UserIdCompat.Companion companion = UserIdCompat.Companion;
        String pageId = null;
        String uidStrFromBundle = companion.readUidStrFromBundle(bundle, "anchor_id", "0");
        if (!companion.isValidUid(uidStrFromBundle)) {
            j = 0;
            bundle2 = enterLiveExtra;
            uidStrFromBundle = companion.readUidStrFromBundle(enterLiveExtra, "anchor_id", "0");
        } else {
            bundle2 = enterLiveExtra;
            j = 0;
        }
        Bundle bundle4 = bundle2.getBundle("live.intent.extra.ENTER_LIVE_EXTRA_V1");
        if (bundle4 != null) {
            string = bundle4.getString("pull_type");
        } else {
            string = null;
        }
        String string18 = bundle.getString("previous_page", "");
        String string19 = bundle.getString("link_user_id", "");
        String string20 = bundle.getString("is_fans", "");
        String string21 = bundle.getString("joint_anchor_id", "");
        String string22 = bundle.getString("live.intent.extra.SOURCE_EXTRA");
        String string23 = bundle.getString("scene_id");
        String string24 = bundle.getString("bar_type", "");
        String string25 = bundle.getString("enter_from_merge_recommend");
        int i4 = bundle2.getInt("live.intent.extra.ENTER_LIVE_ORDER", -1);
        String string26 = bundle2.getString("hotspot_title", "");
        boolean z = bundle.getBoolean("live.intent.extra.EXTRA_LIVE_IS_AUTO_ENTER_ROOM", false);
        String string27 = bundle2.getString("room_level", "");
        long j3 = bundle.getLong("preview_coupon_id");
        Bundle bundle5 = bundle.getBundle("live.intent.extra.BACK_PRE_ROOM_EXTRA");
        boolean z2 = bundle2.getBoolean("live.intent.extra.IS_BACK_PRE_ROOM_NOW", false);
        bundle.remove("live.intent.extra.EXTRA_LIVE_IS_AUTO_ENTER_ROOM");
        if (z) {
            str = "10";
        } else {
            str = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        map3.put("is_auto", str);
        C272960Ag7.LIZ("push_source", bundle2.getString("push_source", ""), map3);
        if (bundle.containsKey("with_digg_task")) {
            if (!bundle.getBoolean("with_digg_task")) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            map3.put("click_like_or_not", obj2);
        }
        C272960Ag7.LIZ("tag_info", bundle2.getString("live.intent.extra.TAG_INFO", ""), map3);
        C272960Ag7.LIZ("definition", bundle.getString("live.intent.extra.STREAM_DEFAULT_DEFINITION", ""), map3);
        C272960Ag7.LIZ("enter_action", bundle.getString("live.intent.extra.EXTRA_ROOM_ENTER_ACTION", ""), map3);
        if (OrientationUtils.LJIIL()) {
            str2 = "landscape";
        } else {
            str2 = "portrait";
        }
        map3.put("vs_screen_type", str2);
        map3.put("is_refresh_redistribute", bundle.getString("is_refresh_redistribute", "0"));
        if (room != null) {
            C279780Ar7.LIZ(room, true, liveRoomContainerContext.LJIL);
        }
        if (j3 > j) {
            map3.put("preview_extra_info", "ecom");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j3);
            sb.append("");
            map3.put("preview_coupon_id", StringBuilderCache.release(sb));
        }
        if (bundle5 != null) {
            bundle3 = bundle5.getBundle("log_extra");
        } else {
            bundle3 = null;
        }
        if (bundle3 != null) {
            Bundle bundle6 = bundle5.getBundle("log_extra");
            if (bundle6 != null) {
                string7 = bundle6.getString("enter_from_merge", "");
            } else {
                string7 = null;
            }
            if (!TextUtils.isEmpty(string7)) {
                map3.put("previous_page", string7);
                liveRoomContainerContext.LJJIFFI = string7;
            }
        } else if (Intrinsics.areEqual("draw", enterType) && !StringUtils.isEmpty(liveRoomContainerContext.LJJIFFI)) {
            map3.put("previous_page", liveRoomContainerContext.LJJIFFI);
        }
        if (StringUtils.equal(string25, "pop_card")) {
            map3.put("is_popcard", ProfileManager.VERSION);
        }
        if (i4 != -1) {
            map3.put("order", String.valueOf(i4));
        }
        map3.put("trending_topic", string26);
        C272960Ag7.LIZ("room_level", string27, map3);
        map3.put("room_id", String.valueOf(j2));
        map3.put("anchor_id", uidStrFromBundle);
        map3.put("request_id", string9);
        map3.put("log_pb", string16);
        if (room != null) {
            string2 = Integer.valueOf(room.getVRType()).toString();
        } else {
            string2 = null;
        }
        map3.put("vr_type", string2);
        if (room != null) {
            string3 = Integer.valueOf(room.getVRType()).toString();
        } else {
            string3 = null;
        }
        map3.put("is_vr_machine", string3);
        C272960Ag7.LIZ("link_user_id", string19, map3);
        C272960Ag7.LIZ("is_fans", string20, map3);
        C272960Ag7.LIZ("previous_page", string18, map3);
        if (!TextUtils.isEmpty(string21) && !Intrinsics.areEqual("0", string21)) {
            map3.put("joint_anchor_id", string21);
            map3.put("is_joint_room", ProfileManager.VERSION);
        }
        if (c921690Zz2 != null) {
            c921690Zz2.remove("is_joint_room");
            c921690Zz2.remove("joint_anchor_id");
        }
        C272960Ag7.LIZ("moment_room_source", string22, map3);
        C272960Ag7.LIZ("bar_type", string24, map3);
        if (!TextUtils.isEmpty(string23) && Intrinsics.areEqual("draw", enterType)) {
            map3.put("scene_id", string23);
        }
        map3.put("is_show_distant_module", String.valueOf(i));
        map3.put("is_same_city", String.valueOf(i2));
        map3.put("distinct_level", String.valueOf(i3));
        map3.put("distant_km", string17);
        map3.put("life_expand_product_sku_id", string14);
        map3.put("life_expand_type", string15);
        C272960Ag7.LIZ("is_life", String.valueOf(bundle.getInt("is_life")), map3);
        C272960Ag7.LIZ("vr_type", String.valueOf(bundle.getInt("vr_type")), map3);
        map3.put("growth_deepevent", ProfileManager.VERSION);
        map3.put("live_cover_mode", liveRoomContainerContext.LJIJJ);
        map3.put("request_page", string10);
        map3.put("anchor_type", string11);
        if (Intrinsics.areEqual("group_room", string13) && c271670Ae2 != null && (c275840Akl = c271670Ae2.LIZLLL) != null && c275840Akl.Zk1(j2)) {
            if (j2 == bundle2.getLong("merge_enter_room_id")) {
                map3.put("is_group_room_outer", ProfileManager.VERSION);
            } else {
                map3.put("is_group_room_outer", "0");
            }
        }
        C272960Ag7.LIZ("is_live_record", bundle2.getString("is_live_record"), map3);
        C272960Ag7.LIZ("is_watched_record", bundle2.getString("is_watched_record"), map3);
        C272960Ag7.LIZ("is_live_recall", bundle.getString("is_live_recall"), map3);
        C272960Ag7.LIZ("sub_info", string12, map3);
        C272960Ag7.LIZ("preview_extra_info", bundle2.getString("preview_extra_info", ""), map3);
        C272960Ag7.LIZ("is_expand_area", bundle.getString("is_expand_area"), map3);
        C272960Ag7.LIZ("expand_type", bundle.getString("expand_type"), map3);
        C272960Ag7.LIZ("cover_type", bundle2.getString("cover_type", ""), map3);
        if (bundle2.containsKey("is_auto_enter")) {
            map3.put("is_auto_enter", ProfileManager.VERSION);
        }
        if (!z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map3.put("is_return", obj);
        Bundle bundle7 = sessionContext.LJIILJJIL;
        if (bundle7 != null) {
            string4 = bundle7.getString("is_preview", "0");
        } else {
            string4 = null;
        }
        map3.put("is_preview", string4);
        map3.put("is_sale", "unknown");
        Bundle bundle8 = sessionContext.LJIILJJIL;
        if (bundle8 != null) {
            string5 = Integer.valueOf(bundle8.getInt("orientation")).toString();
        } else {
            string5 = null;
        }
        map3.put("orientation", string5);
        if (!TextUtils.isEmpty(string) && TextUtils.equals("click", enterType)) {
            map3.put("pull_type", string);
        }
        C272960Ag7.LIZ("live_window_mode", bundle.getString("live.intent.extra.WINDOW_MODE", ""), map3);
        if (liveRoomContainerContext.LJJII) {
            C272960Ag7.LIZ("request_id", bundle2.getString("request_id"), map3);
            C272960Ag7.LIZ("log_pb", bundle2.getString("log_pb"), map3);
            C277990AoE.LJI(bundle, liveRoomContainerContext.LJJII);
            liveRoomContainerContext.LJJII = false;
        } else {
            if (c921690Zz2 != null) {
                c921690Zz2.LJFF = String.valueOf(j2);
                c921690Zz2.LJI = ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).getCurrentUserIdStr();
            }
            C277990AoE.LJI(bundle, liveRoomContainerContext.LJJII);
        }
        String string28 = bundle.getString("game_promote_game_name");
        String string29 = bundle.getString("game_promote_game_id");
        String string30 = bundle.getString("game_promote_if_broadcast_promoted_same");
        if (string30 == null) {
            string30 = "";
        }
        long j4 = bundle.getLong("is_game_promote_room");
        String string31 = bundle.getString("game_promote_live_cell_value");
        C272960Ag7.LIZ("is_game_promote_room", String.valueOf(j4), map3);
        if (j4 == 1) {
            map3.put("game_promote_if_broadcast_promoted_same", string30);
            C272960Ag7.LIZ("game_promote_game_name", string28, map3);
            C272960Ag7.LIZ("game_promote_game_id", string29, map3);
            C272960Ag7.LIZ("game_promote_live_cell_value", string31, map3);
        }
        C272960Ag7.LIZ("game_promote_gift_type", bundle.getString("game_promote_gift_type"), map3);
        if (room != null) {
            compoundSceneType = room.getCompoundSceneType();
        } else {
            compoundSceneType = 0;
        }
        C272960Ag7.LIZ("dual_live_type", String.valueOf(compoundSceneType), map3);
        Intrinsics.checkNotNull(string8);
        int i5 = bundle.getInt("is_ecom", 0);
        int i6 = bundle.getInt("has_ecom_tag");
        if (i5 != 0) {
            map3.put("is_ecom", ProfileManager.VERSION);
        }
        map3.put("has_ecom_tag", String.valueOf(i6));
        if (Intrinsics.areEqual("order_center", string8) || Intrinsics.areEqual("xtab_homepage", string8) || StringsKt__StringsJVMKt.startsWith$default(string8, "guessyoulike_", false, 2, null)) {
            String string32 = bundle2.getString("click_order", "");
            if (!StringUtils.isEmpty(bundle2.getString("draw_order", ""))) {
                ecLogShowData.LIZ = string32;
            } else {
                if (c271670Ae2 == null || (liveVerticalViewPager = c271670Ae2.LJ) == null || (string6 = Integer.valueOf(liveVerticalViewPager.getCurrentItem()).toString()) == null) {
                    string6 = "0";
                }
                ecLogShowData.LIZ = string6;
            }
            C272960Ag7.LIZ("click_order", string32, map3);
            map3.put("draw_order", ecLogShowData.LIZ);
        }
        if (liveRoomContainerContext.LJJII) {
            C272960Ag7.LIZ("preview_extra_info_amt", bundle.getString("preview_extra_info_amt", ""), map3);
        }
        C272960Ag7.LIZ("bubble_title", bundle.getString("vs_highlight_play_from_tips_title", ""), map3);
        C272960Ag7.LIZ("highlight_id", bundle.getString("vs_highlight_play_from_id", ""), map3);
        if (bundle.getBoolean("vs_highlight_play", false)) {
            map3.put("is_bubble", ProfileManager.VERSION);
        }
        if (!bundle.containsKey("paid_room") && !bundle.containsKey("subscribe_room")) {
            if (bundle2.containsKey("paid_room")) {
                C07R7.LIZ(bundle2, map3);
            }
        } else {
            C07R7.LIZ(bundle, map3);
        }
        C930870aDq c930870aDq = LiveVSLog.p;
        if (c921690Zz2 != null) {
            map = c921690Zz2.LIZ;
        } else {
            map = null;
        }
        c930870aDq.getClass();
        C930870aDq.LJ(map);
        if ((bundle.getParcelable("live.intent.extra.VS_LOG_EXTRA") instanceof LiveVSLog) && (liveVSLog = (LiveVSLog) bundle.getParcelable("live.intent.extra.VS_LOG_EXTRA")) != null) {
            C930870aDq.LJI(liveVSLog, map3);
            if (c921690Zz2 != null) {
                map2 = c921690Zz2.LIZ;
            } else {
                map2 = null;
            }
            C930870aDq.LJI(liveVSLog, map2);
        }
        C272960Ag7.LIZ("preview_extra_info", LiveAdLog.inst().getAdxCoinTaskKey(), map3);
        FrameLayout frameLayout = liveRoomContainerContext.LJIIIZ;
        if (frameLayout != null && (iBcmSearchTrack = (IBcmSearchTrack) ServiceManager.getService(IBcmSearchTrack.class)) != null) {
            pageId = iBcmSearchTrack.getPageId(frameLayout);
        }
        C272960Ag7.LIZ("preview_extra_info", LiveAdLog.inst().getAdxCoinTaskKey(), map3);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LiveSearchLog liveSearchLog = new LiveSearchLog();
        liveSearchLog.setRoomId(j2);
        liveSearchLog.setBtmPageId(pageId);
        LiveDrawerLog liveDrawerLog = new LiveDrawerLog();
        liveDrawerLog.setRoomId(j2);
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live_view";
        c274780Aj3.LJI = enterType;
        iLiveLoggerLIZLLL.sendLog("rec_live_play", map3, LiveShareLog.class, C1777606qx.class, LiveEndPageLog.class, Room.class, liveSearchLog, liveDrawerLog, c274780Aj3, LiveAdLog.inst());
    }
}
