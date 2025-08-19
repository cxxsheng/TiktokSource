package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bsF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994360bsF {
    public final String LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final Integer LJI;
    public final Integer LJII;
    public final Integer LJIIIIZZ;
    public final Integer LJIIIZ;
    public final Integer LJIIJ;
    public final Integer LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C994360bsF)) {
            return false;
        }
        C994360bsF c994360bsF = (C994360bsF) obj;
        return Intrinsics.areEqual(this.LIZ, c994360bsF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c994360bsF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c994360bsF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c994360bsF.LIZLLL) && Intrinsics.areEqual(this.LJ, c994360bsF.LJ) && Intrinsics.areEqual(this.LJFF, c994360bsF.LJFF) && Intrinsics.areEqual(this.LJI, c994360bsF.LJI) && Intrinsics.areEqual(this.LJII, c994360bsF.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c994360bsF.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c994360bsF.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c994360bsF.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c994360bsF.LJIIJJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (num9 == null ? 0 : num9.hashCode())) * 31;
        Integer num10 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (num10 == null ? 0 : num10.hashCode())) * 31;
        Integer num11 = this.LJIIJJI;
        return iHashCode11 + (num11 != null ? num11.hashCode() : 0);
    }

    public final String toString() {
        return "RenderCompletedParams(viewId=" + this.LIZ + ", height=" + this.LIZIZ + ", rectangleOffsetX=" + this.LIZJ + ", left=" + this.LIZLLL + ", top=" + this.LJ + ", right=" + this.LJFF + ", bottom=" + this.LJI + ", xRadius=" + this.LJII + ", yRadius=" + this.LJIIIIZZ + ", tabViewOffsetX=" + this.LJIIIZ + ", tabViewOffsetY=" + this.LJIIJ + ", outArrowOffsetX=" + this.LJIIJJI + ')';
    }

    public /* synthetic */ C994360bsF(String str, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8) {
        this(str, num, num2, num3, num4, num5, num6, num7, num8, null, null, null);
    }

    public C994360bsF(String str, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, Integer num11) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = num4;
        this.LJFF = num5;
        this.LJI = num6;
        this.LJII = num7;
        this.LJIIIIZZ = num8;
        this.LJIIIZ = num9;
        this.LJIIJ = num10;
        this.LJIIJJI = num11;
    }
}
