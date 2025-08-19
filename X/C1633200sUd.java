package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.operators.observable.ObservableAmb;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0sUd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1633200sUd<T> implements Disposable {
    public final Observer<? super T> a;
    public final ObservableAmb.AmbInnerObserver<T>[] b;
    public final AtomicInteger c = new AtomicInteger();

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        if (this.c.get() == -1) {
            return true;
        }
        return false;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        if (this.c.get() != -1) {
            this.c.lazySet(-1);
            for (ObservableAmb.AmbInnerObserver<T> ambInnerObserver : this.b) {
                ambInnerObserver.dispose();
            }
        }
    }

    public final boolean LIZ(int i) {
        int i2 = this.c.get();
        int i3 = 0;
        if (i2 == 0) {
            if (!this.c.compareAndSet(0, i)) {
                return false;
            }
            ObservableAmb.AmbInnerObserver<T>[] ambInnerObserverArr = this.b;
            int length = ambInnerObserverArr.length;
            while (i3 < length) {
                int i4 = i3 + 1;
                if (i4 != i) {
                    ambInnerObserverArr[i3].dispose();
                }
                i3 = i4;
            }
            return true;
        }
        if (i2 == i) {
            return true;
        }
        return false;
    }

    public C1633200sUd(Observer<? super T> observer, int i) {
        this.a = observer;
        this.b = new ObservableAmb.AmbInnerObserver[i];
    }
}
