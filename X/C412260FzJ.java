package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.playlet.api.PlayletTabPopupApi;
import com.ss.android.ugc.aweme.playlet.api.PlayletTabSkyWindowApi;
import com.ss.android.ugc.aweme.playlet.model.PlayletTabPopupResponse;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FzJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412260FzJ {
    public final PlayletTabSkyWindowApi LIZ;
    public final PlayletTabPopupApi LIZIZ;

    public C412260FzJ() {
        PlayletTabSkyWindowApi.LIZ.getClass();
        this.LIZ = C412250FzI.LIZ();
        PlayletTabPopupApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(PlayletTabPopupApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.LIZIZ = (PlayletTabPopupApi) objCreate;
    }

    public static Observable LIZIZ(String str, Map queryMap) {
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        PlayletTabSkyWindowApi.LIZ.getClass();
        Observable<JsonObject> observableObserveOn = C412250FzI.LIZ().getPlayletSkyWindowData(queryMap, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public final Observable<PlayletTabPopupResponse> LIZ(String scene, String fromChannel) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(fromChannel, "fromChannel");
        Observable<PlayletTabPopupResponse> observableObserveOn = this.LIZIZ.getPlayletPopupData(scene, fromChannel).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}
