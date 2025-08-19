package X;

import rx.Observable;
import rx.Subscriber;

/* renamed from: X.1H5w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356411H5w<T, U> implements InterfaceC2356021H4j<T, T> {
    public final InterfaceC2214731BfQ<? super T, ? extends Observable<U>> a;

    public C2356411H5w(InterfaceC2214731BfQ<? super T, ? extends Observable<U>> interfaceC2214731BfQ) {
        this.a = interfaceC2214731BfQ;
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        C1H9I c1h9i = new C1H9I(subscriber, true);
        C2357211H8y c2357211H8y = new C2357211H8y();
        subscriber.add(c2357211H8y);
        return new C2357461H9x(this, subscriber, c1h9i, c2357211H8y);
    }
}
