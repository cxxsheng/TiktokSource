package X;

import Y.AConsumerS119S0100000_32;
import io.reactivex.Completable;
import io.reactivex.Maybe;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.SingleTransformer;
import io.reactivex.disposables.CompositeDisposable;

/* renamed from: X.0sRz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631560sRz<T> implements ObservableTransformer<T, T>, SingleTransformer<T, T>, InterfaceC1632170sSy<T, T>, InterfaceC1631300sRZ {
    public final CompositeDisposable a;

    public C1631560sRz(CompositeDisposable compositeDisposable) {
        this.a = compositeDisposable;
    }

    @Override // X.InterfaceC1631300sRZ
    public final Completable LIZ(Completable completable) {
        return completable.doOnSubscribe(new AConsumerS119S0100000_32(this, 13));
    }

    @Override // X.InterfaceC1632170sSy
    public final MaybeSource<T> LIZJ(Maybe<T> maybe) {
        return maybe.doOnSubscribe(new AConsumerS119S0100000_32(this, 16));
    }

    @Override // io.reactivex.SingleTransformer
    public final SingleSource<T> apply(Single<T> single) {
        return single.doOnSubscribe(new AConsumerS119S0100000_32(this, 15));
    }

    @Override // io.reactivex.ObservableTransformer
    public final ObservableSource<T> apply(Observable<T> observable) {
        return observable.doOnSubscribe(new AConsumerS119S0100000_32(this, 14));
    }
}
