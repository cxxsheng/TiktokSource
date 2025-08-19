package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ocQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484270ocQ extends AbstractC1484310ocU {
    public final long LIZ;
    public final long LIZIZ;
    public final Throwable LIZJ;

    public C1484270ocQ(C1484330ocW prevState, Throwable throwable) {
        Intrinsics.checkNotNullParameter(prevState, "prevState");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        long jLongValue = Long.valueOf(prevState.LIZ).longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZ = jLongValue;
        this.LIZIZ = jCurrentTimeMillis;
        this.LIZJ = throwable;
    }
}
