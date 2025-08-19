package X;

import rx.Observable;
import rx.Subscriber;
import rx.functions.Func0;

/* renamed from: X.1H8N, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H8N<T, U> implements InterfaceC2356021H4j<Observable<T>, T> {
    public static final Object b = new Object();
    public final Func0<? extends Observable<? extends U>> a;

    public C1H8N(Func0<? extends Observable<? extends U>> func0) {
        this.a = func0;
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        C1H8K c1h8k = new C1H8K(subscriber, this.a);
        subscriber.add(c1h8k);
        c1h8k.LIZLLL();
        return c1h8k;
    }
}
