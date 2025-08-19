package X;

import com.bytedance.memoryx.StringBuilderCache;
import rx.Observable;
import rx.Subscriber;

/* renamed from: X.1H7c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356731H7c<T, R> implements Observable.OnSubscribe<R> {
    public final Observable<? extends T> a;
    public final InterfaceC2214731BfQ<? super T, ? extends Observable<? extends R>> b;
    public final int c;

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) {
        Subscriber c1h9i;
        Subscriber subscriber = (Subscriber) obj;
        if (this.c == 0) {
            c1h9i = new C1H9I(subscriber, true);
        } else {
            c1h9i = subscriber;
        }
        final C2356711H7a c2356711H7a = new C2356711H7a(this.c, c1h9i, this.b);
        subscriber.add(c2356711H7a);
        subscriber.add(c2356711H7a.h);
        subscriber.setProducer(new InterfaceC2355971H4e() { // from class: X.1H7f
            @Override // X.InterfaceC2355971H4e
            public final void request(long j) {
                C2356711H7a c2356711H7a2 = c2356711H7a;
                if (j > 0) {
                    c2356711H7a2.d.request(j);
                    return;
                }
                c2356711H7a2.getClass();
                if (j >= 0) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("n >= 0 required but it was ");
                sb.append(j);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        });
        if (!subscriber.isUnsubscribed()) {
            this.a.unsafeSubscribe(c2356711H7a);
        }
    }

    public C2356731H7c(Observable observable, InterfaceC2214731BfQ interfaceC2214731BfQ, int i) {
        this.a = observable;
        this.b = interfaceC2214731BfQ;
        this.c = i;
    }
}
