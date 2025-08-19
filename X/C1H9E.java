package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import rx.Observable;
import rx.Subscriber;

/* JADX INFO: Add missing generic type declarations: [T] */
/* renamed from: X.1H9E, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H9E<T> extends Subscriber<T> {
    public final C1H9I a;
    public final C2356191H5a b;
    public final Object c = new Object();
    public final List<C1H9J<T>> d = new LinkedList();
    public boolean e;
    public final /* synthetic */ C2357051H8i f;

    @Override // rx.Subscriber
    public final void onStart() {
        request(Long.MAX_VALUE);
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() throws Throwable {
        try {
            synchronized (this.c) {
                if (!this.e) {
                    this.e = true;
                    ArrayList arrayList = new ArrayList(this.d);
                    ((LinkedList) this.d).clear();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((C1H9J) it.next()).LIZ.onCompleted();
                    }
                    this.a.onCompleted();
                }
            }
        } finally {
            this.b.unsubscribe();
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) throws Throwable {
        synchronized (this.c) {
            if (this.e) {
                return;
            }
            Iterator it = new ArrayList(this.d).iterator();
            while (it.hasNext()) {
                ((C1H9J) it.next()).LIZ.onNext(t2);
            }
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) throws Throwable {
        try {
            synchronized (this.c) {
                if (!this.e) {
                    this.e = true;
                    ArrayList arrayList = new ArrayList(this.d);
                    ((LinkedList) this.d).clear();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((C1H9J) it.next()).LIZ.onError(th);
                    }
                    this.a.onError(th);
                }
            }
        } finally {
            this.b.unsubscribe();
        }
    }

    public C1H9E(C2357051H8i c2357051H8i, Subscriber<? super Observable<T>> subscriber, C2356191H5a c2356191H5a) {
        this.f = c2357051H8i;
        this.a = new C1H9I(subscriber, true);
        this.b = c2356191H5a;
    }
}
