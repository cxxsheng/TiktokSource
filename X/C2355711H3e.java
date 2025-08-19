package X;

import com.bytedance.memoryx.StringBuilderCache;
import rx.Observable;
import rx.Subscriber;

/* renamed from: X.1H3e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2355711H3e<T, R> implements Observable.OnSubscribe<R> {
    public final Observable<? extends T> a;
    public final InterfaceC2214731BfQ<? super T, ? extends Iterable<? extends R>> b;
    public final int c;

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        final C1H5Y c1h5y = new C1H5Y(subscriber, this.b, this.c);
        subscriber.add(c1h5y);
        subscriber.setProducer(new InterfaceC2355971H4e() { // from class: X.1H3f
            @Override // X.InterfaceC2355971H4e
            public final void request(long j) throws Throwable {
                C1H5Y c1h5y2 = c1h5y;
                if (j > 0) {
                    C2355771H3k.LIZIZ(c1h5y2.f, j);
                    c1h5y2.LIZIZ();
                    return;
                }
                c1h5y2.getClass();
                if (j >= 0) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("n >= 0 required but it was ");
                sb.append(j);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        });
        this.a.unsafeSubscribe(c1h5y);
    }

    public C2355711H3e(Observable<? extends T> observable, InterfaceC2214731BfQ<? super T, ? extends Iterable<? extends R>> interfaceC2214731BfQ, int i) {
        this.a = observable;
        this.b = interfaceC2214731BfQ;
        this.c = i;
    }
}
