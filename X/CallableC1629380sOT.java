package X;

import io.reactivex.Maybe;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* renamed from: X.0sOT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class CallableC1629380sOT<T> extends Maybe<T> implements Callable<T> {
    public final Callable<? extends T> a;

    @Override // java.util.concurrent.Callable
    public final T call() {
        return this.a.call();
    }

    public CallableC1629380sOT(Callable<? extends T> callable) {
        this.a = callable;
    }

    @Override // io.reactivex.Maybe
    public final void LJIILJJIL(InterfaceC1629370sOS<? super T> interfaceC1629370sOS) throws Throwable {
        Disposable disposableEmpty = Disposables.empty();
        interfaceC1629370sOS.onSubscribe(disposableEmpty);
        if (!disposableEmpty.isDisposed()) {
            try {
                T tCall = this.a.call();
                if (!disposableEmpty.isDisposed()) {
                    if (tCall == null) {
                        interfaceC1629370sOS.onComplete();
                    } else {
                        interfaceC1629370sOS.onSuccess(tCall);
                    }
                }
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                if (!disposableEmpty.isDisposed()) {
                    interfaceC1629370sOS.onError(th);
                } else {
                    RxJavaPlugins.LIZJ(th);
                }
            }
        }
    }
}
