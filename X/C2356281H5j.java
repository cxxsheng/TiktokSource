package X;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import rx.Subscriber;
import rx.exceptions.Exceptions;

/* JADX INFO: Add missing generic type declarations: [T] */
/* renamed from: X.1H5j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356281H5j<T> extends Subscriber<T> {
    public final Subscriber<? super List<T>> a;
    public final List<List<T>> b = new LinkedList();
    public boolean c;
    public final C2356191H5a d;
    public final /* synthetic */ C2356261H5h e;

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        try {
            synchronized (this) {
                if (this.c) {
                    return;
                }
                this.c = true;
                LinkedList linkedList = new LinkedList(this.b);
                ((LinkedList) this.b).clear();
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
            if (this.c) {
                return;
            }
            this.c = true;
            ((LinkedList) this.b).clear();
            this.a.onError(th);
            unsubscribe();
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        synchronized (this) {
            Iterator<List<T>> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().add(t2);
            }
        }
    }

    public final void LIZ(List<T> list) {
        boolean z;
        synchronized (this) {
            if (this.c) {
                return;
            }
            Iterator<List<T>> it = this.b.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (it.next() == list) {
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
                this.a.onNext(list);
            }
        }
    }

    public C2356281H5j(C2356261H5h c2356261H5h, C1H9I c1h9i) {
        this.e = c2356261H5h;
        this.a = c1h9i;
        C2356191H5a c2356191H5a = new C2356191H5a();
        this.d = c2356191H5a;
        add(c2356191H5a);
    }
}
