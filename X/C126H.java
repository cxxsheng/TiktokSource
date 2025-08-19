package X;

import com.bytedance.gamecp.cloudgame_impl.hybrid.CgLynxLayoutGravity;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.126H, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C126H {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final CgLynxLayoutGravity LJI;
    public final CgLynxLayoutGravity LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C126H)) {
            return false;
        }
        C126H c126h = (C126H) obj;
        return Intrinsics.areEqual(this.LIZ, c126h.LIZ) && Intrinsics.areEqual(this.LIZIZ, c126h.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c126h.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c126h.LIZLLL) && Intrinsics.areEqual(this.LJ, c126h.LJ) && Intrinsics.areEqual(this.LJFF, c126h.LJFF) && this.LJI == c126h.LJI && this.LJII == c126h.LJII;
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
        int iHashCode6 = (iHashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        CgLynxLayoutGravity cgLynxLayoutGravity = this.LJI;
        int iHashCode7 = (iHashCode6 + (cgLynxLayoutGravity == null ? 0 : cgLynxLayoutGravity.hashCode())) * 31;
        CgLynxLayoutGravity cgLynxLayoutGravity2 = this.LJII;
        return iHashCode7 + (cgLynxLayoutGravity2 != null ? cgLynxLayoutGravity2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CgLynxPageLayoutParams(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", leftMargin=");
        sb.append(this.LIZJ);
        sb.append(", rightMargin=");
        sb.append(this.LIZLLL);
        sb.append(", topMargin=");
        sb.append(this.LJ);
        sb.append(", bottomMargin=");
        sb.append(this.LJFF);
        sb.append(", horizontalGravity=");
        sb.append(this.LJI);
        sb.append(", verticalGravity=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C126H(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, CgLynxLayoutGravity cgLynxLayoutGravity, CgLynxLayoutGravity cgLynxLayoutGravity2) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = num5;
        this.LJFF = num6;
        this.LJI = cgLynxLayoutGravity;
        this.LJII = cgLynxLayoutGravity2;
    }
}
