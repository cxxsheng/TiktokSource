package X;

import android.os.SystemClock;

/* renamed from: X.0qfw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1563330qfw {
    public final long LIZ;
    public long LIZIZ;

    public final long LIZIZ() {
        return SystemClock.uptimeMillis() - this.LIZ;
    }

    public C1563330qfw() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.LIZ = jUptimeMillis;
        this.LIZIZ = jUptimeMillis;
    }

    public final long LIZ() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = jUptimeMillis - this.LIZIZ;
        this.LIZIZ = jUptimeMillis;
        return j;
    }
}
