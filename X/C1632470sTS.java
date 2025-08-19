package X;

import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0sTS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632470sTS<T, U> extends AbstractC1630430sQA<U> {
    public final C1632460sTR<T, U> b;
    public final long c;
    public final T d;
    public boolean e;
    public final AtomicBoolean f = new AtomicBoolean();

    @Override // io.reactivex.Observer
    public final void onComplete() {
        if (this.e) {
            return;
        }
        this.e = true;
        LIZ();
    }

    public final void LIZ() {
        if (this.f.compareAndSet(false, true)) {
            C1632460sTR<T, U> c1632460sTR = this.b;
            long j = this.c;
            T t2 = this.d;
            if (j == c1632460sTR.e) {
                c1632460sTR.a.onNext(t2);
            }
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(U u) {
        if (this.e) {
            return;
        }
        this.e = true;
        dispose();
        LIZ();
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        if (this.e) {
            RxJavaPlugins.LIZJ(th);
        } else {
            this.e = true;
            this.b.onError(th);
        }
    }

    public C1632470sTS(C1632460sTR<T, U> c1632460sTR, long j, T t2) {
        this.b = c1632460sTR;
        this.c = j;
        this.d = t2;
    }
}
