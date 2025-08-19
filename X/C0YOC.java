package X;

import com.ss.android.ugc.aweme.discover.alading.SearchSpot;
import com.ss.android.ugc.aweme.discover.alading.SearchSpotInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchAwemeMixStruct;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.SearchChallenge;
import com.ss.android.ugc.aweme.discover.model.SearchMixCommodityData;
import com.ss.android.ugc.aweme.discover.model.SearchMusicAladdin;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.search.model.SearchWeakLiveAladdin;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0YOC, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YOC {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(SearchMixFeed searchMixFeed) {
        SearchAwemeMixStruct searchAwemeMix;
        SearchSpot hotSpot;
        List<SearchChallenge> challengeList;
        List<Music> musicLists;
        SearchMusicAladdin searchMusicAladdin;
        SearchWeakLiveAladdin searchWeakLiveAladdin;
        SearchMixCommodityData searchMixCommodityData;
        String docId;
        Music music;
        SearchChallenge searchChallenge;
        Challenge challenge;
        SearchSpotInfo searchSpotInfo;
        MixStruct mixStruct;
        if (searchMixFeed == null) {
            return null;
        }
        Aweme aweme = searchMixFeed.getAweme();
        if ((aweme == null || (docId = aweme.getAid()) == null) && (((searchAwemeMix = searchMixFeed.getSearchAwemeMix()) == null || (mixStruct = searchAwemeMix.mixInfo) == null || (docId = mixStruct.mixId) == null) && (((hotSpot = searchMixFeed.getHotSpot()) == null || (searchSpotInfo = hotSpot.getSearchSpotInfo()) == null || (docId = searchSpotInfo.getDocId()) == null) && (((challengeList = searchMixFeed.getChallengeList()) == null || (searchChallenge = (SearchChallenge) CollectionsKt___CollectionsKt.firstOrNull((List) challengeList)) == null || (challenge = searchChallenge.getChallenge()) == null || (docId = challenge.getCid()) == null) && (((musicLists = searchMixFeed.getMusicLists()) == null || (music = (Music) CollectionsKt___CollectionsKt.lastOrNull((List) musicLists)) == null || (docId = music.getMid()) == null) && (((searchMusicAladdin = searchMixFeed.getSearchMusicAladdin()) == null || (docId = searchMusicAladdin.getDocId()) == null) && (((searchWeakLiveAladdin = searchMixFeed.weakLiveAladdin) == null || (docId = searchWeakLiveAladdin.docId) == null) && ((searchMixCommodityData = searchMixFeed.getSearchMixCommodityData()) == null || (docId = searchMixCommodityData.docId) == null)))))))) {
            C887790YlS searchCardInfo = searchMixFeed.getSearchCardInfo();
            if (searchCardInfo == null) {
                return null;
            }
            return searchCardInfo.LJFF();
        }
        return docId;
    }
}
