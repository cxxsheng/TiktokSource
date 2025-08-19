package X;

import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.poi.api.PoiSearchApiManager;
import com.ss.android.ugc.aweme.poi.model.SearchPOI;
import com.ss.android.ugc.aweme.poi.search.model.SearchPoiRequest;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* renamed from: X.16Jo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class CallableC20796916Jo implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b = 20;
    public final /* synthetic */ int c;
    public final /* synthetic */ SearchPoiRequest d;
    public final /* synthetic */ C20796616Jl e;

    @Override // java.util.concurrent.Callable
    public final Object call() throws ExecutionException, InterruptedException {
        boolean z;
        if (this.e.getData() != null && this.e.getData().LJJZZI()) {
            z = true;
        } else {
            z = false;
        }
        C20796616Jl c20796616Jl = this.e;
        int i = this.a;
        int i2 = this.b;
        int i3 = this.c;
        SearchPoiRequest searchPoiRequest = this.d;
        c20796616Jl.g = PoiSearchApiManager.LIZ.searchPoi(searchPoiRequest.getKeyword(), C1504080p8N.LIZIZ(searchPoiRequest.getLongitude()), C1504080p8N.LIZIZ(searchPoiRequest.getLatitude()), searchPoiRequest.getSearchType(), i, i2, i3, C1504080p8N.LIZIZ(searchPoiRequest.getCandidateLoc()), searchPoiRequest.getAwemeId(), searchPoiRequest.getAutoRecommendation(), searchPoiRequest.getTopIdsByVideo(), searchPoiRequest.getHashtags(), searchPoiRequest.getCreationId(), z, searchPoiRequest.getShootWay(), searchPoiRequest.getPoiAnchorTab(), searchPoiRequest.isTagSearchMode(), searchPoiRequest.getLastSelectPoiId());
        ListenableFuture<SearchPOI> listenableFuture = this.e.g;
        if (listenableFuture != null) {
            SearchPOI searchPOI = listenableFuture.get();
            searchPOI.n = this.d.getKeyword();
            return searchPOI;
        }
        return null;
    }

    public CallableC20796916Jo(C20796616Jl c20796616Jl, int i, int i2, SearchPoiRequest searchPoiRequest) {
        this.e = c20796616Jl;
        this.a = i;
        this.c = i2;
        this.d = searchPoiRequest;
    }
}
