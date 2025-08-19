package X;

import com.ss.android.ugc.aweme.shortvideo.AVApiImpl;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.publish.ConfigAuthApi;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishConfigModel;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G5S, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G5S {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String vid, String scene, final Function1 onSuccess, final Function1 onFailed, final Function1 onSubscribe) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        Intrinsics.checkNotNullParameter(onSubscribe, "onSubscribe");
        String strLIZIZ = AVApiImpl.LIZ().LIZIZ();
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAPI_URL_PREFIX_SI(...)");
        ((ConfigAuthApi) CreativeNetworkFactory.LIZ(strLIZIZ, ConfigAuthApi.class, 1301, null)).getConfigAuth(vid, scene).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<PublishConfigModel>() { // from class: X.08DS
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                onFailed.invoke(e);
            }

            @Override // io.reactivex.Observer
            public final void onNext(PublishConfigModel response) {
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
