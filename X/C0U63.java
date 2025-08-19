package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U63, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U63 {
    public final Long LIZ;
    public long LIZIZ;
    public Long LIZJ;
    public long LIZLLL;
    public final Long LJ;
    public Long LJFF;
    public long LJI;
    public Long LJII;
    public long LJIIIIZZ;
    public final long LJIIIZ;
    public Long LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;

    public C0U63() {
        this(null, 16383);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0U63)) {
            return false;
        }
        C0U63 c0u63 = (C0U63) obj;
        return Intrinsics.areEqual(this.LIZ, c0u63.LIZ) && this.LIZIZ == c0u63.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0u63.LIZJ) && this.LIZLLL == c0u63.LIZLLL && Intrinsics.areEqual(this.LJ, c0u63.LJ) && Intrinsics.areEqual(this.LJFF, c0u63.LJFF) && this.LJI == c0u63.LJI && Intrinsics.areEqual(this.LJII, c0u63.LJII) && this.LJIIIIZZ == c0u63.LJIIIIZZ && this.LJIIIZ == c0u63.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c0u63.LJIIJ) && this.LJIIJJI == c0u63.LJIIJJI && this.LJIIL == c0u63.LJIIL && this.LJIILIIL == c0u63.LJIILIIL;
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = l == null ? 0 : l.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Long l2 = this.LIZJ;
        int iHashCode2 = l2 == null ? 0 : l2.hashCode();
        long j2 = this.LIZLLL;
        int i2 = (((i + iHashCode2) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        Long l3 = this.LJ;
        int iHashCode3 = (i2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.LJFF;
        int iHashCode4 = l4 == null ? 0 : l4.hashCode();
        long j3 = this.LJI;
        int i3 = (((iHashCode3 + iHashCode4) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        Long l5 = this.LJII;
        int iHashCode5 = l5 == null ? 0 : l5.hashCode();
        long j4 = this.LJIIIIZZ;
        int i4 = (((i3 + iHashCode5) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.LJIIIZ;
        int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        Long l6 = this.LJIIJ;
        return ((((((i5 + (l6 != null ? l6.hashCode() : 0)) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + (this.LJIILIIL ? 1231 : 1237);
    }

    public final String toString() {
        return "ImageTemplateTime(startLoadCoverTime=" + this.LIZ + ", loadCoverDuration=" + this.LIZIZ + ", startDownloadTime=" + this.LIZJ + ", downloadDuration=" + this.LIZLLL + ", clickTemplateTime=" + this.LJ + ", startApplyTime=" + this.LJFF + ", applyDuration=" + this.LJI + ", startPrepareTime=" + this.LJII + ", prepareDuration=" + this.LJIIIIZZ + ", totalDuration=" + this.LJIIIZ + ", selectTime=" + this.LJIIJ + ", cancel=" + this.LJIIJJI + ", isPixel=" + this.LJIIL + ", isPrefetch=" + this.LJIILIIL + ')';
    }

    public C0U63(Long l, int i) {
        this.LIZ = (i & 1) != 0 ? null : l;
        this.LIZIZ = 0L;
        this.LIZJ = null;
        this.LIZLLL = 0L;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = 0L;
        this.LJII = null;
        this.LJIIIIZZ = 0L;
        this.LJIIIZ = 0L;
        this.LJIIJ = null;
        this.LJIIJJI = false;
        this.LJIIL = false;
        this.LJIILIIL = false;
    }
}
