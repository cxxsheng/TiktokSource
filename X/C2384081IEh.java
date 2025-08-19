package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IEh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384081IEh {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final long LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final int LJIIIZ;
    public final String LJIIJ;
    public final int LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2384081IEh)) {
            return false;
        }
        C2384081IEh c2384081IEh = (C2384081IEh) obj;
        return Intrinsics.areEqual(this.LIZ, c2384081IEh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2384081IEh.LIZIZ) && this.LIZJ == c2384081IEh.LIZJ && this.LIZLLL == c2384081IEh.LIZLLL && this.LJ == c2384081IEh.LJ && this.LJFF == c2384081IEh.LJFF && this.LJI == c2384081IEh.LJI && Intrinsics.areEqual(this.LJII, c2384081IEh.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2384081IEh.LJIIIIZZ) && this.LJIIIZ == c2384081IEh.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c2384081IEh.LJIIJ) && this.LJIIJJI == c2384081IEh.LJIIJJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        long j = this.LIZJ;
        int i = (((((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL) * 31;
        long j2 = this.LJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJFF;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJI;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        String str3 = this.LJII;
        int iHashCode3 = (i4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJIIIZ) * 31;
        String str5 = this.LJIIJ;
        return ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.LJIIJJI;
    }

    public final String toString() {
        return "SingleRequestMobInfo(mediaType=" + this.LIZ + ", mimeType=" + this.LIZIZ + ", loadTime=" + this.LIZJ + ", position=" + this.LIZLLL + ", width=" + this.LJ + ", height=" + this.LJFF + ", pixelSize=" + this.LJI + ", shootWay=" + this.LJII + ", enterFrom=" + this.LJIIIIZZ + ", chooseScene=" + this.LJIIIZ + ", origin=" + this.LJIIJ + ", status=" + this.LJIIJJI + ')';
    }

    public C2384081IEh(String str, String str2, long j, int i, long j2, long j3, long j4, String str3, String str4, int i2, String str5, int i3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = j;
        this.LIZLLL = i;
        this.LJ = j2;
        this.LJFF = j3;
        this.LJI = j4;
        this.LJII = str3;
        this.LJIIIIZZ = str4;
        this.LJIIIZ = i2;
        this.LJIIJ = str5;
        this.LJIIJJI = i3;
    }
}
