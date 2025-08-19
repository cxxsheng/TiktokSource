package X;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.shortvideo.AVApiImpl;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.publish.JXPrePublishCheckApi;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G5Q, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G5Q {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String vid, final Function1 onSuccess, final Function1 onFailed) {
        final AFLambdaS362S0000000_9 onSubscribe = AFLambdaS362S0000000_9.get$arr$(359);
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        Intrinsics.checkNotNullParameter(onSubscribe, "onSubscribe");
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        ((JXPrePublishCheckApi) CreativeNetworkFactory.LIZ(strLIZIZ, JXPrePublishCheckApi.class, 2101, null)).cancelPrePublish(vid).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<BaseResponse>() { // from class: X.02L0
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                onFailed.invoke(e);
            }

            @Override // io.reactivex.Observer
            public final void onNext(BaseResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                onSuccess.invoke(response);
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                onSubscribe.invoke(d);
            }
        });
    }

    public static void LIZIZ(String vid, final Function1 onSuccess, final Function1 onFailed) {
        final AFLambdaS362S0000000_9 onSubscribe = AFLambdaS362S0000000_9.get$arr$(360);
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        Intrinsics.checkNotNullParameter(onSubscribe, "onSubscribe");
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        ((JXPrePublishCheckApi) CreativeNetworkFactory.LIZ(strLIZIZ, JXPrePublishCheckApi.class, 2101, null)).completePrePublish(vid).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<BaseResponse>() { // from class: X.02L1
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                onFailed.invoke(e);
            }

            @Override // io.reactivex.Observer
            public final void onNext(BaseResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                onSuccess.invoke(response);
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                onSubscribe.invoke(d);
            }
        });
    }
}
