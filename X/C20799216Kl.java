package X;

import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.bytedance.jedi.model.repository.Repository;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.poi.rate.api.PoiRateApi;
import com.ss.android.ugc.aweme.poi.rate.api.PoiRateAwemeResponse;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Kl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20799216Kl extends Repository {
    public final C20799316Km a = new AbstractFetcher<C20799416Kn, PoiRateAwemeResponse, C20799416Kn, PoiRateAwemeResponse>() { // from class: X.16Km
        public final PoiRateApi LIZ;

        {
            PoiRateApi.LIZ.getClass();
            this.LIZ = C1071820dtB.LIZ();
        }

        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
        public final Object convertKeyActual(Object req) {
            Intrinsics.checkNotNullParameter(req, "req");
            return req;
        }

        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
        public final Observable<PoiRateAwemeResponse> requestActual(C20799416Kn c20799416Kn) {
            C20799416Kn req = c20799416Kn;
            Intrinsics.checkNotNullParameter(req, "req");
            return this.LIZ.requestPoiSpuRateList(req.LIZ, req.LIZIZ, req.LIZJ, req.LIZLLL, req.LJ, req.LJFF);
        }

        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
        public final Object convertValActual(Object req, Object obj) {
            BaseResponse resp = (BaseResponse) obj;
            Intrinsics.checkNotNullParameter(req, "req");
            Intrinsics.checkNotNullParameter(resp, "resp");
            if (resp.status_code != 0) {
                return null;
            }
            return resp;
        }
    };

    public final Observable LJJ(int i, int i2, String poiId, long j, String spuId) {
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Intrinsics.checkNotNullParameter(spuId, "spuId");
        Observable<PoiRateAwemeResponse> observableObserveOn = request(new C20799416Kn(i, i2, poiId, j, spuId)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}
