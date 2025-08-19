package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ahY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C949290ahY {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final Long LJIIIIZZ;
    public final Long LJIIIZ;
    public final Long LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;

    public C949290ahY() {
        this(8191, null, null, null, null, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C949290ahY)) {
            return false;
        }
        C949290ahY c949290ahY = (C949290ahY) obj;
        return Intrinsics.areEqual(this.LIZ, c949290ahY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c949290ahY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c949290ahY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c949290ahY.LIZLLL) && Intrinsics.areEqual(this.LJ, c949290ahY.LJ) && Intrinsics.areEqual(this.LJFF, c949290ahY.LJFF) && Intrinsics.areEqual(this.LJI, c949290ahY.LJI) && Intrinsics.areEqual(this.LJII, c949290ahY.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c949290ahY.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c949290ahY.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c949290ahY.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c949290ahY.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c949290ahY.LJIIL);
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
        Long l = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str9 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIL;
        return iHashCode12 + (str10 != null ? str10.hashCode() : 0);
    }

    public final String toString() {
        return "PublishVideoParams(videoId=" + this.LIZ + ", videoUrl=" + this.LIZIZ + ", title=" + this.LIZJ + ", type=" + this.LIZLLL + ", cover=" + this.LJ + ", roomId=" + this.LJFF + ", roomTime=" + this.LJI + ", shootWay=" + this.LJII + ", duration=" + this.LJIIIIZZ + ", startTime=" + this.LJIIIZ + ", endTime=" + this.LJIIJ + ", fragmentId=" + this.LJIIJJI + ", promotionId=" + this.LJIIL + ')';
    }

    public C949290ahY(int i, Long l, String str, String str2, String str3, String str4, String str5) {
        str = (i & 4) != 0 ? null : str;
        str2 = (i & 16) != 0 ? null : str2;
        str3 = (i & 32) != 0 ? null : str3;
        str4 = (i & 128) != 0 ? null : str4;
        l = (i & 256) != 0 ? null : l;
        str5 = (i & 2048) != 0 ? null : str5;
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = str;
        this.LIZLLL = null;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = null;
        this.LJII = str4;
        this.LJIIIIZZ = l;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = str5;
        this.LJIIL = null;
    }
}
