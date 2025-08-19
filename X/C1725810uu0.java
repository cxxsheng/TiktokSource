package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uu0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1725810uu0 {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;

    public C1725810uu0() {
        this(null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1725810uu0)) {
            return false;
        }
        C1725810uu0 c1725810uu0 = (C1725810uu0) obj;
        return Intrinsics.areEqual(this.LIZ, c1725810uu0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1725810uu0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1725810uu0.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicDotSpanConfig(size=");
        sb.append(this.LIZ);
        sb.append(", color=");
        sb.append(this.LIZIZ);
        sb.append(", alpha=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1725810uu0(Integer num, int i) {
        num = (i & 4) != 0 ? null : num;
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = num;
    }
}
