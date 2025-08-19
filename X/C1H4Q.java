package X;

import rx.Subscriber;
import rx.exceptions.Exceptions;

/* renamed from: X.1H4Q, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H4Q<T> implements InterfaceC2356021H4j<T, T> {
    public final InterfaceC1358280lLD<? super T, Integer, Boolean> a;

    public C1H4Q(C1H4R c1h4r) {
        this.a = c1h4r;
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        return new Subscriber<Object>(subscriber) { // from class: X.1H4P
            public boolean a = true;
            public int b;

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                subscriber.onCompleted();
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                subscriber.onError(th);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(Object obj2) throws Throwable {
                if (!this.a) {
                    subscriber.onNext(obj2);
                    return;
                }
                try {
                    InterfaceC1358280lLD<? super T, Integer, Boolean> interfaceC1358280lLD = this.d.a;
                    int i = this.b;
                    this.b = i + 1;
                    if (!interfaceC1358280lLD.call(obj2, Integer.valueOf(i)).booleanValue()) {
                        this.a = false;
                        subscriber.onNext(obj2);
                    } else {
                        request(1L);
                    }
                } catch (Throwable th) {
                    Exceptions.throwOrReport(th, subscriber, obj2);
                }
            }
        };
    }
}
