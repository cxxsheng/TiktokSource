package X;

import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3Api;
import com.bytedance.android.shopping.anchorv3.repository.dto.SearchSuggestRequestParams;
import com.bytedance.android.shopping.anchorv3.repository.dto.SearchSuggestWordResponse;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Chy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C325070Chy extends AbstractFetcher<SearchSuggestRequestParams, SearchSuggestWordResponse, SearchSuggestRequestParams, SearchSuggestWordResponse> {
    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
    public final Object convertKeyActual(Object req) {
        Intrinsics.checkNotNullParameter(req, "req");
        return req;
    }

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
    public final Observable<SearchSuggestWordResponse> requestActual(SearchSuggestRequestParams searchSuggestRequestParams) {
        Observable<SearchSuggestWordResponse> observableError;
        SearchSuggestRequestParams req = searchSuggestRequestParams;
        Intrinsics.checkNotNullParameter(req, "req");
        AnchorV3Api.LIZ.getClass();
        AnchorV3Api anchorV3Api = C335100Cy9.LIZIZ;
        if (anchorV3Api == null || (observableError = anchorV3Api.getSearchSuggestWords(req.getBusinessId(), req.getPd(), req.getCategoryName(), req.getWordSource(), req.getPromotionId(), req.getPenetrateParams())) == null) {
            observableError = Observable.error(new Throwable());
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        }
        Observable<SearchSuggestWordResponse> observableSubscribeOn = observableError.subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
    public final Object convertValActual(Object req, Object resp) {
        Intrinsics.checkNotNullParameter(req, "req");
        Intrinsics.checkNotNullParameter(resp, "resp");
        return resp;
    }
}
