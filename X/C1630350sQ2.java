package X;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.functions.BiConsumer;

/* renamed from: X.0sQ2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630350sQ2<T> extends Single<T> {
    public final SingleSource<T> a;
    public final BiConsumer<? super T, ? super Throwable> b;

    @Override // io.reactivex.Single
    public final void subscribeActual(final SingleObserver<? super T> singleObserver) {
        this.a.subscribe(new SingleObserver<T>(singleObserver) { // from class: X.0sQ1
            public final SingleObserver<? super T> a;

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
                this.a.onSubscribe(disposable);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(T t2) throws Throwable {
                try {
                    this.b.b.accept(t2, null);
                    this.a.onSuccess(t2);
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    this.a.onError(th);
                }
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) throws Throwable {
                try {
                    this.b.b.accept(null, th);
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

    public C1630350sQ2(SingleSource<T> singleSource, BiConsumer<? super T, ? super Throwable> biConsumer) {
        this.a = singleSource;
        this.b = biConsumer;
    }
}
