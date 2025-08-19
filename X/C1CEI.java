package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CEI, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CEI {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final long LJI;
    public final long LJII;
    public final Integer LJIIIIZZ;
    public final long LJIIIZ;
    public final Integer LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1CEI)) {
            return false;
        }
        C1CEI c1cei = (C1CEI) obj;
        return this.LIZ == c1cei.LIZ && this.LIZIZ == c1cei.LIZIZ && this.LIZJ == c1cei.LIZJ && this.LIZLLL == c1cei.LIZLLL && this.LJ == c1cei.LJ && this.LJFF == c1cei.LJFF && this.LJI == c1cei.LJI && this.LJII == c1cei.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1cei.LJIIIIZZ) && this.LJIIIZ == c1cei.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1cei.LJIIJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LIZJ;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LIZLLL;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.LJ;
        int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.LJFF;
        int i6 = (i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        long j7 = this.LJI;
        int i7 = (i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31;
        long j8 = this.LJII;
        int i8 = (i7 + ((int) (j8 ^ (j8 >>> 32)))) * 31;
        Integer num = this.LJIIIIZZ;
        int iHashCode = num == null ? 0 : num.hashCode();
        long j9 = this.LJIIIZ;
        int i9 = (((i8 + iHashCode) * 31) + ((int) ((j9 >>> 32) ^ j9))) * 31;
        Integer num2 = this.LJIIJ;
        return i9 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "OnLoadDetail(getGuessListEndTime=" + this.LIZ + ", guessListFirstImageLoadTime=" + this.LIZIZ + ", guessListRenderEndTime=" + this.LIZJ + ", guessListRenderStartTime=" + this.LIZLLL + ", requestGuessListTime=" + this.LJ + ", responseGuessListTime=" + this.LJFF + ", guessListFirstImageLoadDuration=" + this.LJI + ", guessListFirstImageFetchDuration=" + this.LJII + ", imageOrigin=" + this.LJIIIIZZ + ", guessListFrameworkInitTime=" + this.LJIIIZ + ", guessListDataFromSource=" + this.LJIIJ + ')';
    }

    public C1CEI() {
        this(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0, 0L, -1);
    }

    public C1CEI(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, Integer num, long j9, Integer num2) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
        this.LJ = j5;
        this.LJFF = j6;
        this.LJI = j7;
        this.LJII = j8;
        this.LJIIIIZZ = num;
        this.LJIIIZ = j9;
        this.LJIIJ = num2;
    }
}
