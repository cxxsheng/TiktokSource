package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.payment.inneranniex.AutoOpenAnnieCardStep;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u5Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694530u5Y {
    public final AutoOpenAnnieCardStep LIZ;
    public final long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1694530u5Y)) {
            return false;
        }
        C1694530u5Y c1694530u5Y = (C1694530u5Y) obj;
        return this.LIZ == c1694530u5Y.LIZ && this.LIZIZ == c1694530u5Y.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnnieXCardLoadStepTime(step=");
        sb.append(this.LIZ);
        sb.append(", time=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return this.LIZ.ordinal();
    }

    public C1694530u5Y(AutoOpenAnnieCardStep step, long j) {
        Intrinsics.checkNotNullParameter(step, "step");
        this.LIZ = step;
        this.LIZIZ = j;
    }
}
