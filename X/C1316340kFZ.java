package X;

import Y.AFunctionS461S0100000_28;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.privacy.partsee.PartSeeApi;
import com.ss.android.ugc.aweme.services.RetrofitService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kFZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1316340kFZ {
    public static final /* synthetic */ int LIZ = 0;

    public static Observable LIZ(String str) {
        PartSeeApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(CommonConstants.LIZIZ).create(PartSeeApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        Observable<R> map = ((PartSeeApi) objCreate).getPartSeeList(0, str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS461S0100000_28(AFLambdaS396S0000000_38.get$arr$(416), 16));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
