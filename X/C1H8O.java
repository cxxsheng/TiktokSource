package X;

import java.util.Queue;
import rx.Subscriber;
import rx.internal.operators.NotificationLite;

/* renamed from: X.1H8O, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H8O<T> extends Subscriber<T> {
    public final C1H8P<?, T> a;
    public final Queue<Object> b;
    public volatile boolean c;
    public Throwable d;

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onCompleted() {
        this.c = true;
        this.a.LIZIZ();
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        this.d = th;
        this.c = true;
        this.a.LIZIZ();
    }

    @Override // rx.Subscriber, X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        Queue<Object> queue = this.b;
        if (t2 == null) {
            t2 = (T) NotificationLite.LIZIZ;
        }
        queue.offer(t2);
        this.a.LIZIZ();
    }

    public C1H8O(C1H8P<?, T> c1h8p, int i) {
        Queue<Object> c1634330sWS;
        this.a = c1h8p;
        if (C2357711HAw.LIZIZ()) {
            c1634330sWS = new C1HB3<>(i);
        } else {
            c1634330sWS = new C1634330sWS<>(i);
        }
        this.b = c1634330sWS;
        request(i);
    }
}
