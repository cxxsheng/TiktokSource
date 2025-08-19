package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.quick.presenter.SearchBarModel;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchMaskMobConfig;
import com.ss.android.ugc.aweme.search.api.mob.TrendingWordsShowFailureEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Qk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21579119Qk {
    public static String LIZIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getSearchWordType() == 1) {
            return "ad_related_search_anchor_zhongcao";
        }
        return "related_search_anchor_v2";
    }

    public static void LIZ(SearchBarModel searchBarModel, InterfaceC21579719Qq interfaceC21579719Qq, boolean z, Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (searchBarModel == null || interfaceC21579719Qq == null) {
            return;
        }
        if (SearchMaskMobConfig.LIZIZ()) {
            if (z) {
                return;
            }
        } else if (Intrinsics.areEqual(C21578319Qc.LIZ, ProfileManager.VERSION)) {
            return;
        }
        TrendingWordsShowFailureEvent trendingWordsShowFailureEvent = new TrendingWordsShowFailureEvent();
        String aid = aweme.getAid();
        String str = "";
        if (aid == null) {
            aid = "";
        }
        trendingWordsShowFailureEvent.appendCustomParams("enter_group_id", aid);
        String wordIdOfOneWord = interfaceC21579719Qq.getWordIdOfOneWord();
        if (wordIdOfOneWord == null) {
            wordIdOfOneWord = "";
        }
        trendingWordsShowFailureEvent.groupId(wordIdOfOneWord);
        TrendingWordsShowFailureEvent trendingWordsShowFailureEvent2 = trendingWordsShowFailureEvent;
        trendingWordsShowFailureEvent2.getClass();
        trendingWordsShowFailureEvent2.appendCustomParams("search_position", eventType);
        String wordOfOneWord = interfaceC21579719Qq.getWordOfOneWord();
        if (wordOfOneWord != null) {
            str = wordOfOneWord;
        }
        trendingWordsShowFailureEvent2.appendCustomParams("words_content", str);
        String wordsSource = LIZIZ(aweme);
        Intrinsics.checkNotNullParameter(wordsSource, "wordsSource");
        trendingWordsShowFailureEvent2.appendCustomParams("words_source", wordsSource);
        trendingWordsShowFailureEvent2.imprId(aweme.getRequestId());
        trendingWordsShowFailureEvent2.post();
    }
}
