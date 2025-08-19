package X;

import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3Api;
import com.bytedance.android.shopping.anchorv3.repository.dto.ProductDetailRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionProductDetailResponse;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CoX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329140CoX extends AbstractFetcher<ProductDetailRequestParam, PromotionProductDetailResponse, ProductDetailRequestParam, PromotionProductDetailResponse> {
    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
    public final Object convertKeyActual(Object req) {
        Intrinsics.checkNotNullParameter(req, "req");
        return req;
    }

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
    public final Observable<PromotionProductDetailResponse> requestActual(ProductDetailRequestParam productDetailRequestParam) {
        Observable<PromotionProductDetailResponse> observableError;
        ProductDetailRequestParam req = productDetailRequestParam;
        Intrinsics.checkNotNullParameter(req, "req");
        AnchorV3Api.LIZ.getClass();
        AnchorV3Api anchorV3Api = C335100Cy9.LIZIZ;
        if (anchorV3Api == null || (observableError = anchorV3Api.getPromotionDetail(req.getPromotionId(), req.getEnterFrom(), req.getMetaParam(), req.getImageConstraintsMap(), req.getTagGuaranteeHeader(), Integer.valueOf(req.getPdpNewEdition()), req.isShortScreen(), req.getChannelId(), req.getChannelType())) == null) {
            observableError = Observable.error(new Throwable());
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        }
        Observable<PromotionProductDetailResponse> observableSubscribeOn = observableError.subscribeOn(Schedulers.io());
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
