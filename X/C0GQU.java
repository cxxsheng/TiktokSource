package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GQU, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GQU {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Integer LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GQU)) {
            return false;
        }
        C0GQU c0gqu = (C0GQU) obj;
        return Intrinsics.areEqual(this.LIZ, c0gqu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0gqu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0gqu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0gqu.LIZLLL) && Intrinsics.areEqual(this.LJ, c0gqu.LJ) && Intrinsics.areEqual(this.LJFF, c0gqu.LJFF) && Intrinsics.areEqual(this.LJI, c0gqu.LJI) && Intrinsics.areEqual(this.LJII, c0gqu.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0gqu.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0gqu.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0gqu.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0gqu.LJIIJJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        String str = this.LJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode3 = (((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + this.LJI.hashCode()) * 31;
        String str2 = this.LJII;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIIZ;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIJ;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIJJI;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        return "AICreationCreateMob(enterFrom=" + this.LIZ + ", shootWay=" + this.LIZIZ + ", aigcCreateWay=" + this.LIZJ + ", shootEnterFrom=" + this.LIZLLL + ", activityMobJson=" + this.LJ + ", shootMode=" + this.LJFF + ", creationId=" + this.LJI + ", originalPropId=" + this.LJII + ", propId=" + this.LJIIIIZZ + ", aigcType=" + this.LJIIIZ + ", inspireTabName=" + this.LJIIJ + ", aiCreatePage=" + this.LJIIJJI + ')';
    }

    public C0GQU(Integer num, String enterFrom, String shootWay, String aigcCreateWay, String shootEnterFrom, String str, String creationId, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(aigcCreateWay, "aigcCreateWay");
        Intrinsics.checkNotNullParameter(shootEnterFrom, "shootEnterFrom");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LIZ = enterFrom;
        this.LIZIZ = shootWay;
        this.LIZJ = aigcCreateWay;
        this.LIZLLL = shootEnterFrom;
        this.LJ = str;
        this.LJFF = num;
        this.LJI = creationId;
        this.LJII = str2;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = str4;
        this.LJIIJ = str5;
        this.LJIIJJI = str6;
    }
}
