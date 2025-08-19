package X;

import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumStyleAB;
import com.ss.android.ugc.aweme.discover.absettings.SearchParamExtraFixExperiment;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeedRequest;
import com.ss.android.ugc.aweme.helper.imagex.experiment.SearchImageShrinkExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.AlignMultiColumnSubTypeExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;

/* renamed from: X.0gng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1183730gng {
    public final SearchMixFeedRequest LIZ;

    public C1183730gng() {
        SearchMixFeedRequest searchMixFeedRequest = new SearchMixFeedRequest();
        this.LIZ = searchMixFeedRequest;
        searchMixFeedRequest.i = C1183800gnn.LIZ;
        searchMixFeedRequest.n = C1183800gnn.LIZIZ;
        searchMixFeedRequest.o = C1183800gnn.LIZJ;
    }

    public final SearchMixFeedRequest LIZ() {
        SearchResultParam searchResultParam;
        String extra;
        if (this.LIZ.g == null) {
            LIZIZ(null);
        }
        if (AlignMultiColumnSubTypeExperiment.LIZ()) {
            SearchMixFeedRequest searchMixFeedRequest = this.LIZ;
            searchMixFeedRequest.T = SearchImageShrinkExperiment.LIZJ;
            searchMixFeedRequest.U = SearchImageShrinkExperiment.LIZLLL;
            searchMixFeedRequest.V = SearchImageShrinkExperiment.LJ;
            searchMixFeedRequest.W = SearchImageShrinkExperiment.LJFF;
        } else if (MixMultiColumnExperiment.LIZ() != 0 && MixMultiColumnExperiment.LIZ() != 1) {
            SearchMixFeedRequest searchMixFeedRequest2 = this.LIZ;
            searchMixFeedRequest2.T = SearchImageShrinkExperiment.LJ;
            searchMixFeedRequest2.U = SearchImageShrinkExperiment.LJFF;
        } else {
            SearchMixFeedRequest searchMixFeedRequest3 = this.LIZ;
            searchMixFeedRequest3.T = SearchImageShrinkExperiment.LIZJ;
            searchMixFeedRequest3.U = SearchImageShrinkExperiment.LIZLLL;
        }
        if (SearchParamExtraFixExperiment.LIZIZ && (searchResultParam = this.LIZ.a) != null && (extra = searchResultParam.getExtra()) != null) {
            this.LIZ.G = extra;
        }
        this.LIZ.E = C2401111IsM.LIZIZ.LJIJJLI().injectLifeExtraInfo();
        this.LIZ.L0 = SearchAlbumStyleAB.LIZIZ();
        return this.LIZ;
    }

    public final void LIZIZ(FilterOption filterOption) {
        FilterOption filterOptionLIZ = C1179720ghD.LIZ(filterOption);
        SearchMixFeedRequest searchMixFeedRequest = this.LIZ;
        searchMixFeedRequest.g = filterOptionLIZ;
        searchMixFeedRequest.j = filterOptionLIZ.isFilterSearch() ? 1 : 0;
        this.LIZ.k = filterOptionLIZ.getOption("sort_type");
        this.LIZ.l = filterOptionLIZ.getOption("publish_time");
        SearchMixFeedRequest searchMixFeedRequest2 = this.LIZ;
        filterOptionLIZ.getOption("search_range");
        searchMixFeedRequest2.getClass();
        SearchMixFeedRequest searchMixFeedRequest3 = this.LIZ;
        filterOptionLIZ.getOption("filter_duration", "");
        searchMixFeedRequest3.getClass();
        this.LIZ.f9422m = filterOptionLIZ.getFilterSelected();
    }
}
