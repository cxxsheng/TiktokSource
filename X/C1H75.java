package X;

import rx.Notification;
import rx.Subscriber;

/* renamed from: X.1H75, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H75 implements InterfaceC2356021H4j<Notification<?>, Notification<?>> {
    public final /* synthetic */ C2356311H5m a;

    public C1H75(C2356311H5m c2356311H5m) {
        this.a = c2356311H5m;
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        final Subscriber subscriber = (Subscriber) obj;
        return new Subscriber<Notification<?>>(subscriber) { // from class: X.1H6z
            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onCompleted() {
                subscriber.onCompleted();
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onError(Throwable th) {
                subscriber.onError(th);
            }

            @Override // rx.Subscriber
            public final void setProducer(InterfaceC2355971H4e interfaceC2355971H4e) {
                interfaceC2355971H4e.request(Long.MAX_VALUE);
            }

            @Override // rx.Subscriber, X.InterfaceC2355561H2p
            public final void onNext(Object obj2) {
                Notification notification = (Notification) obj2;
                Notification.Kind kind = notification.LIZ;
                if (kind == Notification.Kind.OnCompleted && this.b.a.c) {
                    subscriber.onCompleted();
                } else if (kind == Notification.Kind.OnError && this.b.a.d) {
                    subscriber.onError(notification.LIZIZ);
                } else {
                    subscriber.onNext(notification);
                }
            }
        };
    }
}
