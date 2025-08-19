package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import rx.Observable;
import rx.Subscriber;
import rx.subjects.UnicastSubject;

/* JADX INFO: Add missing generic type declarations: [T] */
/* renamed from: X.1H9f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357281H9f<T> extends Subscriber<T> {
    public final Subscriber<? super Observable<T>> a;
    public final C1HAL b;
    public final Object c;
    public final List<C2357321H9j<T>> d;
    public boolean e;
    public final /* synthetic */ C2357271H9e f;

    @Override // rx.Subscriber
    public final void onStart() {
        request(Long.MAX_VALUE);
    }

    public final void LIZ() {
        UnicastSubject unicastSubjectLIZ = UnicastSubject.LIZ();
        final C2357321H9j c2357321H9j = new C2357321H9j(unicastSubjectLIZ, unicastSubjectLIZ);
        synchronized (this.c) {
            if (this.e) {
                return;
            }
            ((LinkedList) this.d).add(c2357321H9j);
            try {
                this.a.onNext(unicastSubjectLIZ);
                C1HAL c1hal = this.b;
                C1H48 c1h48 = new C1H48() { // from class: X.1H9h
                    @Override // X.C1H48
                    public final void call() {
                        boolean z;
                        C2357281H9f c2357281H9f = this.b;
                        C2357321H9j c2357321H9j2 = c2357321H9j;
                        synchronized (c2357281H9f.c) {
                            if (c2357281H9f.e) {
                                return;
                            }
                            Iterator it = c2357281H9f.d.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((C2357321H9j) it.next()) == c2357321H9j2) {
                                        it.remove();
                                        z = true;
                                        break;
                                    }
                                } else {
                                    z = false;
                                    break;
                                }
                            }
                            if (z) {
                                c2357321H9j2.LIZ.onCompleted();
                            }
                        }
                    }
                };
                C2357271H9e c2357271H9e = this.f;
                c1hal.LIZJ(c1h48, c2357271H9e.a, c2357271H9e.c);
            } catch (Throwable th) {
                onError(th);
            }
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        synchronized (this.c) {
            if (this.e) {
                return;
            }
            this.e = true;
            ArrayList arrayList = new ArrayList(this.d);
            ((LinkedList) this.d).clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C2357321H9j) it.next()).LIZ.onCompleted();
            }
            this.a.onCompleted();
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) throws Throwable {
        synchronized (this.c) {
            if (this.e) {
                return;
            }
            this.e = true;
            ArrayList arrayList = new ArrayList(this.d);
            ((LinkedList) this.d).clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C2357321H9j) it.next()).LIZ.onError(th);
            }
            this.a.onError(th);
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) throws Throwable {
        synchronized (this.c) {
            if (this.e) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.d);
            Iterator<C2357321H9j<T>> it = this.d.iterator();
            while (it.hasNext()) {
                C2357321H9j<T> next = it.next();
                int i = next.LIZIZ + 1;
                next.LIZIZ = i;
                if (i == this.f.e) {
                    it.remove();
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C2357321H9j c2357321H9j = (C2357321H9j) it2.next();
                c2357321H9j.LIZ.onNext(t2);
                if (c2357321H9j.LIZIZ == this.f.e) {
                    c2357321H9j.LIZ.onCompleted();
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2357281H9f(C2357271H9e c2357271H9e, Subscriber<? super Observable<T>> subscriber, C1HAL c1hal) {
        super(subscriber);
        this.f = c2357271H9e;
        this.a = subscriber;
        this.b = c1hal;
        this.c = new Object();
        this.d = new LinkedList();
    }
}
