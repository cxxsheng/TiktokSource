package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ocT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484300ocT extends AbstractC1484320ocV {
    public final long LIZ;
    public final long LIZIZ;

    public final Long LIZ() {
        return Long.valueOf(Long.valueOf(this.LIZIZ).longValue() - Long.valueOf(this.LIZ).longValue());
    }

    public C1484300ocT(C1484340ocX prevState) {
        Intrinsics.checkNotNullParameter(prevState, "prevState");
        long jLongValue = Long.valueOf(prevState.LIZ).longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZ = jLongValue;
        this.LIZIZ = jCurrentTimeMillis;
    }
}
