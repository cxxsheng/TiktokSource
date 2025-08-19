package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.param.FeedParam;

/* renamed from: X.19e3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21629219e3 {
    public static boolean LIZIZ(FeedParam feedParam) {
        if (feedParam == null) {
            return false;
        }
        int pageType = feedParam.getPageType();
        if (pageType != 1000 && pageType != 2000) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(String str) {
        if (!TextUtils.equals("from_follow_page", str) && !TextUtils.equals("from_user_state_tab", str) && !TextUtils.equals("from_chat", str) && !TextUtils.equals("from_launch_forward", str) && !TextUtils.equals("from_forward_push", str) && !TextUtils.equals("from_familiar_tab", str)) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(String str) {
        if (!"homepage_hot".equals(str) && !"message".equals(str) && !"homepage_follow".equals(str) && !"homepage_familiar".equals(str) && !"from_follow_page".equals(str) && !"from_chat".equals(str) && !"from_launch_forward".equals(str) && !"from_forward_push".equals(str) && !"from_familiar_tab".equals(str)) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(String str) {
        if (!TextUtils.equals("from_follow_page", str) && !TextUtils.equals("from_search_common", str) && !TextUtils.equals("from_user_state_tab", str) && !TextUtils.equals("from_search_mix", str) && !TextUtils.equals("from_poi_detail", str) && !TextUtils.equals("poi_rate", str) && !TextUtils.equals("from_commerce_banner", str) && !TextUtils.equals("from_familiar_tab", str) && !TextUtils.equals("from_search_compilation", str) && !TextUtils.equals("from_search_ad_no_request", str) && !TextUtils.equals("from_search_recalled_challenge", str) && !TextUtils.equals("trending_page", str) && !TextUtils.equals("from_search_commodity", str) && !TextUtils.equals("from_search", str) && !TextUtils.equals("search_discussion", str) && !TextUtils.equals("from_mix_video", str) && !TextUtils.equals("from_playlet_video", str) && !TextUtils.equals("circle_detail", str) && !TextUtils.equals("from_city_card", str) && !TextUtils.equals("from_vs_card", str) && !TextUtils.equals("rn_rank_list", str) && !TextUtils.equals("from_game_card", str) && !TextUtils.equals("from_no_request", str) && !TextUtils.equals("poi_rate_flow_feed", str) && !TextUtils.equals("compilation_play", str) && !TextUtils.equals("playlist_detail", str) && !TextUtils.equals("poi_coi_page", str) && !TextUtils.equals("from_search_live", str) && !TextUtils.equals("poi_ugc_flow_feed", str) && !TextUtils.equals("from_topic_detail", str) && !TextUtils.equals("from_ec_search_commodity", str) && !TextUtils.equals("album_page", str)) {
            return false;
        }
        return true;
    }
}
