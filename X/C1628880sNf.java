package X;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.internal.operators.observable.AbstractObservableWithUpstream;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0sNf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1628880sNf<T> extends Single<Long> implements InterfaceC1358750lLy<Long> {
    public final ObservableSource<T> a;

    @Override // X.InterfaceC1358750lLy
    public final Observable<Long> LIZJ() {
        final ObservableSource<T> observableSource = this.a;
        AbstractObservableWithUpstream<T, Long> abstractObservableWithUpstream = new AbstractObservableWithUpstream<T, Long>(observableSource) { // from class: X.0sN2
            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super Long> observer) {
                this.source.subscribe(new C1628480sN1(observer));
            }
        };
        RxJavaPlugins.onAssembly(abstractObservableWithUpstream);
        return abstractObservableWithUpstream;
    }

    public C1628880sNf(ObservableSource<T> observableSource) {
        this.a = observableSource;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super Long> singleObserver) {
        this.a.subscribe(new C1628890sNg(singleObserver));
    }
}
