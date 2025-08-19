package X;

import Y.AFunctionS463S0100000_30;
import android.app.Activity;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.internal.operators.observable.ObservableRetryWhen;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subjects.PublishSubject;

/* renamed from: X.0muS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1418570muS<T> implements ObservableTransformer<T, T> {
    public final Activity a;
    public final String b;

    @Override // io.reactivex.ObservableTransformer
    public final ObservableSource<T> apply(Observable<T> observable) {
        C1631590sS2 c1631590sS2 = (C1631590sS2) observable.as(new C923850a2W());
        AFunctionS463S0100000_30 aFunctionS463S0100000_30 = new AFunctionS463S0100000_30(this, 57);
        c1631590sS2.getClass();
        ObservableRetryWhen observableRetryWhen = new ObservableRetryWhen(c1631590sS2.LIZ, aFunctionS463S0100000_30);
        RxJavaPlugins.onAssembly(observableRetryWhen);
        return observableRetryWhen;
    }

    public C1418570muS(Activity activity, String str) {
        this.a = activity;
        this.b = str;
    }

    public final void LIZ(final PublishSubject<Integer> publishSubject, int i, String str, String str2, String str3, final ApiServerException apiServerException) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MinorInterceptTransformer handleMinorIntercept,errorCode is ");
        sb.append(i);
        C20878916gK.LJ("MinorInterceptTransformer", StringBuilderCache.release(sb));
        RequestError requestError = new RequestError();
        requestError.url = ((CustomApiServerException) apiServerException).getUrl();
        requestError.message = apiServerException.getMessage();
        requestError.prompts = apiServerException.getPrompt();
        requestError.setBlockNotice(apiServerException.isBlockNotice());
        ((InterfaceC1430390nDW) C1486680ogJ.LIZ(InterfaceC1430390nDW.class)).hQ(this.a, i, this.b, new InterfaceC1430380nDV() { // from class: X.0msm
            @Override // X.InterfaceC1430380nDV
            public final void onVerifyFail() {
                apiServerException.setBlockNotice(true);
                publishSubject.onError(apiServerException);
            }

            @Override // X.InterfaceC1430380nDV
            public final void onVerifySuccess() {
                publishSubject.onNext(1);
            }

            @Override // X.InterfaceC1430380nDV
            public final void LIZ() {
                ApiServerException apiServerException2 = new ApiServerException(42200);
                apiServerException2.setAlert(C1621630sBy.LJJIII(R.string.__res_0x7f11b821));
                publishSubject.onError(apiServerException2);
            }
        }, str, str2, str3, requestError, true);
    }
}
