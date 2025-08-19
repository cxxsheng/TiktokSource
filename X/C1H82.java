package X;

import com.bytedance.memoryx.StringBuilderCache;
import rx.Notification;
import rx.Subscriber;

/* renamed from: X.1H82, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H82 {
    public static final C1H73<Object> LIZ = new InterfaceC2356021H4j<T, Notification<T>>() { // from class: X.1H73
        @Override // X.InterfaceC2214731BfQ
        public final Object call(Object obj) {
            final Subscriber subscriber = (Subscriber) obj;
            return new Subscriber<Notification<Object>>(subscriber) { // from class: X.1H71
                public boolean a;

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onCompleted() {
                    if (!this.a) {
                        this.a = true;
                        subscriber.onCompleted();
                    }
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onError(Throwable th) {
                    if (!this.a) {
                        this.a = true;
                        subscriber.onError(th);
                    }
                }

                @Override // rx.Subscriber, X.InterfaceC2355561H2p
                public final void onNext(Object obj2) {
                    Notification notification = (Notification) obj2;
                    int i = C1H74.LIZ[notification.LIZ.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Unsupported notification type: ");
                                sb.append(notification);
                                onError(new IllegalArgumentException(StringBuilderCache.release(sb)));
                                return;
                            }
                            onCompleted();
                            return;
                        }
                        onError(notification.LIZIZ);
                        return;
                    }
                    if (this.a) {
                        return;
                    }
                    subscriber.onNext(notification.LIZJ);
                }
            };
        }
    };
}
