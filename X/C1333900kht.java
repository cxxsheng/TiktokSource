package X;

import com.google.common.base.Function;
import com.google.common.collect.Lists;
import com.ss.android.ugc.aweme.common.LogPbBean;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.model.AVSearchChallengeList;
import com.ss.android.ugc.aweme.shortvideo.model.RecommendWordMob;
import com.ss.android.ugc.aweme.video.hashtag.SearchSugChallenge;
import com.ss.android.ugc.aweme.video.hashtag.SearchSugChallengeList;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0kht, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1333900kht implements Function<SearchSugChallengeList, AVSearchChallengeList> {
    @Override // com.google.common.base.Function
    public final /* bridge */ /* synthetic */ AVSearchChallengeList apply(SearchSugChallengeList searchSugChallengeList) {
        return LIZ(searchSugChallengeList);
    }

    public static AVSearchChallengeList LIZ(SearchSugChallengeList searchSugChallengeList) {
        ArrayList arrayListNewArrayList;
        String imprId;
        String info;
        String wordsSource;
        String queryId = null;
        if (searchSugChallengeList == null) {
            return null;
        }
        AVSearchChallengeList aVSearchChallengeList = new AVSearchChallengeList();
        List<SearchSugChallenge> items = searchSugChallengeList.getItems();
        if (items == null) {
            arrayListNewArrayList = new ArrayList();
        } else {
            arrayListNewArrayList = Lists.newArrayList(Lists.LIZIZ(items, new Function<SearchSugChallenge, C0U4G>() { // from class: X.0kgM
                public static final /* synthetic */ int a = 0;

                @Override // com.google.common.base.Function
                public final C0U4G apply(SearchSugChallenge searchSugChallenge) {
                    SearchSugChallenge searchSugChallenge2 = searchSugChallenge;
                    if (searchSugChallenge2 == null) {
                        return null;
                    }
                    C0U4G c0u4g = new C0U4G();
                    AVChallenge aVChallenge = new AVChallenge();
                    aVChallenge.cid = searchSugChallenge2.getCid();
                    aVChallenge.challengeName = searchSugChallenge2.getChallengeName();
                    aVChallenge.viewCount = searchSugChallenge2.getViewCount();
                    aVChallenge.groupId = searchSugChallenge2.getGroupId();
                    C702220RZp.LIZJ(aVChallenge).setTag(searchSugChallenge2.getTag());
                    c0u4g.LIZIZ(aVChallenge);
                    c0u4g.LIZJ = searchSugChallenge2.getHotSpotInfo();
                    return c0u4g;
                }
            }));
        }
        aVSearchChallengeList.setItems(arrayListNewArrayList);
        aVSearchChallengeList.setKeyword(searchSugChallengeList.b);
        LogPbBean logPbBean = new LogPbBean();
        LogPbBean logPbBeanLJJLIIIJLJLI = searchSugChallengeList.LJJLIIIJLJLI();
        if (logPbBeanLJJLIIIJLJLI != null) {
            imprId = logPbBeanLJJLIIIJLJLI.getImprId();
        } else {
            imprId = null;
        }
        logPbBean.setImprId(imprId);
        aVSearchChallengeList.logPb = logPbBean;
        aVSearchChallengeList.setMatch(searchSugChallengeList.LJJLIIIJLLLLLLLZ());
        RecommendWordMob recommendWordMob = new RecommendWordMob();
        com.ss.android.ugc.aweme.discover.model.suggest.RecommendWordMob recommendWordMob2 = searchSugChallengeList.getRecommendWordMob();
        if (recommendWordMob2 != null) {
            info = recommendWordMob2.getInfo();
        } else {
            info = null;
        }
        recommendWordMob.setInfo(info);
        com.ss.android.ugc.aweme.discover.model.suggest.RecommendWordMob recommendWordMob3 = searchSugChallengeList.getRecommendWordMob();
        if (recommendWordMob3 != null) {
            wordsSource = recommendWordMob3.getWordsSource();
        } else {
            wordsSource = null;
        }
        recommendWordMob.setWordsSource(wordsSource);
        com.ss.android.ugc.aweme.discover.model.suggest.RecommendWordMob recommendWordMob4 = searchSugChallengeList.getRecommendWordMob();
        if (recommendWordMob4 != null) {
            queryId = recommendWordMob4.getQueryId();
        }
        recommendWordMob.setQueryId(queryId);
        aVSearchChallengeList.recommendWordMob = recommendWordMob;
        return aVSearchChallengeList;
    }
}
