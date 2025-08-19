package X;

import rx.Observable;
import rx.Subscriber;

/* renamed from: X.1H5u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356391H5u<T> implements InterfaceC2356021H4j<T, T> {
    public final InterfaceC2214731BfQ<? super Throwable, ? extends Observable<? extends T>> a;

    public C2356391H5u(InterfaceC2214731BfQ<? super Throwable, ? extends Observable<? extends T>> interfaceC2214731BfQ) {
        this.a = interfaceC2214731BfQ;
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        C2356591H6o c2356591H6o = new C2356591H6o();
        C2357211H8y c2357211H8y = new C2357211H8y();
        C2356451H6a c2356451H6a = new C2356451H6a(this, subscriber, c2356591H6o, c2357211H8y);
        c2357211H8y.LIZ(c2356451H6a);
        subscriber.add(c2357211H8y);
        subscriber.setProducer(c2356591H6o);
        return c2356451H6a;
    }
}
