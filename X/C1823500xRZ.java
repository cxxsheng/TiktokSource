package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xRZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1823500xRZ {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final Integer LJIIJ;
    public final Integer LJIIJJI;
    public final Boolean LJIIL;
    public final String LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1823500xRZ)) {
            return false;
        }
        C1823500xRZ c1823500xRZ = (C1823500xRZ) obj;
        return Intrinsics.areEqual(this.LIZ, c1823500xRZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1823500xRZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1823500xRZ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1823500xRZ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1823500xRZ.LJ) && Intrinsics.areEqual(this.LJFF, c1823500xRZ.LJFF) && Intrinsics.areEqual(this.LJI, c1823500xRZ.LJI) && Intrinsics.areEqual(this.LJII, c1823500xRZ.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1823500xRZ.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1823500xRZ.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1823500xRZ.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1823500xRZ.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1823500xRZ.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1823500xRZ.LJIILIIL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num = this.LJIIJ;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJIIJJI;
        int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.LJIIL;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str8 = this.LJIILIIL;
        return iHashCode11 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        return "XrPerformanceCommonParam(roleType=" + this.LIZ + ", sceneType=" + this.LIZIZ + ", chatType=" + this.LIZJ + ", rtcMediaType=" + this.LIZLLL + ", roomId=" + this.LJ + ", effectDetail=" + this.LJFF + ", localCameraOn=" + this.LJI + ", remoteCameraOn=" + this.LJII + ", localAudioOn=" + this.LJIIIIZZ + ", remoteAudioOn=" + this.LJIIIZ + ", chatDuration=" + this.LJIIJ + ", stickerCount=" + this.LJIIJJI + ", isFloatWindow=" + this.LJIIL + ", roomServiceType=" + this.LJIILIIL + ')';
    }

    public C1823500xRZ(String roleType, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, Integer num2, Boolean bool, String str8) {
        Intrinsics.checkNotNullParameter(roleType, "roleType");
        this.LIZ = roleType;
        this.LIZIZ = "onthecall";
        this.LIZJ = "personal";
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = str7;
        this.LJIIJ = num;
        this.LJIIJJI = num2;
        this.LJIIL = bool;
        this.LJIILIIL = str8;
    }
}
