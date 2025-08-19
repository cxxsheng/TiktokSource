package X;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.functions.Consumer;

/* renamed from: X.0sPQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629970sPQ<T> extends Single<T> {
    public final SingleSource<T> a;
    public final Consumer<? super Throwable> b;

    @Override // io.reactivex.Single
    public final void subscribeActual(final SingleObserver<? super T> singleObserver) {
        this.a.subscribe(new SingleObserver<T>(singleObserver) { // from class: X.0sPP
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
                try {
                    this.b.b.accept(th);
                } catch (Throwable th2) {
                    C19882812k3.LIZ(th2);
                    th = new CompositeException(th, th2);
                }
                this.a.onError(th);
            }

            {
                this.a = singleObserver;
            }
        });
    }

    public C1629970sPQ(SingleSource<T> singleSource, Consumer<? super Throwable> consumer) {
        this.a = singleSource;
        this.b = consumer;
    }
}
