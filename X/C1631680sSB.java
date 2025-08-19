package X;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.functions.Function;
import io.reactivex.internal.operators.observable.AbstractObservableWithUpstream;

/* renamed from: X.0sSB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631680sSB<T, R> extends AbstractObservableWithUpstream<T, R> {
    public final Function<? super T, ? extends C1631820sSP<R>> a;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        this.source.subscribe(new C1631600sS3(observer, this.a));
    }

    public C1631680sSB(ObservableSource<T> observableSource, Function<? super T, ? extends C1631820sSP<R>> function) {
        super(observableSource);
        this.a = function;
    }
}
