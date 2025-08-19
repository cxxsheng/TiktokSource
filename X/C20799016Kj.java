package X;

import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.bytedance.jedi.model.repository.Repository;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.favorites.bean.PoiCollectionList;
import com.ss.android.ugc.aweme.favorites.repository.PoiCollectionJediApi;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Kj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20799016Kj extends Repository {
    public final C20531915Fq a = new AbstractFetcher<Integer, List<? extends C207527162o>, C959990ayo, PoiCollectionList>() { // from class: X.15Fq
        public final PoiCollectionJediApi LIZ;

        {
            PoiCollectionJediApi.LIZ.getClass();
            Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(PoiCollectionJediApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            this.LIZ = (PoiCollectionJediApi) objCreate;
        }

        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
        public final Object convertKeyActual(Object obj) {
            C959990ayo req = (C959990ayo) obj;
            Intrinsics.checkNotNullParameter(req, "req");
            return Integer.valueOf(req.LIZ);
        }

        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
        public final Observable<PoiCollectionList> requestActual(C959990ayo c959990ayo) {
            C959990ayo req = c959990ayo;
            Intrinsics.checkNotNullParameter(req, "req");
            Observable<PoiCollectionList> observableSubscribeOn = this.LIZ.getPoiCollection(req.LIZ, req.LIZIZ, SimpleLocationHelper.Companion.isLocationEnabled() ? 1 : 0).subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
            return observableSubscribeOn;
        }

        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
        public final Object convertValActual(Object req, Object obj) {
            PoiCollectionList resp = (PoiCollectionList) obj;
            Intrinsics.checkNotNullParameter(req, "req");
            Intrinsics.checkNotNullParameter(resp, "resp");
            if (resp.status_code == 0) {
                return resp.getItems();
            }
            return null;
        }
    };
    public final List<C207527162o> b = new ArrayList();
    public int c;

    public final List<C05PK> LJJ(int i) {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < i && this.c + i2 < ((ArrayList) this.b).size()) {
            arrayList.add(new C05PK(0, ((ArrayList) this.b).get(this.c + i2)));
            i2++;
        }
        this.c += i2;
        return arrayList;
    }
}
