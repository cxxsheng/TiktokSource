package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import rx.Subscriber;
import rx.exceptions.Exceptions;

/* JADX INFO: Add missing generic type declarations: [T] */
/* renamed from: X.1HAA, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HAA<T> extends Subscriber<T> {
    public final Subscriber<? super List<T>> a;
    public final C1HAL b;
    public final List<List<T>> c = new LinkedList();
    public boolean d;
    public final /* synthetic */ C1HA9 e;

    public final void LIZ() {
        final ArrayList arrayList = new ArrayList();
        synchronized (this) {
            if (this.d) {
                return;
            }
            ((LinkedList) this.c).add(arrayList);
            C1HAL c1hal = this.b;
            C1H48 c1h48 = new C1H48() { // from class: X.1HAG
                @Override // X.C1H48
                public final void call() {
                    boolean z;
                    C1HAA c1haa = this.b;
                    List list = arrayList;
                    synchronized (c1haa) {
                        if (c1haa.d) {
                            return;
                        }
                        Iterator it = c1haa.c.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((List) it.next()) == list) {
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
                            try {
                                c1haa.a.onNext(list);
                            } catch (Throwable th) {
                                Exceptions.throwOrReport(th, c1haa);
                            }
                        }
                    }
                }
            };
            C1HA9 c1ha9 = this.e;
            c1hal.LIZJ(c1h48, c1ha9.a, c1ha9.c);
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        try {
            synchronized (this) {
                if (this.d) {
                    return;
                }
                this.d = true;
                LinkedList linkedList = new LinkedList(this.c);
                ((LinkedList) this.c).clear();
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    this.a.onNext((List) it.next());
                }
                this.a.onCompleted();
                unsubscribe();
            }
        } catch (Throwable th) {
            Exceptions.throwOrReport(th, this.a);
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        synchronized (this) {
            if (this.d) {
                return;
            }
            this.d = true;
            ((LinkedList) this.c).clear();
            this.a.onError(th);
            unsubscribe();
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        synchronized (this) {
            if (this.d) {
                return;
            }
            Iterator<List<T>> it = this.c.iterator();
            LinkedList linkedList = null;
            while (it.hasNext()) {
                List<T> next = it.next();
                next.add(t2);
                if (next.size() == this.e.d) {
                    it.remove();
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                    }
                    linkedList.add(next);
                }
            }
            if (linkedList != null) {
                Iterator it2 = linkedList.iterator();
                while (it2.hasNext()) {
                    this.a.onNext(it2.next());
                }
            }
        }
    }

    public C1HAA(C1HA9 c1ha9, C1H9I c1h9i, C1HAL c1hal) {
        this.e = c1ha9;
        this.a = c1h9i;
        this.b = c1hal;
    }
}
