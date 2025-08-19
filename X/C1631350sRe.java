package X;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiPredicate;

/* renamed from: X.0sRe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631350sRe<T> extends Single<Boolean> {
    public final SingleSource<T> a;
    public final Object b;
    public final BiPredicate<Object, Object> c;

    @Override // io.reactivex.Single
    public final void subscribeActual(final SingleObserver<? super Boolean> singleObserver) {
        this.a.subscribe(new SingleObserver<T>(singleObserver) { // from class: X.0sRf
            public final SingleObserver<? super Boolean> a;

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
                    C1631350sRe c1631350sRe = this.b;
                    this.a.onSuccess(Boolean.valueOf(c1631350sRe.c.test(t2, c1631350sRe.b)));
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

    public C1631350sRe(SingleSource<T> singleSource, Object obj, BiPredicate<Object, Object> biPredicate) {
        this.a = singleSource;
        this.b = obj;
        this.c = biPredicate;
    }
}
