package X;

import io.reactivex.CompletableSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.Callable;

/* renamed from: X.0sPV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630020sPV<T> extends Single<T> {
    public final CompletableSource a;
    public final Callable<? extends T> b;
    public final T c;

    @Override // io.reactivex.Single
    public final void subscribeActual(final SingleObserver<? super T> singleObserver) {
        this.a.subscribe(new InterfaceC1629260sOH(singleObserver) { // from class: X.0sPW
            public final SingleObserver<? super T> a;

            @Override // X.InterfaceC1629260sOH
            public final void onComplete() throws Throwable {
                Object objCall;
                C1630020sPV c1630020sPV = this.b;
                Callable<? extends T> callable = c1630020sPV.b;
                if (callable != 0) {
                    try {
                        objCall = callable.call();
                    } catch (Throwable th) {
                        C19882812k3.LIZ(th);
                        this.a.onError(th);
                        return;
                    }
                } else {
                    objCall = c1630020sPV.c;
                }
                if (objCall == null) {
                    this.a.onError(new NullPointerException("The value supplied is null"));
                } else {
                    this.a.onSuccess(objCall);
                }
            }

            @Override // X.InterfaceC1629260sOH
            public final void onError(Throwable th) {
                this.a.onError(th);
            }

            @Override // X.InterfaceC1629260sOH
            public final void onSubscribe(Disposable disposable) {
                this.a.onSubscribe(disposable);
            }

            {
                this.a = singleObserver;
            }
        });
    }

    public C1630020sPV(CompletableSource completableSource, Callable<? extends T> callable, T t2) {
        this.a = completableSource;
        this.c = t2;
        this.b = callable;
    }
}
