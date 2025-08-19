package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dgK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1063850dgK {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;

    public C1063850dgK() {
        this(null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1063850dgK)) {
            return false;
        }
        C1063850dgK c1063850dgK = (C1063850dgK) obj;
        return Intrinsics.areEqual(this.LIZ, c1063850dgK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1063850dgK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1063850dgK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1063850dgK.LIZLLL) && Intrinsics.areEqual(this.LJ, c1063850dgK.LJ) && Intrinsics.areEqual(this.LJFF, c1063850dgK.LJFF);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.LJFF;
        return iHashCode5 + (num6 != null ? num6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SetWHMarginParams(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", lMargin=");
        sb.append(this.LIZJ);
        sb.append(", tMargin=");
        sb.append(this.LIZLLL);
        sb.append(", rMargin=");
        sb.append(this.LJ);
        sb.append(", bMargin=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1063850dgK(Integer num, int i) {
        num = (i & 32) != 0 ? null : num;
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = num;
    }
}
