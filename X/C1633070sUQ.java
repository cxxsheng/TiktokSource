package X;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.subjects.BehaviorSubject;

/* renamed from: X.0sUQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1633070sUQ<T> implements Disposable, InterfaceC1633090sUS<Object> {
    public final Observer<? super T> a;
    public final BehaviorSubject<T> b;
    public boolean c;
    public boolean d;
    public C1633050sUO<Object> e;
    public boolean f;
    public volatile boolean g;
    public long h;

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.g;
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        if (!this.g) {
            this.g = true;
            this.b.remove(this);
        }
    }

    public final void LIZ() {
        C1633050sUO<Object> c1633050sUO;
        while (!this.g) {
            synchronized (this) {
                c1633050sUO = this.e;
                if (c1633050sUO == null) {
                    this.d = false;
                    return;
                }
                this.e = null;
            }
            c1633050sUO.LIZJ(this);
        }
    }

    @Override // X.InterfaceC1633090sUS, io.reactivex.functions.Predicate
    public final boolean test(Object obj) {
        if (!this.g && !NotificationLite.accept(obj, this.a)) {
            return false;
        }
        return true;
    }

    public C1633070sUQ(Observer<? super T> observer, BehaviorSubject<T> behaviorSubject) {
        this.a = observer;
        this.b = behaviorSubject;
    }

    public final void LIZIZ(long j, Object obj) {
        if (this.g) {
            return;
        }
        if (!this.f) {
            synchronized (this) {
                if (this.g) {
                    return;
                }
                if (this.h == j) {
                    return;
                }
                if (this.d) {
                    C1633050sUO<Object> c1633050sUO = this.e;
                    if (c1633050sUO == null) {
                        c1633050sUO = new C1633050sUO<>();
                        this.e = c1633050sUO;
                    }
                    c1633050sUO.LIZIZ(obj);
                    return;
                }
                this.c = true;
                this.f = true;
            }
        }
        test(obj);
    }
}
