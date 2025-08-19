package X;

import java.util.ArrayList;
import java.util.List;
import rx.Subscriber;
import rx.exceptions.Exceptions;

/* JADX INFO: Add missing generic type declarations: [T] */
/* renamed from: X.1HAD, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HAD<T> extends Subscriber<T> {
    public final Subscriber<? super List<T>> a;
    public final C1HAL b;
    public List<T> c = new ArrayList();
    public boolean d;
    public final /* synthetic */ C1HA9 e;

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        try {
            this.b.unsubscribe();
            synchronized (this) {
                if (this.d) {
                    return;
                }
                this.d = true;
                List<T> list = this.c;
                this.c = null;
                this.a.onNext(list);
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
            this.c = null;
            this.a.onError(th);
            unsubscribe();
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        List<T> list;
        synchronized (this) {
            if (this.d) {
                return;
            }
            this.c.add(t2);
            if (this.c.size() == this.e.d) {
                list = this.c;
                this.c = new ArrayList();
            } else {
                list = null;
            }
            if (list != null) {
                this.a.onNext(list);
            }
        }
    }

    public C1HAD(C1HA9 c1ha9, C1H9I c1h9i, C1HAL c1hal) {
        this.e = c1ha9;
        this.a = c1h9i;
        this.b = c1hal;
    }
}
