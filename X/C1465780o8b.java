package X;

import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.0o8b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1465780o8b {
    public final long LIZ;
    public final AtomicLong LIZIZ;

    public C1465780o8b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZ = jCurrentTimeMillis;
        this.LIZIZ = new AtomicLong(jCurrentTimeMillis + 1);
    }
}
