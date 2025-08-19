package X;

import com.bytedance.android.ec.model.response.PromotionCommentsDTO;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dKv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1050580dKv extends AbstractFetcher<C1050590dKw, PromotionCommentsDTO, C1050590dKw, PromotionCommentsDTO> {
    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
    public final Object convertKeyActual(Object req) {
        Intrinsics.checkNotNullParameter(req, "req");
        return req;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Observable<com.bytedance.android.ec.model.response.PromotionCommentsDTO> requestActual(X.C1050590dKw r21) {
        /*
            r20 = this;
            r0 = r21
            X.0dKw r0 = (X.C1050590dKw) r0
            java.lang.String r1 = "req"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            X.0dFD r1 = com.ss.android.ugc.aweme.commerce.sdk.commentlist.api.CommentListApi.LIZ
            r1.getClass()
            com.ss.android.ugc.aweme.commerce.sdk.commentlist.api.CommentListApi r3 = X.C1047040dFD.LIZIZ
            if (r3 == 0) goto L42
            long r4 = r0.LIZ
            long r6 = r0.LIZIZ
            long r8 = r0.LIZJ
            long r10 = r0.LIZLLL
            long r12 = r0.LJ
            java.lang.String r14 = r0.LJFF
            java.lang.String r16 = ""
            if (r14 != 0) goto L24
            r14 = r16
        L24:
            java.lang.String r15 = r0.LJI
            if (r15 != 0) goto L2a
            r15 = r16
        L2a:
            java.lang.String r1 = r0.LJII
            if (r1 == 0) goto L30
            r16 = r1
        L30:
            java.lang.String r2 = r0.LJIIIIZZ
            java.lang.Integer r1 = r0.LJIIIZ
            java.lang.String r0 = r0.LJIIJ
            r18 = r1
            r19 = r0
            r17 = r2
            io.reactivex.Observable r1 = r3.getCommentList(r4, r6, r8, r10, r12, r14, r15, r16, r17, r18, r19)
            if (r1 != 0) goto L52
        L42:
            java.lang.Exception r1 = new java.lang.Exception
            java.lang.String r0 = "CommentListApi.INSTANCE is null"
            r1.<init>(r0)
            io.reactivex.Observable r1 = io.reactivex.Observable.error(r1)
            java.lang.String r0 = "error(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
        L52:
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            java.lang.String r0 = "subscribeOn(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1050580dKv.requestActual(java.lang.Object):io.reactivex.Observable");
    }

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
    public final Object convertValActual(Object req, Object resp) {
        Intrinsics.checkNotNullParameter(req, "req");
        Intrinsics.checkNotNullParameter(resp, "resp");
        return resp;
    }
}
