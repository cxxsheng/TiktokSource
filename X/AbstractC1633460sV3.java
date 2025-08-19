package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* renamed from: X.0sV3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1633460sV3<T, R> implements Observer<T>, InterfaceC1630060sPZ<R> {
    public final Observer<? super R> a;
    public Disposable b;
    public InterfaceC1630060sPZ<T> c;
    public boolean d;
    public int e;

    @Override // X.InterfaceC1630070sPa
    public void clear() {
        this.c.clear();
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.b.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.b.isDisposed();
    }

    @Override // X.InterfaceC1630070sPa
    public final boolean isEmpty() {
        return this.c.isEmpty();
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        if (this.d) {
            return;
        }
        this.d = true;
        this.a.onComplete();
    }

    public AbstractC1633460sV3(Observer<? super R> observer) {
        this.a = observer;
    }

    @Override // X.InterfaceC1630070sPa
    public final boolean offer(R r) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public final void LIZ(Throwable th) {
        C19882812k3.LIZ(th);
        this.b.dispose();
        onError(th);
    }

    public final int LIZIZ(int i) {
        InterfaceC1630060sPZ<T> interfaceC1630060sPZ = this.c;
        if (interfaceC1630060sPZ != null && (i & 4) == 0) {
            int iRequestFusion = interfaceC1630060sPZ.requestFusion(i);
            if (iRequestFusion != 0) {
                this.e = iRequestFusion;
            }
            return iRequestFusion;
        }
        return 0;
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        if (this.d) {
            RxJavaPlugins.LIZJ(th);
        } else {
            this.d = true;
            this.a.onError(th);
        }
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.validate(this.b, disposable)) {
            this.b = disposable;
            if (disposable instanceof InterfaceC1630060sPZ) {
                this.c = (InterfaceC1630060sPZ) disposable;
            }
            this.a.onSubscribe(this);
        }
    }
}
