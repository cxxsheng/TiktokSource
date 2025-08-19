package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.detail.MixSearchReRankAnchorSettings;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.19e4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21629319e4 {
    public static String LIZ;
    public static String LIZIZ;

    public static boolean LIZIZ(Aweme aweme) {
        String str;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!C21629519e6.LJJIJLIJ(aweme) || (str = LIZ) == null || !StringsKt__StringsJVMKt.equals$default(str, aweme.getAid(), false, 2, null)) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(String str) {
        if (!TextUtils.equals(str, "from_follow_tab") && !TextUtils.equals("poi_page", str) && !TextUtils.equals("poi_grid_travel", str) && !TextUtils.equals("from_nearby", str) && !TextUtils.equals("from_search", str) && !TextUtils.equals("from_search_similar_aweme", str) && !C21629219e3.LIZLLL(str)) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(String str) {
        if (!LIZ(str) && !Intrinsics.areEqual(str, "from_interest_album") && !Intrinsics.areEqual(str, "from_search_common") && !TextUtils.equals("poi_grid_travel", str) && !TextUtils.equals("poi_multi_colums", str) && !TextUtils.equals("from_poi_categorized", str) && !TextUtils.equals("from_search_jedi", str) && !TextUtils.equals("potential_friends", str) && !TextUtils.equals("from_no_request", str) && !TextUtils.equals("from_anchor_video", str) && !TextUtils.equals("from_profile_self", str) && !TextUtils.equals("from_profile_other", str) && !TextUtils.equals("from_rec_large_card", str) && !TextUtils.equals("from_relation_list_card", str) && !TextUtils.equals("from_commerce_banner", str) && !TextUtils.equals("from_visual_search_result", str) && !TextUtils.equals("poi_rate", str) && !TextUtils.equals("poi_rate_list", str) && !TextUtils.equals("poi_map", str) && !TextUtils.equals("from_familiar_tab", str) && !TextUtils.equals("from_channel", str) && !TextUtils.equals("poi_street", str) && !TextUtils.equals("from_search_commodity", str) && !TextUtils.equals("from_search_photo", str) && !TextUtils.equals("from_mix_detail", str) && !TextUtils.equals("from_search_live", str) && !TextUtils.equals("trending_page", str) && !TextUtils.equals("trending_detail_subpage", str) && !TextUtils.equals("fast_window", str) && !TextUtils.equals("from_follow_often_watch", str) && !TextUtils.equals("from_search_recalled_challenge", str) && !TextUtils.equals("from_search_mix_live", str) && !TextUtils.equals("circle_detail", str) && !TextUtils.equals("from_city_card", str) && !TextUtils.equals("from_game_card", str) && !TextUtils.equals("rn_rank_list", str) && !TextUtils.equals("from_search_ad_collect", str) && !TextUtils.equals("homepage_learn", str) && !TextUtils.equals("forward_merge_page", str) && !Intrinsics.areEqual("poi_rate_flow_feed", str) && !Intrinsics.areEqual("poi_coi_page", str) && !Intrinsics.areEqual("poi_ugc_flow_feed", str) && !Intrinsics.areEqual("from_recent_update", str) && !Intrinsics.areEqual("special_column", str) && !Intrinsics.areEqual("from_topic_detail", str) && !Intrinsics.areEqual("from_experience_detail", str) && !Intrinsics.areEqual("from_search_module_detail", str) && !TextUtils.equals("from_profile_visit_store", str) && !TextUtils.equals("from_shopping_common_proxy", str) && !TextUtils.equals("from_ec_search_commodity", str) && !TextUtils.equals("school_detail_player", str) && !TextUtils.equals("follow_new_feed_detail", str) && !TextUtils.equals("album_page", str) && !TextUtils.equals("from_story_flow", str) && !TextUtils.equals("from_search_ai", str)) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(Aweme aweme, String str, int i, boolean z, boolean z2, String str2, long j, boolean z3, Integer num, boolean z4, String str3) {
        if (aweme == null) {
            return;
        }
        ISearchService.Companion companion = ISearchService.LIZ;
        boolean zLLJLILLLLZIIL = ISearchService.Companion.LIZ(companion).LLJLILLLLZIIL();
        if (LIZJ(str) && !LIZIZ(aweme)) {
            int iIntValue = -1;
            if (aweme.getSearchPosition() == -1 || (aweme.getSearchPosition() != 0 || TextUtils.equals("from_search_mix", str) ? !(zLLJLILLLLZIIL || !TextUtils.equals("from_mix_video", str)) : !(zLLJLILLLLZIIL && TextUtils.equals("from_mix_video", str))) || ((!((Boolean) MixSearchReRankAnchorSettings.LIZ.getValue()).booleanValue() && !zLLJLILLLLZIIL && TextUtils.equals("from_search_mix", str) && z) || LIZIZ(aweme))) {
                ISearchService.Companion.LIZ(companion).C();
            }
            C21629419e5 c21629419e5 = new C21629419e5(21, aweme);
            c21629419e5.LIZJ = str;
            c21629419e5.LJI = i;
            c21629419e5.LJIIJ = z3;
            c21629419e5.LJIILL = z4;
            c21629419e5.LJJIIZI = str3;
            c21629419e5.LJIILLIIL = z;
            c21629419e5.LJIIZILJ = z2;
            if (TextUtils.equals("from_playlet_video", str)) {
                c21629419e5.LJIL = z3;
            }
            if (C21629219e3.LIZLLL(str)) {
                c21629419e5.LJIIIIZZ = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
                c21629419e5.LJIIIZ = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying();
                c21629419e5.LIZLLL = str2;
            }
            c21629419e5.LJFF = j;
            if (num != null) {
                iIntValue = num.intValue();
            }
            c21629419e5.LJIJJ = iIntValue;
            EventBusWrapper.post(c21629419e5);
        }
    }
}
