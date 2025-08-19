package X;

import com.bytedance.android.ec.model.response.PostSurveyDTO;
import com.bytedance.android.ec.model.response.PromotionCommentActionDTO;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.shopping.anchorv3.comment.api.PromotionCommentApi;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DXT, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DXT {
    public static final C0DXT LIZ = new C0DXT();

    public static Observable LIZJ(long j, long j2) {
        Observable<PromotionCommentActionDTO> observableSyncCommentAction;
        Observable<PromotionCommentActionDTO> observableSubscribeOn;
        Observable<PromotionCommentActionDTO> observableObserveOn;
        PromotionCommentApi promotionCommentApi = (PromotionCommentApi) ECNetworkService.INSTANCE.create("https://aweme.snssdk.com", PromotionCommentApi.class);
        if (promotionCommentApi != null && (observableSyncCommentAction = promotionCommentApi.syncCommentAction(j, j2)) != null && (observableSubscribeOn = observableSyncCommentAction.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            return observableObserveOn;
        }
        Observable observableError = Observable.error(new Exception("PromotionCommentApi.INSTANCE is null"));
        Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        return observableError;
    }

    public static Observable LIZ(String userId, String productId, int i, String content, int i2) {
        Observable<PostSurveyDTO> observablePostSurvey;
        Observable<PostSurveyDTO> observableSubscribeOn;
        Observable<PostSurveyDTO> observableObserveOn;
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(content, "content");
        PromotionCommentApi promotionCommentApi = (PromotionCommentApi) ECNetworkService.INSTANCE.create("https://aweme.snssdk.com", PromotionCommentApi.class);
        if (promotionCommentApi != null && (observablePostSurvey = promotionCommentApi.postSurvey("2", userId, productId, i, content, i2)) != null && (observableSubscribeOn = observablePostSurvey.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            return observableObserveOn;
        }
        Observable observableError = Observable.error(new Exception("PromotionCommentApi.INSTANCE is null"));
        Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        return observableError;
    }

    public static Observable LIZIZ(String surveyId, int i, int i2, String subOptionCodeList, String content, String ecomGroupType, String sourceMethod, String carrierSource, String storeType) {
        Observable<PostSurveyDTO> observablePostSurveyV2;
        Observable<PostSurveyDTO> observableSubscribeOn;
        Observable<PostSurveyDTO> observableObserveOn;
        Intrinsics.checkNotNullParameter(surveyId, "surveyId");
        Intrinsics.checkNotNullParameter(subOptionCodeList, "subOptionCodeList");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(ecomGroupType, "ecomGroupType");
        Intrinsics.checkNotNullParameter(sourceMethod, "sourceMethod");
        Intrinsics.checkNotNullParameter(carrierSource, "carrierSource");
        Intrinsics.checkNotNullParameter(storeType, "storeType");
        PromotionCommentApi promotionCommentApi = (PromotionCommentApi) ECNetworkService.INSTANCE.create("https://aweme.snssdk.com", PromotionCommentApi.class);
        if (promotionCommentApi != null && (observablePostSurveyV2 = promotionCommentApi.postSurveyV2(surveyId, i, i2, subOptionCodeList, content, ecomGroupType, sourceMethod, carrierSource, storeType)) != null && (observableSubscribeOn = observablePostSurveyV2.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            return observableObserveOn;
        }
        Observable observableError = Observable.error(new Exception("PromotionCommentApi.INSTANCE is null"));
        Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        return observableError;
    }
}
