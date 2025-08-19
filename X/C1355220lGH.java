package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lGH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1355220lGH {
    public final boolean LIZ;
    public final int LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1355220lGH)) {
            return false;
        }
        C1355220lGH c1355220lGH = (C1355220lGH) obj;
        return this.LIZ == c1355220lGH.LIZ && this.LIZIZ == c1355220lGH.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1355220lGH.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1355220lGH.LIZLLL) && Intrinsics.areEqual(this.LJ, c1355220lGH.LJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        Integer num = this.LIZJ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJ;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaTitleLayoutParams(isFloat=");
        sb.append(this.LIZ);
        sb.append(", floatDistanceFromBase=");
        sb.append(this.LIZIZ);
        sb.append(", backgroundResId=");
        sb.append(this.LIZJ);
        sb.append(", backgroundHeight=");
        sb.append(this.LIZLLL);
        sb.append(", backgroundMinWidth=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1355220lGH(int i, Integer num, Integer num2, Integer num3, boolean z) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = num3;
    }
}
