package X;

import rx.Subscriber;
import rx.exceptions.Exceptions;

/* renamed from: X.1H9z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357481H9z<T> {
    public int LIZ;
    public T LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;

    public final void LIZIZ(C1H9I c1h9i, Subscriber subscriber) throws Throwable {
        synchronized (this) {
            if (this.LJ) {
                this.LIZLLL = true;
                return;
            }
            T t2 = this.LIZIZ;
            boolean z = this.LIZJ;
            this.LIZIZ = null;
            this.LIZJ = false;
            this.LJ = true;
            if (z) {
                try {
                    c1h9i.onNext(t2);
                } catch (Throwable th) {
                    Exceptions.throwOrReport(th, subscriber, t2);
                    return;
                }
            }
            c1h9i.onCompleted();
        }
    }

    public final void LIZ(int i, C1H9I c1h9i, Subscriber subscriber) throws Throwable {
        synchronized (this) {
            if (!this.LJ && this.LIZJ && i == this.LIZ) {
                T t2 = this.LIZIZ;
                this.LIZIZ = null;
                this.LIZJ = false;
                this.LJ = true;
                try {
                    c1h9i.onNext(t2);
                    synchronized (this) {
                        if (!this.LIZLLL) {
                            this.LJ = false;
                        } else {
                            c1h9i.onCompleted();
                        }
                    }
                } catch (Throwable th) {
                    Exceptions.throwOrReport(th, subscriber, t2);
                }
            }
        }
    }
}
