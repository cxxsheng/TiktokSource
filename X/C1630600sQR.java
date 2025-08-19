package X;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.observable.ObservableScalarXMap;
import java.util.concurrent.Callable;

/* renamed from: X.0sQR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630600sQR<T, R> extends Observable<R> {
    public final T a;
    public final Function<? super T, ? extends ObservableSource<? extends R>> b;

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) throws Throwable {
        try {
            ObservableSource<? extends R> observableSourceApply = this.b.apply(this.a);
            ObjectHelper.requireNonNull(observableSourceApply, "The mapper returned a null ObservableSource");
            ObservableSource<? extends R> observableSource = observableSourceApply;
            if (observableSource instanceof Callable) {
                try {
                    Object objCall = ((Callable) observableSource).call();
                    if (objCall == null) {
                        EmptyDisposable.complete(observer);
                        return;
                    }
                    ObservableScalarXMap.ScalarDisposable scalarDisposable = new ObservableScalarXMap.ScalarDisposable(observer, objCall);
                    observer.onSubscribe(scalarDisposable);
                    scalarDisposable.run();
                    return;
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    EmptyDisposable.error(th, observer);
                    return;
                }
            }
            observableSource.subscribe(observer);
        } catch (Throwable th2) {
            EmptyDisposable.error(th2, observer);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1630600sQR(Function function, Object obj) {
        this.a = obj;
        this.b = function;
    }
}
