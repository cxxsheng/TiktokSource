package X;

import com.bytedance.memoryx.StringBuilderCache;
import rx.Subscriber;

/* renamed from: X.1H96, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H96<T> implements InterfaceC2356021H4j<T, T> {
    public final int a;

    public C1H96(int i) {
        if (i >= 0) {
            this.a = i;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("limit >= 0 required but it was ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC2214731BfQ
    public final Object call(Object obj) {
        Subscriber subscriber = (Subscriber) obj;
        C1H97 c1h97 = new C1H97(this, subscriber);
        if (this.a == 0) {
            subscriber.onCompleted();
            c1h97.unsubscribe();
        }
        subscriber.add(c1h97);
        return c1h97;
    }
}
