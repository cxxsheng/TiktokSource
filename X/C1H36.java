package X;

import java.util.ArrayList;
import java.util.List;
import rx.Subscriber;
import rx.exceptions.Exceptions;

/* JADX INFO: Add missing generic type declarations: [T] */
/* renamed from: X.1H36, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H36<T> extends Subscriber<T> {
    public final Subscriber<? super List<T>> a;
    public List<T> b;
    public boolean c;
    public final /* synthetic */ C1H3X d;

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        try {
            synchronized (this) {
                if (this.c) {
                    return;
                }
                this.c = true;
                List<T> list = this.b;
                this.b = null;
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
            if (this.c) {
                return;
            }
            this.c = true;
            this.b = null;
            this.a.onError(th);
            unsubscribe();
        }
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        synchronized (this) {
            if (this.c) {
                return;
            }
            this.b.add(t2);
        }
    }

    public C1H36(C1H3X c1h3x, C1H9I c1h9i) {
        this.d = c1h3x;
        this.a = c1h9i;
        this.b = new ArrayList(c1h3x.b);
    }
}
