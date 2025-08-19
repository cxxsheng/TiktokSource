package X;

import io.reactivex.Observer;
import io.reactivex.internal.functions.ObjectHelper;

/* renamed from: X.0sQ8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630410sQ8<T> extends AbstractC1629680sOx<T> {
    public final Observer<? super T> a;
    public final T[] b;
    public int c;
    public boolean d;
    public volatile boolean e;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.e = true;
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.e;
    }

    @Override // X.InterfaceC1630070sPa
    public final void clear() {
        this.c = this.b.length;
    }

    @Override // X.InterfaceC1630070sPa
    public final boolean isEmpty() {
        if (this.c == this.b.length) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1630070sPa
    public final T poll() {
        int i = this.c;
        T[] tArr = this.b;
        if (i != tArr.length) {
            this.c = i + 1;
            T t2 = tArr[i];
            ObjectHelper.requireNonNull(t2, "The array element is null");
            return t2;
        }
        return null;
    }

    @Override // X.InterfaceC1632100sSr
    public final int requestFusion(int i) {
        if ((i & 1) != 0) {
            this.d = true;
            return 1;
        }
        return 0;
    }

    public C1630410sQ8(Observer<? super T> observer, T[] tArr) {
        this.a = observer;
        this.b = tArr;
    }
}
