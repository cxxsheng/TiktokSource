package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ll7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1374340ll7 {
    public long LIZ;
    public String LIZIZ;
    public String LIZJ;
    public final long LIZLLL;
    public String LJ;
    public int LJFF;
    public int LJI;
    public String LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final long LJIIL;
    public final long LJIILIIL;
    public final int LJIILJJIL;

    public C1374340ll7() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1374340ll7)) {
            return false;
        }
        C1374340ll7 c1374340ll7 = (C1374340ll7) obj;
        return this.LIZ == c1374340ll7.LIZ && Intrinsics.areEqual(this.LIZIZ, c1374340ll7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1374340ll7.LIZJ) && this.LIZLLL == c1374340ll7.LIZLLL && Intrinsics.areEqual(this.LJ, c1374340ll7.LJ) && this.LJFF == c1374340ll7.LJFF && this.LJI == c1374340ll7.LJI && Intrinsics.areEqual(this.LJII, c1374340ll7.LJII) && this.LJIIIIZZ == c1374340ll7.LJIIIIZZ && this.LJIIIZ == c1374340ll7.LJIIIZ && this.LJIIJ == c1374340ll7.LJIIJ && this.LJIIJJI == c1374340ll7.LJIIJJI && this.LJIIL == c1374340ll7.LJIIL && this.LJIILIIL == c1374340ll7.LJIILIIL && this.LJIILJJIL == c1374340ll7.LJIILJJIL;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        long j2 = this.LIZLLL;
        int i2 = (((iHashCode + iHashCode2) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str3 = this.LJ;
        int iHashCode3 = (((((i2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJFF) * 31) + this.LJI) * 31;
        String str4 = this.LJII;
        int iHashCode4 = str4 != null ? str4.hashCode() : 0;
        long j3 = this.LJIIIIZZ;
        int i3 = (((iHashCode3 + iHashCode4) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJIIIZ;
        int i4 = (((((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.LJIIJ) * 31) + this.LJIIJJI) * 31;
        long j5 = this.LJIIL;
        long j6 = this.LJIILIIL;
        return ((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + ((int) ((j6 >>> 32) ^ j6))) * 31) + this.LJIILJJIL;
    }

    public final String toString() {
        return "SmartBeautyPerf(startTime=" + this.LIZ + ", effect_id=" + this.LIZIZ + ", type=" + this.LIZJ + ", total_duration=" + this.LIZLLL + ", step=" + this.LJ + ", status=" + this.LJFF + ", error_code=" + this.LJI + ", error_message=" + this.LJII + ", panel_duration=" + this.LJIIIIZZ + ", effect_duration=" + this.LJIIIZ + ", album_status=" + this.LJIIJ + ", album_error_code=" + this.LJIIJJI + ", album_frame_duration=" + this.LJIIL + ", album_scan_duration=" + this.LJIILIIL + ", retry_download_models=" + this.LJIILJJIL + ')';
    }

    public C1374340ll7(int i) {
        this.LIZ = 0L;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = 0L;
        this.LJ = null;
        this.LJFF = 0;
        this.LJI = 0;
        this.LJII = null;
        this.LJIIIIZZ = 0L;
        this.LJIIIZ = 0L;
        this.LJIIJ = 0;
        this.LJIIJJI = 0;
        this.LJIIL = 0L;
        this.LJIILIIL = 0L;
        this.LJIILJJIL = 0;
    }
}
