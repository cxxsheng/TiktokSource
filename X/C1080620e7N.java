package X;

import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.school.api.SchoolApi;
import com.ss.android.ugc.aweme.school.model.SchoolUserInfo;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e7N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1080620e7N {
    public static final SchoolApi LIZ = (SchoolApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(SchoolApi.class);

    public static Observable LIZIZ(boolean z) {
        Observable<SchoolUserInfo> observableObserveOn = LIZ.getSchoolUserInfo(z, "", "", "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    public static Observable LIZ(String aid, Map map) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(map, "map");
        Observable<BaseResponse> observableObserveOn = LIZ.disLikeAweme(aid, map).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}
