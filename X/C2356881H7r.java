package X;

import rx.Subscriber;

/* renamed from: X.1H7r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356881H7r<T> implements InterfaceC2356021H4j<T, T> {
    public final Long a;
    public final C1H48 b;
    public final C1H86 c;

    public C2356881H7r() {
        this.c = C2356911H7u.LIZ;
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        C2356891H7s c2356891H7s = new C2356891H7s(subscriber, this.a, this.b, this.c);
        subscriber.add(c2356891H7s);
        subscriber.setProducer(c2356891H7s.e);
        return c2356891H7s;
    }

    public C2356881H7r(long j, C1H48 c1h48, C1H86 c1h86) {
        if (j > 0) {
            if (c1h86 != null) {
                this.a = Long.valueOf(j);
                this.b = c1h48;
                this.c = c1h86;
                return;
            }
            throw new NullPointerException("The BackpressureOverflow strategy must not be null");
        }
        throw new IllegalArgumentException("Buffer capacity must be > 0");
    }
}
