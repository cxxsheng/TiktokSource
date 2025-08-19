package X;

import com.bytedance.android.ec.model.response.PromotionCommentActionDTO;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.bytedance.jedi.model.repository.Repository;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.api.CommentListApi;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dKs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1050550dKs extends Repository {
    public static final C1050550dKs a = new C1050550dKs();
    public static final C1050580dKv b = new C1050580dKv();
    public static final C1046530dEO c = new AbstractFetcher<C1030310coE, PromotionCommentActionDTO, C1030310coE, PromotionCommentActionDTO>() { // from class: X.0dEO
        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
        public final Object convertKeyActual(Object req) {
            Intrinsics.checkNotNullParameter(req, "req");
            return req;
        }

        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
        public final Observable<PromotionCommentActionDTO> requestActual(C1030310coE c1030310coE) {
            Observable<PromotionCommentActionDTO> observableError;
            C1030310coE req = c1030310coE;
            Intrinsics.checkNotNullParameter(req, "req");
            CommentListApi.LIZ.getClass();
            CommentListApi commentListApi = C1047040dFD.LIZIZ;
            if (commentListApi == null || (observableError = commentListApi.syncCommentAction(req.LIZ, req.LIZIZ)) == null) {
                observableError = Observable.error(new Exception("CommentListApi.INSTANCE is null"));
                Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            }
            Observable<PromotionCommentActionDTO> observableSubscribeOn = observableError.subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
            return observableSubscribeOn;
        }

        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
        public final Object convertValActual(Object req, Object resp) {
            Intrinsics.checkNotNullParameter(req, "req");
            Intrinsics.checkNotNullParameter(resp, "resp");
            return resp;
        }
    };
}
