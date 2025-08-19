package X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0wRg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1785130wRg implements InterfaceC1785180wRl {
    public final AtomicInteger LIZ = new AtomicInteger(0);

    @Override // X.InterfaceC1785180wRl
    public final int addRef() {
        return this.LIZ.getAndIncrement();
    }

    @Override // X.InterfaceC1785180wRl
    public final int decRef() {
        return this.LIZ.getAndDecrement();
    }
}
