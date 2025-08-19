package X;

import com.bytedance.android.shopping.anchorv3.repository.api.AnchorV3Api;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionAutoApplyCouponRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionAutoApplyCouponResponse;
import com.bytedance.jedi.model.fetcher.SimpleFetcher;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CoY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329150CoY extends SimpleFetcher<PromotionAutoApplyCouponRequestParam, PromotionAutoApplyCouponResponse> {
    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
    public final Observable requestActual(Object obj) {
        Observable<PromotionAutoApplyCouponResponse> observableError;
        PromotionAutoApplyCouponRequestParam req = (PromotionAutoApplyCouponRequestParam) obj;
        Intrinsics.checkNotNullParameter(req, "req");
        AnchorV3Api.LIZ.getClass();
        AnchorV3Api anchorV3Api = C335100Cy9.LIZIZ;
        if (anchorV3Api == null || (observableError = anchorV3Api.applyCouponAuto(req.getProductId(), req.getShopId(), req.getPrice(), req.getMarketChannel(), req.getAuthorId(), req.getSecAuthorId(), req.getChannelId(), req.getChannelType())) == null) {
            observableError = Observable.error(new Throwable());
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        }
        Observable<PromotionAutoApplyCouponResponse> observableSubscribeOn = observableError.subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }
}
