package X;

import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1H8u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357171H8u implements C1H48 {
    public final /* synthetic */ C1H8H a;

    @Override // X.C1H48
    public final void call() {
        this.a.d.getAndSet(C1H8H.i);
        C1H8H c1h8h = this.a;
        AtomicReference<C1H8H<T>> atomicReference = c1h8h.b;
        while (!atomicReference.compareAndSet(c1h8h, null) && atomicReference.get() == c1h8h) {
        }
    }

    public C2357171H8u(C1H8H c1h8h) {
        this.a = c1h8h;
    }
}
