package X;

import rx.Subscriber;
import rx.exceptions.Exceptions;

/* renamed from: X.1H3h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2355741H3h<T> implements InterfaceC2356021H4j<T, T> {
    public final InterfaceC1358280lLD<? super T, ? super Integer, Boolean> a;

    public C2355741H3h(final InterfaceC2214731BfQ<? super T, Boolean> interfaceC2214731BfQ) {
        this.a = new InterfaceC1358280lLD<T, Integer, Boolean>() { // from class: X.1H3i
            /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Boolean, java.lang.Object] */
            @Override // X.InterfaceC1358280lLD
            public final Boolean call(Object obj, Integer num) {
                return interfaceC2214731BfQ.call(obj);
            }
        };
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        Subscriber<Object> subscriber2 = new Subscriber<Object>(subscriber) { // from class: X.1H3g
            public int a;
            public boolean b;

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                if (!this.b) {
                    subscriber.onCompleted();
                }
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                if (!this.b) {
                    subscriber.onError(th);
                }
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(Object obj2) throws Throwable {
                try {
                    InterfaceC1358280lLD<? super T, ? super Integer, Boolean> interfaceC1358280lLD = this.d.a;
                    int i = this.a;
                    this.a = i + 1;
                    if (interfaceC1358280lLD.call(obj2, Integer.valueOf(i)).booleanValue()) {
                        subscriber.onNext(obj2);
                        return;
                    }
                    this.b = true;
                    subscriber.onCompleted();
                    unsubscribe();
                } catch (Throwable th) {
                    this.b = true;
                    Exceptions.throwOrReport(th, subscriber, obj2);
                    unsubscribe();
                }
            }
        };
        subscriber.add(subscriber2);
        return subscriber2;
    }
}
