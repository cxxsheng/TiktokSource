package X;

import rx.Notification;
import rx.Subscriber;

/* renamed from: X.1H7y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356951H7y {
    public static final C1H72<Object> LIZ = new InterfaceC2356021H4j<Notification<T>, T>() { // from class: X.1H72
        @Override // X.InterfaceC2214731BfQ
        public final Object call(Object obj) {
            Subscriber subscriber = (Subscriber) obj;
            final C1H70 c1h70 = new C1H70(subscriber);
            subscriber.add(c1h70);
            subscriber.setProducer(new InterfaceC2355971H4e() { // from class: X.1H7F
                @Override // X.InterfaceC2355971H4e
                public final void request(long j) {
                    if (j > 0) {
                        C1H70 c1h702 = c1h70;
                        C2355771H3k.LIZIZ(c1h702.c, j);
                        c1h702.request(j);
                        c1h702.LIZ();
                    }
                }
            });
            return c1h70;
        }
    };
}
