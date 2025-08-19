package X;

import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0sQO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630570sQO implements InterfaceC1629260sOH {
    public final InterfaceC1629260sOH a;
    public final CompositeDisposable b;
    public final AtomicThrowable c;
    public final AtomicInteger d;

    @Override // X.InterfaceC1629260sOH
    public final void onComplete() {
        if (this.d.decrementAndGet() == 0) {
            Throwable thTerminate = this.c.terminate();
            if (thTerminate == null) {
                this.a.onComplete();
            } else {
                this.a.onError(thTerminate);
            }
        }
    }

    @Override // X.InterfaceC1629260sOH
    public final void onSubscribe(Disposable disposable) {
        this.b.add(disposable);
    }

    @Override // X.InterfaceC1629260sOH
    public final void onError(Throwable th) {
        if (this.c.addThrowable(th)) {
            if (this.d.decrementAndGet() == 0) {
                Throwable thTerminate = this.c.terminate();
                if (thTerminate == null) {
                    this.a.onComplete();
                    return;
                } else {
                    this.a.onError(thTerminate);
                    return;
                }
            }
            return;
        }
        RxJavaPlugins.LIZJ(th);
    }

    public C1630570sQO(InterfaceC1629260sOH interfaceC1629260sOH, CompositeDisposable compositeDisposable, AtomicThrowable atomicThrowable, AtomicInteger atomicInteger) {
        this.a = interfaceC1629260sOH;
        this.b = compositeDisposable;
        this.c = atomicThrowable;
        this.d = atomicInteger;
    }
}
