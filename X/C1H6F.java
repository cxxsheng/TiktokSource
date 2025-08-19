package X;

import com.bytedance.memoryx.StringBuilderCache;
import rx.Observable;
import rx.Subscriber;

/* renamed from: X.1H6F, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H6F<T> implements InterfaceC2356021H4j<T, Observable<? extends T>> {
    public final boolean a;

    public C1H6F(boolean z) {
        this.a = z;
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        final C1H6C c1h6c = new C1H6C(subscriber, this.a);
        subscriber.add(c1h6c);
        c1h6c.a.add(c1h6c.b);
        c1h6c.a.add(new C1H9X(new C1H48() { // from class: X.1H7t
            @Override // X.C1H48
            public final void call() {
                C1H6C c1h6c2 = c1h6c;
                synchronized (c1h6c2) {
                    c1h6c2.i = null;
                }
            }
        }));
        c1h6c.a.setProducer(new InterfaceC2355971H4e() { // from class: X.1H6I
            @Override // X.InterfaceC2355971H4e
            public final void request(long j) {
                InterfaceC2355971H4e interfaceC2355971H4e;
                if (j > 0) {
                    C1H6C c1h6c2 = c1h6c;
                    synchronized (c1h6c2) {
                        interfaceC2355971H4e = c1h6c2.i;
                        c1h6c2.h = C2355771H3k.LIZ(c1h6c2.h, j);
                    }
                    if (interfaceC2355971H4e != null) {
                        interfaceC2355971H4e.request(j);
                    }
                    c1h6c2.LIZIZ();
                    return;
                }
                if (j < 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("n >= 0 expected but it was ");
                    sb.append(j);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            }
        });
        return c1h6c;
    }
}
