package X;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.observable.AbstractObservableWithUpstream;
import java.util.Collection;
import java.util.concurrent.Callable;

/* renamed from: X.0sPN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629940sPN<T, U extends Collection<? super T>> extends AbstractObservableWithUpstream<T, U> {
    public final Callable<U> a;

    public C1629940sPN(ObservableSource observableSource) {
        super(observableSource);
        this.a = new C0G7J(16);
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super U> observer) throws Throwable {
        try {
            U uCall = this.a.call();
            ObjectHelper.requireNonNull(uCall, "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
            this.source.subscribe(new C1629950sPO(observer, uCall));
        } catch (Throwable th) {
            C19882812k3.LIZ(th);
            EmptyDisposable.error(th, observer);
        }
    }

    public C1629940sPN(ObservableSource<T> observableSource, Callable<U> callable) {
        super(observableSource);
        this.a = callable;
    }
}
