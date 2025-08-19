package X;

import rx.Subscriber;
import rx.exceptions.Exceptions;
import rx.internal.util.UtilityFunctions;

/* renamed from: X.1H3p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2355821H3p<T, U> implements InterfaceC2356021H4j<T, T>, InterfaceC1358280lLD<U, U, Boolean> {
    public final InterfaceC2214731BfQ<? super T, ? extends U> a;
    public final InterfaceC1358280lLD<? super U, ? super U, Boolean> b;

    public C2355821H3p(InterfaceC2214731BfQ<? super T, ? extends U> interfaceC2214731BfQ) {
        this.a = interfaceC2214731BfQ;
        this.b = this;
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        return new Subscriber<Object>(subscriber) { // from class: X.1H3q
            public Object a;
            public boolean b;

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
                try {
                    Object objCall = this.d.a.call(obj2);
                    Object obj3 = this.a;
                    this.a = objCall;
                    if (this.b) {
                        try {
                            if (!this.d.b.call(obj3, objCall).booleanValue()) {
                                subscriber.onNext(obj2);
                                return;
                            } else {
                                request(1L);
                                return;
                            }
                        } catch (Throwable th) {
                            Exceptions.throwOrReport(th, subscriber, objCall);
                            return;
                        }
                    }
                    this.b = true;
                    subscriber.onNext(obj2);
                } catch (Throwable th2) {
                    Exceptions.throwOrReport(th2, subscriber, obj2);
                }
            }
        };
    }

    public C2355821H3p(InterfaceC1358280lLD<? super U, ? super U, Boolean> interfaceC1358280lLD) {
        this.a = UtilityFunctions.LIZ();
        this.b = interfaceC1358280lLD;
    }

    @Override // X.InterfaceC1358280lLD
    public final Boolean call(Object obj, Object obj2) {
        boolean z;
        if (obj == obj2 || (obj != null && obj.equals(obj2))) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
