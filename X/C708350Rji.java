package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708350Rji {
    public long LIZ;

    public final void LIZIZ() {
        this.LIZ = System.currentTimeMillis();
    }

    public final long LIZ(String function, String result) {
        Intrinsics.checkNotNullParameter(function, "function");
        Intrinsics.checkNotNullParameter(result, "result");
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ;
        this.LIZ = 0L;
        return jCurrentTimeMillis;
    }
}
