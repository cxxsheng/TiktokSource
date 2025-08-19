package X;

import Y.AConsumerS90S0100000_2;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.ugc.aweme.live.api.IOpenPlatformApi;
import com.ss.android.ugc.aweme.live.model.GetLiveDebugPermissionResponse;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05lJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1487805lJ {
    public Disposable LIZ;

    public final boolean LIZ(String appId, C1481905kM callback) {
        IBuilder iBuilderCreateBuilder;
        IRetrofit iRetrofitBuild;
        IOpenPlatformApi iOpenPlatformApi;
        Observable<GetLiveDebugPermissionResponse> observableCheckIsInWhiteList;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        if (iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin == null || (iBuilderCreateBuilder = iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder("https://webcast-open.amemv.com")) == null || (iRetrofitBuild = iBuilderCreateBuilder.build()) == null || (iOpenPlatformApi = (IOpenPlatformApi) iRetrofitBuild.create(IOpenPlatformApi.class)) == null || (observableCheckIsInWhiteList = iOpenPlatformApi.checkIsInWhiteList(appId)) == null || (disposableSubscribe = observableCheckIsInWhiteList.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(callback, 282), 85), new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(callback, 283), 85))) == null) {
            return false;
        }
        this.LIZ = disposableSubscribe;
        return true;
    }
}
