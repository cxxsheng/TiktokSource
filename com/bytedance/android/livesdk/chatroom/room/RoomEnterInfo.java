package com.bytedance.android.livesdk.chatroom.room;

import X.AnonymousClass0765;
import X.BinderC280170Ark;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils;
import com.bytedance.android.livesdkapi.depend.model.live.LinkerDetail;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class RoomEnterInfo {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final long LJIIJJI;
    public final String LJIIL;
    public final int LJIILIIL;
    public final LinkerDetail LJIILJJIL;
    public final boolean LJIILL;
    public final String LJIILLIIL;
    public final AnonymousClass0765 LJIIZILJ;
    public final String LJIJ;
    public final String LJIJI;
    public final Bundle LJIJJ;
    public final String LJIJJLI;
    public final String LJIL;
    public final String LJJ;
    public final int LJJI;
    public final String LJJIFFI;
    public final int LJJII;
    public final String LJJIII;
    public final long LJJIIJ;
    public final int LJJIIJZLJL;
    public final Bundle LJJIIZ;
    public final long LJJIIZI;
    public final boolean LJJIJ;
    public final String LJJIJIIJI;
    public final String LJJIJIIJIL;

    public final String getEcoGoodsIds() {
        return this.LJJ;
    }

    public final String getEnterAdType() {
        return this.LJ;
    }

    public final Bundle getEnterArgs() {
        return this.LJIJJ;
    }

    public final Bundle getEnterExtra() {
        return this.LJJIIZ;
    }

    public final String getEnterFromRecommend() {
        return this.LIZJ;
    }

    public final String getEnterLiveSource() {
        return this.LIZIZ;
    }

    public final String getEnterMerge() {
        return this.LIZLLL;
    }

    public final String getEnterMethod() {
        return this.LJFF;
    }

    public final String getEnterType() {
        return this.LIZ;
    }

    public final boolean getFromNotification() {
        return this.LJJIJ;
    }

    public final String getJointAnchorId() {
        return this.LJJIJIIJIL;
    }

    public final String getLinkGuestUserId() {
        return this.LJJIJIIJI;
    }

    public final LinkerDetail getLinkerDetail() {
        return this.LJIILJJIL;
    }

    public final String getLinkerMap() {
        return this.LJIIL;
    }

    public final String getLogPb() {
        return this.LJIIJ;
    }

    public final String getRequestId() {
        return this.LJIIIZ;
    }

    public final int getScenario() {
        return this.LJJIIJZLJL;
    }

    public final String getSchema() {
        return this.LJIILLIIL;
    }

    public final String getSecDouPlusBuyerId() {
        return this.LJIL;
    }

    public final String getSecRenQiBaoBuyerId() {
        return this.LJIJJLI;
    }

    public final long getShareUserId() {
        return this.LJJIIJ;
    }

    public final String getShopGuideId() {
        return this.LJJIFFI;
    }

    public final String getSourceType() {
        return this.LJII;
    }

    public final String getTagId() {
        return this.LJIJI;
    }

    public final int getUiLayout() {
        return this.LJIILIIL;
    }

    public final long getUserFrom() {
        return this.LJIIJJI;
    }

    public final long getVideoId() {
        return this.LJJIIZI;
    }

    public final AnonymousClass0765 getVsLogExtra() {
        return this.LJIIZILJ;
    }

    public final boolean isLoyalAudience() {
        return this.LJIILL;
    }

    public final String getLiveReason() {
        Bundle bundle = this.LJJIIZ;
        if (bundle != null) {
            return bundle.getString("live_reason");
        }
        return null;
    }

    public final int getRoomType() {
        int i = this.LJJII;
        if (i != 14) {
            if (i != 15) {
                return 0;
            }
            return 7;
        }
        return 6;
    }

    public RoomEnterInfo(Bundle args) {
        String string;
        String string2;
        boolean z;
        String strOptString;
        long jLongValue;
        long j;
        String string3;
        String string4;
        String string5;
        Long longOrNull;
        Bundle bundle;
        Intrinsics.checkNotNullParameter(args, "args");
        this.LIZ = args.getString("live.intent.extra.ENTER_TYPE", "click");
        this.LIZIZ = args.getString("live.intent.extra.ENTER_LIVE_SOURCE", "");
        this.LIZJ = args.getString("enter_from_merge_recommend");
        this.LIZLLL = args.getString("enter_from_merge");
        if (TextUtils.isEmpty(args.getString("enter_from_ad_type"))) {
            Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(args);
            if (enterLiveExtra != null) {
                string = enterLiveExtra.getString("enter_from_ad_type");
            } else {
                string = null;
            }
        } else {
            string = args.getString("enter_from_ad_type");
        }
        this.LJ = string;
        this.LJFF = args.getString("enter_method");
        if (args.getBundle("MERGE_WIDGET_ENTER_BUNDLE") == null || (bundle = args.getBundle("MERGE_WIDGET_ENTER_BUNDLE")) == null || !bundle.containsKey("click_method")) {
            string2 = "";
        } else {
            Bundle bundle2 = args.getBundle("MERGE_WIDGET_ENTER_BUNDLE");
            if (bundle2 != null) {
                string2 = bundle2.getString("click_method");
            } else {
                string2 = null;
            }
        }
        this.LJI = string2;
        this.LJII = args.getString("live.intent.extra.SOURCE_EXTRA");
        this.LJIIIIZZ = UserIdCompat.Companion.readUidStrFromBundle(args, "enter_from_user_id", "0");
        this.LJIIIZ = args.getString("live.intent.extra.REQUEST_ID", null);
        this.LJIIJ = args.getString("live.intent.extra.LOG_PB", null);
        this.LJIIJJI = args.getLong("live.intent.extra.USER_FROM", 0L);
        this.LJIIL = args.getString("extra_live_room_linker_map", null);
        this.LJIILIIL = args.getInt("extra_live_room_ui_layout", 0);
        this.LJIILJJIL = (LinkerDetail) BinderC280170Ark.LIZ(args, "extra_live_room_linker_detail");
        this.LJIILL = args.getBoolean("live.intent.extra.IS_LOYAL_AUDIENCE", false);
        this.LJIILLIIL = args.getString("extra_live_enter_room_handle_schema");
        this.LJIIZILJ = new AnonymousClass0765(args);
        String string6 = args.getString("source");
        this.LJIJ = string6 == null ? "" : string6;
        this.LJIJI = args.getString("tag_id", null);
        this.LJIJJ = args;
        this.LJIJJLI = args.getString("ren_qi_bao_sec_buyer_id", "");
        this.LJIL = args.getString("dou_plus_sec_buyer_id", "");
        this.LJJ = args.getString("video_goods_ids", null);
        this.LJJI = args.getInt("is_auto_enter", 0);
        args.getLong("live.intent.extra.EXTRA_VS_MATCH_ID", 0L);
        String string7 = args.getString("ecom_live_params", null);
        if (string7 != null && string7.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            strOptString = null;
        } else {
            try {
                strOptString = new JSONObject(new JSONObject(string7).optString("pass_through_log_data")).optString("shop_guide_id");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.r.roo60", "maksho1guid", "java/lang/Exception", ProfileManager.VERSION);
                strOptString = null;
            }
        }
        this.LJJIFFI = args.getString("shop_guide_id", strOptString);
        this.LJJII = args.getInt("live.intent.extra.ITEM_TYPE", 1);
        String string8 = args.getString("live.intent.extra.EXTRA_ROOM_UNIQUE_KEY");
        this.LJJIII = string8 == null ? "" : string8;
        String string9 = args.getString("share_user_id");
        if (string9 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(string9)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        this.LJJIIJ = jLongValue;
        this.LJJIIJZLJL = args.getInt("live.intent.extra.SCENARIO", 0);
        Bundle enterLiveExtra2 = RoomBundleUtilsKt.getEnterLiveExtra(args);
        this.LJJIIZ = enterLiveExtra2;
        if (enterLiveExtra2 != null) {
            j = enterLiveExtra2.getLong("video_id", 0L);
        } else {
            j = 0;
        }
        this.LJJIIZI = j;
        this.LJJIJ = args.getBoolean("from_notification", false);
        this.LJJIJIIJI = args.getString("link_user_id", null);
        this.LJJIJIIJIL = args.getString("joint_anchor_id", null);
        TextUtils.isEmpty(args.getString("joint_anchor_id", null));
        if (TextUtils.isEmpty(this.LJIIIZ)) {
            if (enterLiveExtra2 != null) {
                string5 = enterLiveExtra2.getString("live.intent.extra.REQUEST_ID");
                if (string5 == null) {
                    string5 = enterLiveExtra2.getString("request_id", "");
                }
            } else {
                string5 = null;
            }
            this.LJIIIZ = string5;
        }
        if (TextUtils.isEmpty(this.LJIIJ)) {
            if (enterLiveExtra2 != null) {
                string4 = enterLiveExtra2.getString("live.intent.extra.LOG_PB");
                if (string4 == null) {
                    string4 = enterLiveExtra2.getString("log_pb", "");
                }
            } else {
                string4 = null;
            }
            this.LJIIJ = string4;
        }
        if (this.LJIIJJI == 0) {
            this.LJIIJJI = enterLiveExtra2 != null ? enterLiveExtra2.getLong("live.intent.extra.USER_FROM", 0L) : 0L;
        }
        if (this.LIZJ == null) {
            if (enterLiveExtra2 != null) {
                string3 = enterLiveExtra2.getString("enter_from_merge_recommend", "");
            } else {
                string3 = null;
            }
            this.LIZJ = string3;
        }
        if (RoomBundleUtilsKt.getPullStreamData(args) != null && args.getLong("live.intent.extra.ITEM_ID", 0L) > 0 && args.getInt("live.intent.extra.ITEM_TYPE", -1) != -1 && TextUtils.isEmpty(args.getString("live.intent.extra.EXTRA_VS_ENTER_TYPE", ""))) {
            Bundle bundleBinderData = LiveBundleOptUtils.getBundleBinderData(args, "live.intent.extra.ENTER_LIVE_EXTRA");
            if (TextUtils.isEmpty(bundleBinderData != null ? bundleBinderData.getString("live.intent.extra.EXTRA_VS_ENTER_TYPE", "") : null)) {
                this.LJIIZILJ.getClass();
            }
        }
        AnonymousClass0765 anonymousClass0765 = this.LJIIZILJ;
        if (enterLiveExtra2 != null) {
            enterLiveExtra2.getString("live_reason", "");
        }
        anonymousClass0765.getClass();
    }
}
