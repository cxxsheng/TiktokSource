package X;

import io.reactivex.Completable;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;

/* renamed from: X.0sRF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631100sRF<T> extends Completable {
    public final SingleSource<T> a;

    public C1631100sRF(SingleSource<T> singleSource) {
        this.a = singleSource;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(final InterfaceC1629260sOH interfaceC1629260sOH) {
        this.a.subscribe(new SingleObserver<T>(interfaceC1629260sOH) { // from class: X.0sRG
            public final InterfaceC1629260sOH a;

            {
                this.a = interfaceC1629260sOH;
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) {
                this.a.onError(th);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
                this.a.onSubscribe(disposable);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(T t2) {
                this.a.onComplete();
            }
        });
    }
}
