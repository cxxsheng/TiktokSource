package com.bytedance.android.gamecp.business.gamedetail.base.track;

import X.C1627510sLS;
import X.C183P;
import X.C19552811Vb;
import X.C19617511iM;
import X.C19617711iO;
import X.C19619511ig;
import X.InterfaceC19642211mL;
import com.bytedance.android.gamecp.business.GamePlatformType;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostLogService;
import com.bytedance.android.gamecp.host_api.service.IHostUserService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS71S1000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameDetailTrackV2 {
    public static C19617511iM LIZ;

    static {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19617511iM.class);
        if (!(c1627510sLSLJFF instanceof C19617511iM)) {
            c1627510sLSLJFF = null;
        }
        LIZ = (C19617511iM) c1627510sLSLJFF;
    }

    public static String LIZ() {
        String currentUserId;
        InterfaceC19642211mL interfaceC19642211mLUser;
        IHostUserService userService = HostProxy.getHostService().getUserService();
        if (userService != null && (interfaceC19642211mLUser = userService.user()) != null) {
            currentUserId = interfaceC19642211mLUser.getCurrentUserId();
        } else {
            currentUserId = null;
        }
        return String.valueOf(currentUserId);
    }

    public static void LIZJ(boolean z) {
        String str;
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("identity", "user");
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[1] = TuplesKt.to("if_cancel_confirmed", str);
        LJII("livesdk_game_promote_user_cancel_comment_click", MapsKt__MapsKt.mutableMapOf(pairArr), null);
    }

    public static void LIZLLL(long j, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        LJII("livesdk_game_promote_user_comment_page_explore_duration", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("identity", "user"), TuplesKt.to("watch_duration", String.valueOf(j / 1000)), TuplesKt.to("enter_from", enterFrom)), null);
    }

    public static void LIZIZ(long j, String commentLocation) {
        Intrinsics.checkNotNullParameter(commentLocation, "commentLocation");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("promote_detail_tab", "tab_game_detail"), TuplesKt.to("click_location", UGCMonitor.EVENT_COMMENT), TuplesKt.to("total_cnt", String.valueOf(j)));
        if (Intrinsics.areEqual(UGCMonitor.EVENT_COMMENT, UGCMonitor.EVENT_COMMENT)) {
            mapMutableMapOf.put("comment_location", commentLocation);
        }
        LJII("livesdk_game_promote_user_promote_detail_outlook_more_click", mapMutableMapOf, null);
    }

    public static void LJI(String str, String str2, Map map) {
        HashMap map2 = (HashMap) map;
        CharSequence charSequence = (CharSequence) map2.get(str);
        if (charSequence == null || StringsKt__StringsKt.isBlank(charSequence)) {
            map2.put(str, str2);
        }
    }

    public static void LJ(String adType, String score, String enterFrom) {
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(score, "score");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        LJII("livesdk_game_promote_user_promote_detail_game_rating_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("game_ad_type", adType), TuplesKt.to("game_rating", score), TuplesKt.to("enter_from", enterFrom)), null);
    }

    public static void LJIIIIZZ(String label, C19617711iO adParams, String str) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(adParams, "adParams");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Constants.APP_ID, String.valueOf(HostProxy.getHostService().getHostContext().getAppId())), TuplesKt.to("group_id", String.valueOf(adParams.LIZIZ)), TuplesKt.to("owner_id", String.valueOf(adParams.LIZJ)), TuplesKt.to("author_id", String.valueOf(adParams.LIZJ)), TuplesKt.to("anchor_id", String.valueOf(adParams.LIZLLL)), TuplesKt.to("anchor_type", String.valueOf(adParams.LJ)), TuplesKt.to("user_id", HostProxy.getHostService().getUserService().getCurUserId()), TuplesKt.to("enter_from", String.valueOf(str)), TuplesKt.to("download_status", String.valueOf(adParams.LJI)));
        IHostLogService logService = HostProxy.getHostService().getLogService();
        String str2 = adParams.LIZIZ;
        String str3 = adParams.LJFF;
        String str4 = adParams.LIZ;
        if (str4 == null) {
            str4 = "";
        }
        logService.LJJLIIIJJI(label, str2, str3, str3, str4, mapMutableMapOf);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(java.lang.String r6, java.util.Map r7, java.util.Map r8) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.base.track.GameDetailTrackV2.LJII(java.lang.String, java.util.Map, java.util.Map):void");
    }

    public static void LJFF(String enterFrom, String gameAdType, String gameAdShowType, String videoSwitch, String playerDirection, String couponType, String isActive, String tabList, String downloadNum, String str, String isOnLine, String isBook, String pageType, String traceId, String str2, String str3, String str4, String str5, GamePlatformType gamePlatformType, C19619511ig c19619511ig) throws JSONException {
        long jLongValue;
        Long longOrNull;
        String str6;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(gameAdType, "gameAdType");
        Intrinsics.checkNotNullParameter(gameAdShowType, "gameAdShowType");
        Intrinsics.checkNotNullParameter(videoSwitch, "videoSwitch");
        Intrinsics.checkNotNullParameter(playerDirection, "playerDirection");
        Intrinsics.checkNotNullParameter(couponType, "couponType");
        Intrinsics.checkNotNullParameter(isActive, "isActive");
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        Intrinsics.checkNotNullParameter(downloadNum, "downloadNum");
        Intrinsics.checkNotNullParameter(isOnLine, "isOnLine");
        Intrinsics.checkNotNullParameter(isBook, "isBook");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(traceId, "traceId");
        Intrinsics.checkNotNullParameter(gamePlatformType, "gamePlatformType");
        boolean z = false;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", enterFrom), TuplesKt.to("game_ad_type", gameAdType), TuplesKt.to("show_type", gameAdShowType), TuplesKt.to("video_switch", videoSwitch), TuplesKt.to("player_direction", playerDirection), TuplesKt.to("coupon_type", couponType), TuplesKt.to("is_active", isActive), TuplesKt.to("tab_list", tabList), TuplesKt.to("download_num", downloadNum), TuplesKt.to("online_or_not", isOnLine), TuplesKt.to("is_book", isBook), TuplesKt.to("page_type", pageType), TuplesKt.to("trace_id", traceId));
        if (str.length() > 0) {
            mapMutableMapOf.put("is_task", str);
        }
        String str7 = null;
        if (gamePlatformType == GamePlatformType.MOBILE_GAME) {
            if (str5 == null) {
                str6 = "";
            } else {
                str6 = str5;
            }
            C19552811Vb.LIZ(str6, mapMutableMapOf, new ALambdaS71S1000000_20("livesdk_game_promote_user_promote_detail_show", 0));
        } else {
            LJII("livesdk_game_promote_user_promote_detail_show", mapMutableMapOf, null);
        }
        if (c19619511ig != null && c19619511ig.LJIIJ == 0) {
            z = true;
        }
        if (z) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("anchor_id", str2);
            jSONObject.putOpt("room_id", str3);
            jSONObject.putOpt("game_name", str4);
            jSONObject.putOpt("game_id", str5);
            if (str3 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str3)) != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            C19552811Vb.LJFF("othershow", "landing_page_new", Long.valueOf(jLongValue), jSONObject, true);
        }
        if (c19619511ig != null) {
            str7 = c19619511ig.LJJLIIIJ;
        }
        if (Intrinsics.areEqual(str7, ProfileManager.VERSION) && c19619511ig.LJIIJ == 1) {
            LJIIIIZZ("othershow", new C19617711iO(c19619511ig.LJJJJZI, c19619511ig.LJJJLIIL, c19619511ig.LJJJLL, c19619511ig.LJJJLZIJ, c19619511ig.LJJJZ, c19619511ig.LJJL, ""), enterFrom);
        }
    }
}
