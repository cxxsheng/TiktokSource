package X;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.functions.Function;
import io.reactivex.internal.operators.observable.AbstractObservableWithUpstream;
import java.util.concurrent.Callable;

/* renamed from: X.0sNx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629060sNx<T, R> extends AbstractObservableWithUpstream<T, ObservableSource<? extends R>> {
    public final Function<? super T, ? extends ObservableSource<? extends R>> a;
    public final Function<? super Throwable, ? extends ObservableSource<? extends R>> b;
    public final Callable<? extends ObservableSource<? extends R>> c;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super ObservableSource<? extends R>> observer) {
        this.source.subscribe(new C1629050sNw(observer, this.a, this.b, this.c));
    }

    public C1629060sNx(ObservableSource<T> observableSource, Function<? super T, ? extends ObservableSource<? extends R>> function, Function<? super Throwable, ? extends ObservableSource<? extends R>> function2, Callable<? extends ObservableSource<? extends R>> callable) {
        super(observableSource);
        this.a = function;
        this.b = function2;
        this.c = callable;
    }
}
