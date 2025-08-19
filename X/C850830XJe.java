package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XJe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C850830XJe {
    public final boolean LIZ;
    public final Float LIZIZ;
    public final Float LIZJ;
    public final Float LIZLLL;
    public final Float LJ;
    public final Float LJFF;
    public final Float LJI;
    public final Float LJII;
    public final Float LJIIIIZZ;
    public final Float LJIIIZ;
    public final Float LJIIJ;
    public final Integer LJIIJJI;

    public C850830XJe() {
        this(false, null, 4095);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C850830XJe)) {
            return false;
        }
        C850830XJe c850830XJe = (C850830XJe) obj;
        return this.LIZ == c850830XJe.LIZ && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c850830XJe.LIZIZ) && Intrinsics.areEqual((Object) this.LIZJ, (Object) c850830XJe.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c850830XJe.LIZLLL) && Intrinsics.areEqual((Object) this.LJ, (Object) c850830XJe.LJ) && Intrinsics.areEqual((Object) this.LJFF, (Object) c850830XJe.LJFF) && Intrinsics.areEqual((Object) this.LJI, (Object) c850830XJe.LJI) && Intrinsics.areEqual((Object) this.LJII, (Object) c850830XJe.LJII) && Intrinsics.areEqual((Object) this.LJIIIIZZ, (Object) c850830XJe.LJIIIIZZ) && Intrinsics.areEqual((Object) this.LJIIIZ, (Object) c850830XJe.LJIIIZ) && Intrinsics.areEqual((Object) this.LJIIJ, (Object) c850830XJe.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c850830XJe.LJIIJJI);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Float f = this.LIZIZ;
        int iHashCode = (i + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (f4 == null ? 0 : f4.hashCode())) * 31;
        Float f5 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (f5 == null ? 0 : f5.hashCode())) * 31;
        Float f6 = this.LJI;
        int iHashCode6 = (iHashCode5 + (f6 == null ? 0 : f6.hashCode())) * 31;
        Float f7 = this.LJII;
        int iHashCode7 = (iHashCode6 + (f7 == null ? 0 : f7.hashCode())) * 31;
        Float f8 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (f8 == null ? 0 : f8.hashCode())) * 31;
        Float f9 = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (f9 == null ? 0 : f9.hashCode())) * 31;
        Float f10 = this.LJIIJ;
        int iHashCode10 = (iHashCode9 + (f10 == null ? 0 : f10.hashCode())) * 31;
        Integer num = this.LJIIJJI;
        return iHashCode10 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "Config(allowClickDetection=" + this.LIZ + ", selectedRadius=" + this.LIZIZ + ", unselectedRadius=" + this.LIZJ + ", borderLineLength=" + this.LIZLLL + ", borderStrokeWidth=" + this.LJ + ", unSelectedStrokeWidth=" + this.LJFF + ", minSelectedRectDistance=" + this.LJI + ", minUnSelectedRectDistance=" + this.LJII + ", numberCenterDistance=" + this.LJIIIIZZ + ", detectionNumberMargin=" + this.LJIIIZ + ", detectionNumberRadius=" + this.LJIIJ + ", noNumberLimit=" + this.LJIIJJI + ')';
    }

    public /* synthetic */ C850830XJe(boolean z, Integer num, int i) {
        this((i & 1) != 0 ? false : z, null, null, null, null, null, null, null, null, null, null, (i & 2048) != 0 ? null : num);
    }

    public C850830XJe(boolean z, Float f, Float f2, Float f3, Float f4, Float f5, Float f6, Float f7, Float f8, Float f9, Float f10, Integer num) {
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = f3;
        this.LJ = f4;
        this.LJFF = f5;
        this.LJI = f6;
        this.LJII = f7;
        this.LJIIIIZZ = f8;
        this.LJIIIZ = f9;
        this.LJIIJ = f10;
        this.LJIIJJI = num;
    }
}
