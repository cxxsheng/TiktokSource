package X;

import io.reactivex.Observer;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.Iterator;

/* renamed from: X.0sP4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1629750sP4<T> extends AbstractC1629680sOx<T> {
    public final Observer<? super T> a;
    public final Iterator<? extends T> b;
    public volatile boolean c;
    public boolean d;
    public boolean e;
    public boolean f;

    @Override // X.InterfaceC1630070sPa
    public final void clear() {
        this.e = true;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.c = true;
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.c;
    }

    @Override // X.InterfaceC1630070sPa
    public final boolean isEmpty() {
        return this.e;
    }

    @Override // X.InterfaceC1630070sPa
    public final T poll() {
        if (this.e) {
            return null;
        }
        if (this.f) {
            if (!this.b.hasNext()) {
                this.e = true;
                return null;
            }
        } else {
            this.f = true;
        }
        T next = this.b.next();
        ObjectHelper.requireNonNull(next, "The iterator returned a null value");
        return next;
    }

    @Override // X.InterfaceC1632100sSr
    public final int requestFusion(int i) {
        if ((i & 1) != 0) {
            this.d = true;
            return 1;
        }
        return 0;
    }

    public C1629750sP4(Observer<? super T> observer, Iterator<? extends T> it) {
        this.a = observer;
        this.b = it;
    }
}
