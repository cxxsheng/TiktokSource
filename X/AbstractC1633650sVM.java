package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.queue.MpscLinkedQueue;

/* renamed from: X.0sVM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1633650sVM<T, U, V> extends C1633790sVa implements Observer<T>, InterfaceC1633520sV9<U, V> {
    public final Observer<? super V> b;
    public final InterfaceC1632270sT8<U> c;
    public volatile boolean d;
    public volatile boolean e;
    public Throwable f;

    public void LIZ(Observer<? super V> observer, U u) {
    }

    public final boolean LIZIZ() {
        if (this.a.getAndIncrement() == 0) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        if (this.a.get() != 0 || !this.a.compareAndSet(0, 1)) {
            return false;
        }
        return true;
    }

    public final int LJFF(int i) {
        return this.a.addAndGet(i);
    }

    public AbstractC1633650sVM(C1633020sUL c1633020sUL, MpscLinkedQueue mpscLinkedQueue) {
        this.b = c1633020sUL;
        this.c = mpscLinkedQueue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL(Object obj, Disposable disposable) {
        Observer<? super V> observer = this.b;
        InterfaceC1632270sT8<U> interfaceC1632270sT8 = this.c;
        if (this.a.get() == 0 && this.a.compareAndSet(0, 1)) {
            LIZ(observer, obj);
            if (LJFF(-1) == 0) {
                return;
            }
        } else {
            interfaceC1632270sT8.offer(obj);
            if (!LIZIZ()) {
                return;
            }
        }
        C1633510sV8.LIZIZ(interfaceC1632270sT8, observer, disposable, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(Object obj, Disposable disposable) {
        Observer<? super V> observer = this.b;
        InterfaceC1632270sT8<U> interfaceC1632270sT8 = this.c;
        if (this.a.get() == 0 && this.a.compareAndSet(0, 1)) {
            if (interfaceC1632270sT8.isEmpty()) {
                LIZ(observer, obj);
                if (LJFF(-1) == 0) {
                    return;
                }
            } else {
                interfaceC1632270sT8.offer(obj);
            }
        } else {
            interfaceC1632270sT8.offer(obj);
            if (!LIZIZ()) {
                return;
            }
        }
        C1633510sV8.LIZIZ(interfaceC1632270sT8, observer, disposable, this);
    }
}
