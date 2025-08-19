package X;

import com.bytedance.jedi.model.fetcher.SimpleFetcher;
import com.bytedance.jedi.model.repository.Repository;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.setting.api.AuthDeleteApi;
import com.ss.android.ugc.aweme.setting.api.AuthListApi;
import com.ss.android.ugc.aweme.setting.model.AuthAppListResponse;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DZA, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DZA extends Repository {
    public final C413410G2u a = new SimpleFetcher<Unit, AuthAppListResponse>() { // from class: X.0G2u
        public final AuthListApi LIZ;

        {
            AuthListApi.LIZ.getClass();
            Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(AuthListApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            this.LIZ = (AuthListApi) objCreate;
        }

        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
        public final Observable requestActual(Object req) {
            Intrinsics.checkNotNullParameter(req, "req");
            Observable<AuthAppListResponse> observableSubscribeOn = this.LIZ.getAuthInfoList().subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
            return observableSubscribeOn;
        }
    };
    public final C413340G2n b = new SimpleFetcher<String, BaseResponse>() { // from class: X.0G2n
        public final AuthDeleteApi LIZ;

        {
            AuthDeleteApi.LIZ.getClass();
            Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(AuthDeleteApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            this.LIZ = (AuthDeleteApi) objCreate;
        }

        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
        public final Observable requestActual(Object obj) {
            String req = (String) obj;
            Intrinsics.checkNotNullParameter(req, "req");
            Observable<BaseResponse> observableSubscribeOn = this.LIZ.deleteAuthInfoApp(req).subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
            return observableSubscribeOn;
        }
    };
}
