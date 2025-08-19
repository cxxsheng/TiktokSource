package X;

import com.bytedance.memoryx.StringBuilderCache;
import rx.internal.operators.OnSubscribeDetach;

/* renamed from: X.1H90, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H90<T> implements InterfaceC2355971H4e, InterfaceC2356081H4p {
    public final C1H91<T> a;

    @Override // X.InterfaceC2356081H4p
    public final boolean isUnsubscribed() {
        return this.a.isUnsubscribed();
    }

    @Override // X.InterfaceC2356081H4p
    public final void unsubscribe() {
        C1H91<T> c1h91 = this.a;
        c1h91.b.lazySet(OnSubscribeDetach.TerminatedProducer.INSTANCE);
        c1h91.a.lazySet(null);
        c1h91.unsubscribe();
    }

    public C1H90(C1H91<T> c1h91) {
        this.a = c1h91;
    }

    @Override // X.InterfaceC2355971H4e
    public final void request(long j) {
        C1H91<T> c1h91 = this.a;
        if (j >= 0) {
            InterfaceC2355971H4e interfaceC2355971H4e = c1h91.b.get();
            if (interfaceC2355971H4e != null) {
                interfaceC2355971H4e.request(j);
                return;
            }
            C2355771H3k.LIZIZ(c1h91.c, j);
            InterfaceC2355971H4e interfaceC2355971H4e2 = c1h91.b.get();
            if (interfaceC2355971H4e2 == null || interfaceC2355971H4e2 == OnSubscribeDetach.TerminatedProducer.INSTANCE) {
                return;
            }
            interfaceC2355971H4e2.request(c1h91.c.getAndSet(0L));
            return;
        }
        c1h91.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("n >= 0 required but it was ");
        sb.append(j);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
