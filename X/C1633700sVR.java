package X;

import io.reactivex.internal.operators.observable.ObservableWindowBoundarySupplier;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0sVR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1633700sVR<T, B> extends AbstractC1630430sQA<B> {
    public final ObservableWindowBoundarySupplier.WindowBoundaryMainObserver<T, B> b;
    public boolean c;

    @Override // io.reactivex.Observer
    public final void onComplete() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.b.innerComplete();
    }

    public C1633700sVR(ObservableWindowBoundarySupplier.WindowBoundaryMainObserver<T, B> windowBoundaryMainObserver) {
        this.b = windowBoundaryMainObserver;
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        if (this.c) {
            RxJavaPlugins.LIZJ(th);
        } else {
            this.c = true;
            this.b.innerError(th);
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(B b) {
        if (this.c) {
            return;
        }
        this.c = true;
        dispose();
        this.b.innerNext(this);
    }
}
