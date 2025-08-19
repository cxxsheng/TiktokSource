package X;

import java.util.concurrent.atomic.AtomicInteger;
import rx.Observable;
import rx.Subscriber;
import rx.subjects.UnicastSubject;

/* renamed from: X.1H5O, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H5O<T> extends Subscriber<T> implements C1H48 {
    public final Subscriber<? super Observable<T>> a;
    public final int b;
    public final AtomicInteger c = new AtomicInteger(1);
    public final C1H9X d;
    public int e;
    public UnicastSubject f;

    @Override // X.C1H48
    public final void call() {
        if (this.c.decrementAndGet() == 0) {
            unsubscribe();
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        UnicastSubject unicastSubject = this.f;
        if (unicastSubject != null) {
            this.f = null;
            unicastSubject.onCompleted();
        }
        this.a.onCompleted();
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        UnicastSubject unicastSubject = this.f;
        if (unicastSubject != null) {
            this.f = null;
            unicastSubject.onError(th);
        }
        this.a.onError(th);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        int i = this.e;
        UnicastSubject unicastSubjectLIZIZ = this.f;
        if (i == 0) {
            this.c.getAndIncrement();
            unicastSubjectLIZIZ = UnicastSubject.LIZIZ(this.b, this);
            this.f = unicastSubjectLIZIZ;
            this.a.onNext(unicastSubjectLIZIZ);
        }
        int i2 = i + 1;
        unicastSubjectLIZIZ.onNext(t2);
        if (i2 == this.b) {
            this.e = 0;
            this.f = null;
            unicastSubjectLIZIZ.onCompleted();
            return;
        }
        this.e = i2;
    }

    public C1H5O(Subscriber<? super Observable<T>> subscriber, int i) {
        this.a = subscriber;
        this.b = i;
        C1H9X c1h9x = new C1H9X(this);
        this.d = c1h9x;
        add(c1h9x);
        request(0L);
    }
}
