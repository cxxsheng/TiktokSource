package X;

import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.bytedance.jedi.model.repository.Repository;
import com.ss.android.ugc.aweme.comment.model.BaseCommentResponse;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.commerce.sdk.commentlist.api.CommentListApi;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dKq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1050530dKq extends Repository {
    public static final C1050530dKq a = new C1050530dKq();
    public static final C1046520dEN b = new AbstractFetcher<C1046540dEP, CommentItemList, C1046540dEP, CommentItemList>() { // from class: X.0dEN
        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
        public final Object convertKeyActual(Object req) {
            Intrinsics.checkNotNullParameter(req, "req");
            return req;
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x00c5  */
        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final io.reactivex.Observable<com.ss.android.ugc.aweme.comment.model.CommentItemList> requestActual(X.C1046540dEP r47) {
            /*
                Method dump skipped, instructions count: 269
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1046520dEN.requestActual(java.lang.Object):io.reactivex.Observable");
        }

        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
        public final Object convertValActual(Object req, Object resp) {
            Intrinsics.checkNotNullParameter(req, "req");
            Intrinsics.checkNotNullParameter(resp, "resp");
            return resp;
        }
    };
    public static final C1050310dKU c = new AbstractFetcher<C1050320dKV, BaseCommentResponse, C1050320dKV, BaseCommentResponse>() { // from class: X.0dKU
        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
        public final Object convertKeyActual(Object req) {
            Intrinsics.checkNotNullParameter(req, "req");
            return req;
        }

        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
        public final Observable<BaseCommentResponse> requestActual(C1050320dKV c1050320dKV) {
            Observable<BaseCommentResponse> observableError;
            C1050320dKV req = c1050320dKV;
            Intrinsics.checkNotNullParameter(req, "req");
            CommentListApi.LIZ.getClass();
            CommentListApi commentListApi = C1047040dFD.LIZIZ;
            if (commentListApi == null || (observableError = commentListApi.deleteComment(req.LIZ, C16EP.LIZ(req.LIZIZ))) == null) {
                observableError = Observable.error(new Exception("CommentListApi.INSTANCE is null"));
                Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            }
            Observable<BaseCommentResponse> observableSubscribeOn = observableError.subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
            return observableSubscribeOn;
        }

        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
        public final Object convertValActual(Object req, Object obj) {
            Intrinsics.checkNotNullParameter(req, "req");
            return obj;
        }
    };

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0dEN] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0dKU] */
    static {
        new C1050580dKv();
    }
}
