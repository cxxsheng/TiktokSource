package X;

import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.ss.android.ugc.aweme.ad.comment.fragment.api.AdCommentApi;
import com.ss.android.ugc.aweme.ad.comment.fragment.model.AppAdCommentModel;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0djx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1066100djx {
    public static final C1066110djy LIZ = new AbstractFetcher<C1066120djz, AppAdCommentModel, C1066120djz, AppAdCommentModel>() { // from class: X.0djy
        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
        public final Object convertKeyActual(Object req) {
            Intrinsics.checkNotNullParameter(req, "req");
            return req;
        }

        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
        public final Observable<AppAdCommentModel> requestActual(C1066120djz c1066120djz) {
            C1066120djz req = c1066120djz;
            Intrinsics.checkNotNullParameter(req, "req");
            AdCommentApi.LIZ.getClass();
            Observable<AppAdCommentModel> observableSubscribeOn = C1066130dk0.LIZIZ.getCommentList(req.LIZ, req.LIZIZ, req.LIZJ, req.LIZLLL, req.LJ, req.LJFF, Boolean.valueOf(req.LJI), req.LJII).subscribeOn(Schedulers.io());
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
