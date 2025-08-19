package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt__RangesKt;

/* renamed from: X.0FM6, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FM6 {
    public static final C0FM6 LIZLLL = new C0FM6(RangesKt__RangesKt.rangeTo(0.0f, 0.0f));
    public final float LIZ;
    public final ClosedFloatingPointRange<Float> LIZIZ;
    public final int LIZJ;

    public C0FM6() {
        throw null;
    }

    public final int hashCode() {
        return (((Float.floatToIntBits(this.LIZ) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProgressBarRangeInfo(current=");
        sb.append(this.LIZ);
        sb.append(", range=");
        sb.append(this.LIZIZ);
        sb.append(", steps=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0FM6(ClosedFloatingPointRange closedFloatingPointRange) {
        this.LIZ = 0.0f;
        this.LIZIZ = closedFloatingPointRange;
        this.LIZJ = 0;
        if (!Float.isNaN(0.0f)) {
            return;
        }
        "current must not be NaN".toString();
        throw new IllegalArgumentException("current must not be NaN");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FM6)) {
            return false;
        }
        C0FM6 c0fm6 = (C0FM6) obj;
        if (this.LIZ == c0fm6.LIZ && Intrinsics.areEqual(this.LIZIZ, c0fm6.LIZIZ) && this.LIZJ == c0fm6.LIZJ) {
            return true;
        }
        return false;
    }
}
