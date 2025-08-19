package X;

import rx.Observable;
import rx.Subscriber;

/* renamed from: X.1H3U, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H3U implements Observable.OnSubscribe<Object> {
    public final /* synthetic */ Observable a;

    public C1H3U(Observable observable) {
        this.a = observable;
    }

    @Override // rx.Observable.OnSubscribe, X.C1H4I
    public final void call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        this.a.unsafeSubscribe(new Subscriber<Object>(subscriber) { // from class: X.1H2r
            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                subscriber.onCompleted();
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                subscriber.onError(th);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(Object obj2) {
                subscriber.onNext(obj2);
            }
        });
    }
}
