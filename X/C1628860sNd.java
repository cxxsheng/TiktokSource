package X;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.operators.observable.AbstractObservableWithUpstream;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0sNd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1628860sNd<T> extends Single<Boolean> implements InterfaceC1358750lLy<Boolean> {
    public final ObservableSource<T> a;
    public final Predicate<? super T> b;

    @Override // X.InterfaceC1358750lLy
    public final Observable<Boolean> LIZJ() {
        final ObservableSource<T> observableSource = this.a;
        final Predicate<? super T> predicate = this.b;
        AbstractObservableWithUpstream<T, Boolean> abstractObservableWithUpstream = new AbstractObservableWithUpstream<T, Boolean>(observableSource, predicate) { // from class: X.0sNC
            public final Predicate<? super T> a;

            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super Boolean> observer) {
                this.source.subscribe(new C1628580sNB(observer, this.a));
            }

            {
                this.a = predicate;
            }
        };
        RxJavaPlugins.onAssembly(abstractObservableWithUpstream);
        return abstractObservableWithUpstream;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super Boolean> singleObserver) {
        this.a.subscribe(new C1628870sNe(singleObserver, this.b));
    }

    public C1628860sNd(ObservableSource<T> observableSource, Predicate<? super T> predicate) {
        this.a = observableSource;
        this.b = predicate;
    }
}
