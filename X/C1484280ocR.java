package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ocR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484280ocR extends AbstractC1484320ocV {
    public final long LIZ;
    public final long LIZIZ;
    public final Throwable LIZJ;

    public C1484280ocR(C1484340ocX prevState, Throwable throwable) {
        Intrinsics.checkNotNullParameter(prevState, "prevState");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        long jLongValue = Long.valueOf(prevState.LIZ).longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZ = jLongValue;
        this.LIZIZ = jCurrentTimeMillis;
        this.LIZJ = throwable;
    }
}
