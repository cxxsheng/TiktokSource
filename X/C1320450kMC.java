package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotspot.HotSpotDetailActivity;
import com.ss.android.ugc.aweme.hotspot.track.YSZAnchorTrackExtension;
import com.ss.android.ugc.aweme.hotspot.utils.HotSpotDetailPageType;
import com.ss.android.ugc.aweme.hotspot.utils.HotSpotPageState;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kMC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1320450kMC {
    public static void LIZJ(Context context, HotSpotParam param, String str, int i) {
        String str2 = str;
        if ((i & 4) != 0) {
            str2 = null;
        }
        Intrinsics.checkNotNullParameter(param, "param");
        if (context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, LIZ(context, param, str2, false, null, false));
        }
    }

    public static Intent LIZ(Context context, HotSpotParam param, String str, boolean z, String str2, boolean z2) {
        String refer;
        boolean z3;
        Serializable serializable;
        String str3;
        HotListStruct hotListStruct;
        HashMap<String, String> extra;
        int iHashCode;
        Intrinsics.checkNotNullParameter(param, "param");
        if (TextUtils.isEmpty(param.getRefer())) {
            refer = "trending_page";
        } else {
            refer = param.getRefer();
        }
        Intent intent = new Intent(context, (Class<?>) HotSpotDetailActivity.class);
        String keyword = param.getKeyword();
        if (keyword == null) {
            keyword = "热点NRH";
        }
        intent.putExtra("hot_search_key", keyword);
        intent.putExtra("item_id_list", param.getItemIdList());
        intent.putExtra("refer", refer);
        intent.putExtra("video_from", "trending_page");
        if (!z && !param.shouldOpenRankList) {
            z3 = false;
        } else {
            z3 = true;
        }
        intent.putExtra("is_hot_search_key", z3);
        intent.putExtra("extra_key_word_type", param.getWordType());
        intent.putExtra("enter_from", param.getEnterFrom());
        intent.putExtra("previous_page", param.getPreviousPage());
        intent.putExtra("id", str);
        intent.putExtra("outid", str2);
        intent.putExtra("hot_is_ad", param.isAd());
        intent.putExtra("is_trending", param.getTrending());
        intent.putExtra("outer_aweme_id", param.getOutAwemeId());
        intent.putExtra("back_to", param.getBackTo());
        intent.putExtra("from_new_nearby", param.getFromNewNearbyTag());
        intent.putExtra("trending_rank", param.getPosition());
        intent.putExtra("city_code", param.getCityCode());
        intent.putExtra("list_item_id", param.getListItemId());
        intent.putExtra("search_result_id", param.getSearchResultId());
        intent.putExtra("react_id", param.getReactId());
        HashMap<String, String> map = param.logExtra;
        if (map != null && !map.isEmpty()) {
            serializable = param.logExtra;
        } else {
            serializable = param.logExtraStr;
        }
        intent.putExtra("feed_param_log_extra", serializable);
        intent.putExtra("feed_param_extra", param.extra);
        intent.putExtra("search_id", param.getSearchId());
        intent.putExtra("enter_from", param.getEnterFrom());
        intent.putExtra("enter_method", param.getEnterMethod());
        intent.putExtra("live_enter_method", param.getEnterMethod());
        intent.putExtra("live.intent.extra.ENTER_TYPE", param.getLiveActionType());
        intent.putExtra("ysz_cid", param.getYSZCid());
        C1070910dri.b = param;
        Map<String, String> map2 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ysz_cid", param.getYSZCid()));
        Intrinsics.checkNotNullParameter(map2, "map");
        ConcurrentHashMap<String, Map<String, String>> concurrentHashMap = YSZAnchorTrackExtension.LIZIZ;
        concurrentHashMap.put("play_time", map2);
        Map<String, String> map3 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ysz_cid", param.getYSZCid()));
        Intrinsics.checkNotNullParameter(map3, "map");
        concurrentHashMap.put("stay_time", map3);
        if (context != null) {
            Activity activityByContext = AhaUtil.Companion.activity().getActivityByContext(context);
            if (activityByContext != null) {
                iHashCode = activityByContext.hashCode();
            } else {
                iHashCode = -1;
            }
            intent.putExtra("enter_from_hash_code", iHashCode);
        }
        if (param.isFromSearchTimeLine()) {
            intent.putExtra("search_id", param.getSearchId());
            intent.putExtra("search_result_id", param.getSearchResultId());
            intent.putExtra("list_item_id", param.getListItemId());
        }
        if (z2) {
            intent.putExtra("enter_bar_from", BottomBarName.TRENDING_PAGE.getNameValue());
        }
        if (!Intrinsics.areEqual(refer, "homepage_fresh_topic") || param.getFromNewNearbyTag()) {
            C1320460kMD.LIZ(param);
        }
        if (param.extra.get("need_popup_board") != null) {
            intent.putExtra("need_popup_board", param.extra.get("need_popup_board"));
        } else {
            Aweme awemeById = AwemeService.LJIJI().getAwemeById(param.getOutAwemeId());
            if (awemeById != null && (hotListStruct = awemeById.getHotListStruct()) != null && (extra = hotListStruct.getExtra()) != null) {
                str3 = extra.get("need_popup_board");
            } else {
                str3 = null;
            }
            intent.putExtra("need_popup_board", str3);
        }
        HotSpotDetailPageType page = HotSpotDetailPageType.HOTSPOT_FEED;
        String previousPage = param.getPreviousPage();
        Intrinsics.checkNotNullParameter(page, "page");
        C1077980e37.LIZJ = page;
        C1077980e37.LIZLLL = previousPage;
        C1077980e37.LIZ(HotSpotPageState.INTERCEPTOR_START, false);
        if (C554210Lhg.LIZ && (context instanceof Activity)) {
            DetailFeedManager.LIZJ((Activity) context);
        }
        C20123413hl.LJ(refer);
        C1077980e37.LIZ(HotSpotPageState.CALL_START_ACTIVITY, false);
        C1077980e37.LIZLLL = param.getPreviousPage();
        return intent;
    }
}
