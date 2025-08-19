package X;

import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.material.VideoCutDetailApi;
import com.ss.android.ugc.aweme.material.ui.videocutv2.listfragment.model.VideoCutDetailAwemeList;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kTc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325050kTc {
    public static final /* synthetic */ C1325050kTc LIZ = new C1325050kTc();
    public static final VideoCutDetailApi LIZIZ = (VideoCutDetailApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(VideoCutDetailApi.class);

    public static Observable LIZ(String str) {
        Observable<C1325030kTa> observableObserveOn = LIZIZ.getVideoCutComplianceInfoObservable(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public static VideoCutDetailAwemeList LIZJ(long j, long j2, String cutSameSdkVersion, String cityCode) throws ExecutionException, InterruptedException {
        Intrinsics.checkNotNullParameter(cutSameSdkVersion, "cutSameSdkVersion");
        Intrinsics.checkNotNullParameter(cityCode, "cityCode");
        VideoCutDetailAwemeList videoCutDetailAwemeList = LIZIZ.getVideoCutTemplateAwemeList(j, cutSameSdkVersion, j2, cityCode).get();
        Intrinsics.checkNotNullExpressionValue(videoCutDetailAwemeList, "get(...)");
        return videoCutDetailAwemeList;
    }

    public static Observable LIZIZ(C1325050kTc c1325050kTc, String templates, String str, String str2, String str3) {
        c1325050kTc.getClass();
        Intrinsics.checkNotNullParameter(templates, "templates");
        Observable<C20984083v> observableObserveOn = LIZIZ.getMergedMvDetailObservable(templates, str, str2, 6, str3, false).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}
