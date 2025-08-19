package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ocS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484290ocS extends AbstractC1484310ocU {
    public final long LIZ;
    public final long LIZIZ;

    public final Long LIZ() {
        return Long.valueOf(Long.valueOf(this.LIZIZ).longValue() - Long.valueOf(this.LIZ).longValue());
    }

    public C1484290ocS(C1484330ocW prevState) {
        Intrinsics.checkNotNullParameter(prevState, "prevState");
        long jLongValue = Long.valueOf(prevState.LIZ).longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZ = jLongValue;
        this.LIZIZ = jCurrentTimeMillis;
    }
}
