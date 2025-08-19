package X;

import com.ss.android.ugc.aweme.commercialize.search.preload.SearchAdPreloadService;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdPreloadService;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YOF, reason: invalid class name */
/* loaded from: classes15.dex */
public abstract class C0YOF {
    public AwemeRawAd LIZ(SearchMixFeed searchMixFeed) {
        Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
        return null;
    }

    public abstract boolean LIZJ(SearchMixFeed searchMixFeed);

    public abstract void LIZLLL(SearchMixFeed searchMixFeed);

    public void LIZIZ(SearchMixFeed searchMixFeed, SearchResultParam searchResultParam) {
        ISearchAdPreloadService iSearchAdPreloadServiceLIZIZ;
        Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
        if (LIZJ(searchMixFeed)) {
            LIZLLL(searchMixFeed);
            AwemeRawAd awemeRawAdLIZ = LIZ(searchMixFeed);
            if (awemeRawAdLIZ != null && (iSearchAdPreloadServiceLIZIZ = SearchAdPreloadService.LIZIZ()) != null) {
                iSearchAdPreloadServiceLIZIZ.fetchWebViewRes(awemeRawAdLIZ);
            }
        }
    }
}
