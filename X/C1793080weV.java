package X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0weV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1793080weV {
    public final AtomicInteger LIZ;

    public final int LIZ() {
        return this.LIZ.decrementAndGet();
    }

    public final int LIZIZ() {
        return this.LIZ.get();
    }

    public final int LIZJ() {
        return this.LIZ.incrementAndGet();
    }

    public final void LIZLLL(int i) {
        this.LIZ.set(i);
    }

    public C1793080weV(int i) {
        this.LIZ = new AtomicInteger(i);
    }
}
