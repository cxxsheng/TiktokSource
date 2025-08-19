package X;

import com.bytedance.memoryx.StringBuilderCache;
import rx.Subscriber;

/* renamed from: X.1H6K, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H6K<T> implements InterfaceC2356021H4j<T, T> {
    public final int a;

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        return new Subscriber<Object>(subscriber) { // from class: X.1H6L
            public int a;

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                subscriber.onCompleted();
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                subscriber.onError(th);
            }

            @Override // rx.Subscriber
            public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
                subscriber.setProducer(interfaceC2355971H4e);
                interfaceC2355971H4e.request(this.c.a);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(Object obj2) {
                int i = this.a;
                if (i >= this.c.a) {
                    subscriber.onNext(obj2);
                } else {
                    this.a = i + 1;
                }
            }
        };
    }

    public C1H6K(int i) {
        if (i >= 0) {
            this.a = i;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("n >= 0 required but it was ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
