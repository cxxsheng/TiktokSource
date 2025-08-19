package com.bytedance.android.live.user.processer;

import X.C07AK;
import X.C07AU;
import X.C1430760nE7;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.UserExtra;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.api.UserApi;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class UserRequester implements C07AK {
    public final C07AU LIZ;
    public UserApi LIZIZ;

    public final UserApi LIZIZ() {
        if (this.LIZIZ == null) {
            this.LIZIZ = (UserApi) LiveClient.get().getService(UserApi.class);
        }
        return this.LIZIZ;
    }

    @Override // X.C07AK
    public final Single<C1430760nE7<IBaseUser, UserExtra>> queryUserWithParamsMapExt(HashMap<String, ? extends String> map) {
        return queryUserWithParamsMap(map);
    }

    public UserRequester(UserCacheHolder userDataHolder) {
        Intrinsics.checkNotNullParameter(userDataHolder, "userDataHolder");
        this.LIZ = userDataHolder;
    }

    @Override // X.C07AK
    public final Single<C1430760nE7<IBaseUser, UserExtra>> LLILZ(String str) {
        return LLILZIL(str, this.LIZ.getSecUserId(str));
    }

    @Override // X.C07AK
    public final Single<C1430760nE7<IBaseUser, UserExtra>> queryUserWithIdExt(String str) {
        String strValidUidOrVal = UserIdCompat.Companion.validUidOrVal(str, "0");
        return LLILZIL(strValidUidOrVal, this.LIZ.getSecUserId(strValidUidOrVal));
    }

    @Override // X.C07AK
    public final Single<C1430760nE7<IBaseUser, UserExtra>> queryUserWithParamsMap(HashMap<String, ? extends String> map) {
        UserApi userApiLIZIZ = LIZIZ();
        if (userApiLIZIZ == null) {
            Single<C1430760nE7<IBaseUser, UserExtra>> singleError = Single.error(new RuntimeException("TTLiveSdk init not ready"));
            Intrinsics.checkNotNull(singleError);
            return singleError;
        }
        Single<C1430760nE7<IBaseUser, UserExtra>> singleObserveOn = userApiLIZIZ.queryUserFlex(map).subscribeOn(Schedulers.io()).doOnSuccess(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1015), 442)).doOnError(new AConsumerS117S0100000_30((Function1) AFLambdaS365S0000000_12.get$arr$(39), 442)).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "observeOn(...)");
        return singleObserveOn;
    }

    @Override // X.C07AK
    public final Single<C1430760nE7<IBaseUser, UserExtra>> LIZ(HashMap<String, ? extends String> map, Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        UserApi userApiLIZIZ = LIZIZ();
        if (userApiLIZIZ == null) {
            Single<C1430760nE7<IBaseUser, UserExtra>> singleError = Single.error(new RuntimeException("TTLiveSdk init not ready"));
            Intrinsics.checkNotNull(singleError);
            return singleError;
        }
        Single<C1430760nE7<IBaseUser, UserExtra>> singleDoOnSuccess = userApiLIZIZ.queryUser(map, headers).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnSuccess(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1016), 442));
        Intrinsics.checkNotNull(singleDoOnSuccess);
        return singleDoOnSuccess;
    }

    @Override // X.C07AK
    public final Single<C1430760nE7<IBaseUser, UserExtra>> LLILZIL(String str, String str2) {
        UserApi userApiLIZIZ = LIZIZ();
        if (userApiLIZIZ == null) {
            Single<C1430760nE7<IBaseUser, UserExtra>> singleError = Single.error(new RuntimeException("TTLiveSdk init not ready"));
            Intrinsics.checkNotNull(singleError);
            return singleError;
        }
        Single<C1430760nE7<IBaseUser, UserExtra>> singleObserveOn = userApiLIZIZ.queryUserFlex(str, 2L, str2).subscribeOn(Schedulers.io()).doOnSuccess(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1017), 442)).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(singleObserveOn, "observeOn(...)");
        return singleObserveOn;
    }
}
