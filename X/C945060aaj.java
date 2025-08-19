package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.schedulers.Schedulers;

/* renamed from: X.0aaj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C945060aaj<T> implements InterfaceC1631540sRx<T> {
    public static final C1637620sbl a;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "IoToUiP4Transformer_<clinit>");
        a = new C1637620sbl(transmitHandler, false);
    }

    @Override // X.InterfaceC1631300sRZ
    public final Completable LIZ(Completable completable) {
        return completable.subscribeOn(Schedulers.io()).observeOn(a);
    }

    @Override // X.InterfaceC1632150sSw
    public final Flowable LIZIZ(Flowable flowable) {
        return flowable.subscribeOn(Schedulers.io()).observeOn(a);
    }

    @Override // X.InterfaceC1632170sSy
    public final MaybeSource<T> LIZJ(Maybe<T> maybe) {
        return maybe.subscribeOn(Schedulers.io()).observeOn(a);
    }

    @Override // io.reactivex.SingleTransformer
    public final SingleSource<T> apply(Single<T> single) {
        return single.subscribeOn(Schedulers.io()).observeOn(a);
    }

    @Override // io.reactivex.ObservableTransformer
    public final ObservableSource<T> apply(Observable<T> observable) {
        return observable.subscribeOn(Schedulers.io()).observeOn(a);
    }
}
