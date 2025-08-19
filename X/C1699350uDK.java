package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uDK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1699350uDK {
    public static final C1699540uDd LJIILIIL = new Object() { // from class: X.0uDd
    };
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final long LJIIIIZZ;
    public final long LJIIIZ;
    public final String LJIIJ;
    public final C1699410uDQ LJIIJJI;
    public final String LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1699350uDK)) {
            return false;
        }
        C1699350uDK c1699350uDK = (C1699350uDK) obj;
        return Intrinsics.areEqual(this.LIZ, c1699350uDK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1699350uDK.LIZIZ) && this.LIZJ == c1699350uDK.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1699350uDK.LIZLLL) && Intrinsics.areEqual(this.LJ, c1699350uDK.LJ) && Intrinsics.areEqual(this.LJFF, c1699350uDK.LJFF) && Intrinsics.areEqual(this.LJI, c1699350uDK.LJI) && Intrinsics.areEqual(this.LJII, c1699350uDK.LJII) && this.LJIIIIZZ == c1699350uDK.LJIIIIZZ && this.LJIIIZ == c1699350uDK.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1699350uDK.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1699350uDK.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1699350uDK.LJIIL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.LIZJ;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode7 = str6 == null ? 0 : str6.hashCode();
        long j2 = this.LJIIIIZZ;
        int i2 = (((iHashCode6 + iHashCode7) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJIIIZ;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        String str7 = this.LJIIJ;
        int iHashCode8 = (i3 + (str7 == null ? 0 : str7.hashCode())) * 31;
        C1699410uDQ c1699410uDQ = this.LJIIJJI;
        return ((iHashCode8 + (c1699410uDQ != null ? c1699410uDQ.hashCode() : 0)) * 31) + this.LJIIL.hashCode();
    }

    public final String toString() {
        return "MixDetailParam(mixId=" + this.LIZ + ", enterAid=" + this.LIZIZ + ", enterEpisode=" + this.LIZJ + ", previousPage=" + this.LIZLLL + ", enterMethod=" + this.LJ + ", openPageParam=" + this.LJFF + ", noticeId=" + this.LJI + ", collectedUids=" + this.LJII + ", latestWatchedEpisode=" + this.LJIIIIZZ + ", justWatchedEpisode=" + this.LJIIIZ + ", previousMixId=" + this.LJIIJ + ", searchParam=" + this.LJIIJJI + ", originCompilationEntrance=" + this.LJIIL + ')';
    }

    public C1699350uDK(String mixId, String str, long j, String str2, String str3, String str4, String str5, String str6, long j2, String str7, C1699410uDQ c1699410uDQ, String originCompilationEntrance) {
        Intrinsics.checkNotNullParameter(mixId, "mixId");
        Intrinsics.checkNotNullParameter(originCompilationEntrance, "originCompilationEntrance");
        this.LIZ = mixId;
        this.LIZIZ = str;
        this.LIZJ = j;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
        this.LJIIIIZZ = j2;
        this.LJIIIZ = 0L;
        this.LJIIJ = str7;
        this.LJIIJJI = c1699410uDQ;
        this.LJIIL = originCompilationEntrance;
    }
}
