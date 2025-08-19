package X;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.functions.Function;

/* renamed from: X.0sPU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630010sPU<T> extends Single<T> {
    public final SingleSource<? extends T> a;
    public final Function<? super Throwable, ? extends T> b;
    public final T c;

    @Override // io.reactivex.Single
    public final void subscribeActual(final SingleObserver<? super T> singleObserver) {
        this.a.subscribe(new SingleObserver<T>(singleObserver) { // from class: X.0sPT
            public final SingleObserver<? super T> a;

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
                this.a.onSubscribe(disposable);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(T t2) {
                this.a.onSuccess(t2);
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) throws Throwable {
                T tApply;
                C1630010sPU c1630010sPU = this.b;
                Function<? super Throwable, ? extends T> function = c1630010sPU.b;
                if (function != null) {
                    try {
                        tApply = function.apply(th);
                    } catch (Throwable th2) {
                        C19882812k3.LIZ(th2);
                        this.a.onError(new CompositeException(th, th2));
                        return;
                    }
                } else {
                    tApply = c1630010sPU.c;
                }
                if (tApply == null) {
                    NullPointerException nullPointerException = new NullPointerException("Value supplied was null");
                    nullPointerException.initCause(th);
                    this.a.onError(nullPointerException);
                    return;
                }
                this.a.onSuccess(tApply);
            }

            {
                this.a = singleObserver;
            }
        });
    }

    public C1630010sPU(SingleSource<? extends T> singleSource, Function<? super Throwable, ? extends T> function, T t2) {
        this.a = singleSource;
        this.b = function;
        this.c = t2;
    }
}
