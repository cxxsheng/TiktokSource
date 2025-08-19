package X;

import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1742, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1742 implements InterfaceC210114174b {
    public final InterfaceC20901816k1 LIZ;
    public long LIZIZ = 0;
    public Long LIZJ;

    @Override // X.InterfaceC210114174b
    public final long LIZ() {
        long jLongValue;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.LIZIZ;
        Long l = this.LIZJ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = jCurrentTimeMillis;
        }
        return j + (jCurrentTimeMillis - jLongValue);
    }

    public final void LIZIZ() {
        long jLongValue;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.LIZIZ;
        Long l = this.LIZJ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = jCurrentTimeMillis;
        }
        this.LIZIZ = j + RangesKt___RangesKt.coerceAtLeast(jCurrentTimeMillis - jLongValue, 0L);
    }

    public AnonymousClass1742(InterfaceC20901816k1 interfaceC20901816k1) {
        this.LIZ = interfaceC20901816k1;
    }
}
