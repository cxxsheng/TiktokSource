package X;

import java.util.Iterator;
import rx.Subscriber;
import rx.exceptions.Exceptions;

/* renamed from: X.1H3b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2355681H3b<T1, T2, R> implements InterfaceC2356021H4j<R, T1> {
    public final Iterable<? extends T2> a;
    public final InterfaceC1358280lLD<? super T1, ? super T2, ? extends R> b;

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        final Iterator<? extends T2> it = this.a.iterator();
        try {
            if (!it.hasNext()) {
                subscriber.onCompleted();
                return new C1H33(C2355671H3a.LIZ);
            }
            return new Subscriber<Object>(subscriber) { // from class: X.1H3c
                public boolean a;

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onCompleted() {
                    if (this.a) {
                        return;
                    }
                    this.a = true;
                    subscriber.onCompleted();
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onError(Throwable th) throws Throwable {
                    if (this.a) {
                        Exceptions.throwIfFatal(th);
                    } else {
                        this.a = true;
                        subscriber.onError(th);
                    }
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onNext(Object obj2) {
                    if (this.a) {
                        return;
                    }
                    try {
                        subscriber.onNext(this.d.b.call(obj2, it.next()));
                        if (!it.hasNext()) {
                            onCompleted();
                        }
                    } catch (Throwable th) {
                        Exceptions.throwOrReport(th, this);
                    }
                }
            };
        } catch (Throwable th) {
            Exceptions.throwOrReport(th, subscriber);
            return new C1H33(C2355671H3a.LIZ);
        }
    }

    public C2355681H3b(Iterable<? extends T2> iterable, InterfaceC1358280lLD<? super T1, ? super T2, ? extends R> interfaceC1358280lLD) {
        this.a = iterable;
        this.b = interfaceC1358280lLD;
    }
}
