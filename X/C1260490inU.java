package X;

import java.util.concurrent.TimeUnit;

/* renamed from: X.0inU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1260490inU {
    public final long LIZ;
    public final long LIZIZ;
    public final TimeUnit LIZJ;

    public C1260490inU(long j, TimeUnit timeUnit) {
        if (j > 0) {
            this.LIZ = Math.max(j, 1000L);
            this.LIZIZ = 0L;
            this.LIZJ = timeUnit == null ? TimeUnit.MILLISECONDS : timeUnit;
            return;
        }
        throw new IllegalArgumentException("Interval must be positive");
    }
}
