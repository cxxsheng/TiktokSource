package X;

import O.O;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aqp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196321Aqp {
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
    public String LJIIJ;
    public final String LJIIJJI;
    public String LJIIL;

    public C2196321Aqp() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 8191);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2196321Aqp)) {
            return false;
        }
        C2196321Aqp c2196321Aqp = (C2196321Aqp) obj;
        return Intrinsics.areEqual(this.LIZ, c2196321Aqp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2196321Aqp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2196321Aqp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2196321Aqp.LIZLLL) && Intrinsics.areEqual(this.LJ, c2196321Aqp.LJ) && Intrinsics.areEqual(this.LJFF, c2196321Aqp.LJFF) && Intrinsics.areEqual(this.LJI, c2196321Aqp.LJI) && Intrinsics.areEqual(this.LJII, c2196321Aqp.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2196321Aqp.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2196321Aqp.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c2196321Aqp.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c2196321Aqp.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c2196321Aqp.LJIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIIJ;
        return ((((iHashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL.hashCode();
    }

    public final String toString() {
        return O.C("LogDownloadCommonParams(enterFrom=", this.LIZ, ", enterMethod=", this.LIZIZ, ", page=", this.LIZJ, ", musicId=", this.LIZLLL, ", playlistId=", this.LJ, ", metaSongId=", this.LJFF, ", groupId=", this.LJI, ", authorId=", this.LJII, ", directType=", this.LJIIIIZZ, ", guideVersion=", this.LJIIIZ, ", fromAction=", this.LJIIJ, ", isShootGuide=", this.LJIIJJI, ", isSocialInfoShow=", this.LJIIL, ')');
    }

    public C2196321Aqp(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i) {
        String str13 = str2;
        String str14 = str3;
        String str15 = str4;
        String str16 = str5;
        String str17 = str6;
        String str18 = str7;
        String str19 = str8;
        String str20 = str9;
        String str21 = str10;
        String str22 = str11;
        String isShootGuide = str12;
        String str23 = (i & 1) != 0 ? null : str;
        str13 = (i & 2) != 0 ? null : str13;
        str14 = (i & 4) != 0 ? null : str14;
        str15 = (i & 8) != 0 ? null : str15;
        str16 = (i & 16) != 0 ? null : str16;
        str17 = (i & 32) != 0 ? null : str17;
        str18 = (i & 64) != 0 ? null : str18;
        str19 = (i & 128) != 0 ? null : str19;
        str20 = (i & 256) != 0 ? null : str20;
        str21 = (i & 512) != 0 ? null : str21;
        str22 = (i & 1024) != 0 ? null : str22;
        isShootGuide = (i & 2048) != 0 ? "0" : isShootGuide;
        String isSocialInfoShow = (i & 4096) != 0 ? "0" : null;
        Intrinsics.checkNotNullParameter(isShootGuide, "isShootGuide");
        Intrinsics.checkNotNullParameter(isSocialInfoShow, "isSocialInfoShow");
        this.LIZ = str23;
        this.LIZIZ = str13;
        this.LIZJ = str14;
        this.LIZLLL = str15;
        this.LJ = str16;
        this.LJFF = str17;
        this.LJI = str18;
        this.LJII = str19;
        this.LJIIIIZZ = str20;
        this.LJIIIZ = str21;
        this.LJIIJ = str22;
        this.LJIIJJI = isShootGuide;
        this.LJIIL = isSocialInfoShow;
    }
}
