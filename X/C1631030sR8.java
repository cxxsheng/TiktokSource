package X;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;

/* renamed from: X.0sR8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631030sR8<T> extends Single<T> {
    public final SingleSource<T> a;
    public final Consumer<? super T> b;

    @Override // io.reactivex.Single
    public final void subscribeActual(final SingleObserver<? super T> singleObserver) {
        this.a.subscribe(new SingleObserver<T>(singleObserver) { // from class: X.0sR9
            public final SingleObserver<? super T> a;

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) {
                this.a.onError(th);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
                this.a.onSubscribe(disposable);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(T t2) throws Throwable {
                try {
                    this.b.b.accept(t2);
                    this.a.onSuccess(t2);
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    this.a.onError(th);
                }
            }

            {
                this.a = singleObserver;
            }
        });
    }

    public C1631030sR8(SingleSource<T> singleSource, Consumer<? super T> consumer) {
        this.a = singleSource;
        this.b = consumer;
    }
}
