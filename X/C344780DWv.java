package X;

import com.bytedance.android.ec.model.response.PromotionCommentActionDTO;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.shopping.anchorv3.comment.api.PromotionCommentApi;
import com.bytedance.android.shopping.commentfeed.model.CommentListResponse;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.bytedance.jedi.model.repository.Repository;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DWv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C344780DWv extends Repository {
    public static final C344780DWv a = new C344780DWv();
    public static final C0DX6 b = new AbstractFetcher<C0DX7, CommentListResponse, C0DX7, CommentListResponse>() { // from class: X.0DX6
        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
        public final Object convertKeyActual(Object req) {
            Intrinsics.checkNotNullParameter(req, "req");
            return req;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final io.reactivex.Observable<com.bytedance.android.shopping.commentfeed.model.CommentListResponse> requestActual(X.C0DX7 r10) {
            /*
                r9 = this;
                X.0DX7 r10 = (X.C0DX7) r10
                java.lang.String r0 = "req"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                X.0DX8 r0 = com.bytedance.android.shopping.commentfeed.api.CommentFeedListApi.LIZ
                r0.getClass()
                com.bytedance.android.shopping.commentfeed.api.CommentFeedListApi r1 = X.C0DX8.LIZIZ
                if (r1 == 0) goto L28
                java.lang.String r2 = r10.LIZ
                java.lang.String r0 = ""
                if (r2 != 0) goto L17
                r2 = r0
            L17:
                long r3 = r10.LIZJ
                long r5 = r10.LIZIZ
                java.lang.String r7 = r10.LIZLLL
                if (r7 != 0) goto L20
                r7 = r0
            L20:
                boolean r8 = r10.LJ
                io.reactivex.Observable r1 = r1.getCommentList(r2, r3, r5, r7, r8)
                if (r1 != 0) goto L38
            L28:
                java.lang.Exception r1 = new java.lang.Exception
                java.lang.String r0 = "CommentFeedListApi.INSTANCE is null"
                r1.<init>(r0)
                io.reactivex.Observable r1 = io.reactivex.Observable.error(r1)
                java.lang.String r0 = "error(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            L38:
                io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
                io.reactivex.Observable r1 = r1.subscribeOn(r0)
                java.lang.String r0 = "subscribeOn(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C0DX6.requestActual(java.lang.Object):io.reactivex.Observable");
        }

        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
        public final Object convertValActual(Object req, Object resp) {
            Intrinsics.checkNotNullParameter(req, "req");
            Intrinsics.checkNotNullParameter(resp, "resp");
            return resp;
        }
    };
    public static final C0DXO c = new AbstractFetcher<C0DXP, PromotionCommentActionDTO, C0DXP, PromotionCommentActionDTO>() { // from class: X.0DXO
        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
        public final Object convertKeyActual(Object req) {
            Intrinsics.checkNotNullParameter(req, "req");
            return req;
        }

        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
        public final Observable<PromotionCommentActionDTO> requestActual(C0DXP c0dxp) {
            Observable<PromotionCommentActionDTO> observableSyncCommentAction;
            Observable<PromotionCommentActionDTO> observableSubscribeOn;
            C0DXP req = c0dxp;
            Intrinsics.checkNotNullParameter(req, "req");
            PromotionCommentApi promotionCommentApi = (PromotionCommentApi) ECNetworkService.INSTANCE.create("https://aweme.snssdk.com", PromotionCommentApi.class);
            if (promotionCommentApi != null && (observableSyncCommentAction = promotionCommentApi.syncCommentAction(req.LIZ, req.LIZIZ)) != null && (observableSubscribeOn = observableSyncCommentAction.subscribeOn(Schedulers.io())) != null) {
                return observableSubscribeOn;
            }
            Observable<PromotionCommentActionDTO> observableError = Observable.error(new Exception("PromotionCommentApi.INSTANCE is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }

        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
        public final Object convertValActual(Object req, Object resp) {
            Intrinsics.checkNotNullParameter(req, "req");
            Intrinsics.checkNotNullParameter(resp, "resp");
            return resp;
        }
    };
    public static int d;

    public static Observable LJJ(C0DXP requestParam) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        Observable<PromotionCommentActionDTO> observableSubscribeOn = c.request(requestParam).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }
}
