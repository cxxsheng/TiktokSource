package X;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.functions.Function;
import io.reactivex.internal.operators.observable.AbstractObservableWithUpstream;

/* renamed from: X.0sQD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630460sQD<T> extends AbstractObservableWithUpstream<T, T> {
    public final Function<? super Throwable, ? extends ObservableSource<? extends T>> a;
    public final boolean b;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        C1630450sQC c1630450sQC = new C1630450sQC(observer, this.a, this.b);
        observer.onSubscribe(c1630450sQC.d);
        this.source.subscribe(c1630450sQC);
    }

    public C1630460sQD(ObservableSource<T> observableSource, Function<? super Throwable, ? extends ObservableSource<? extends T>> function, boolean z) {
        super(observableSource);
        this.a = function;
        this.b = z;
    }
}
