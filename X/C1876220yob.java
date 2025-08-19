package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1876220yob {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public String LJII;
    public Long LJIIIIZZ;
    public Integer LJIIIZ;
    public String LJIIJ;
    public Integer LJIIJJI;
    public String LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;

    public C1876220yob() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1876220yob)) {
            return false;
        }
        C1876220yob c1876220yob = (C1876220yob) obj;
        return this.LIZ == c1876220yob.LIZ && this.LIZIZ == c1876220yob.LIZIZ && this.LIZJ == c1876220yob.LIZJ && this.LIZLLL == c1876220yob.LIZLLL && this.LJ == c1876220yob.LJ && this.LJFF == c1876220yob.LJFF && this.LJI == c1876220yob.LJI && Intrinsics.areEqual(this.LJII, c1876220yob.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1876220yob.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1876220yob.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1876220yob.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1876220yob.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1876220yob.LJIIL) && this.LJIILIIL == c1876220yob.LJIILIIL && this.LJIILJJIL == c1876220yob.LJIILJJIL;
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
        long j7 = this.LJI;
        int i6 = (((i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31) + ((int) ((j7 >>> 32) ^ j7))) * 31;
        String str = this.LJII;
        int iHashCode = (i6 + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.LJIIIIZZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.LJIIIZ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LJIIJ;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.LJIIJJI;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.LJIIL;
        return ((((iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LJIILIIL) * 31) + this.LJIILJJIL;
    }

    public final String toString() {
        return "GenericTemplatePerf(startTime=" + this.LIZ + ", downloadStartTime=" + this.LIZIZ + ", downloadEndTime=" + this.LIZJ + ", removeTime=" + this.LIZLLL + ", applyStart=" + this.LJ + ", applyEnd=" + this.LJFF + ", renderEndTime=" + this.LJI + ", lastEffectId=" + this.LJII + ", lastTemplateType=" + this.LJIIIIZZ + ", downloadErrorCode=" + this.LJIIIZ + ", downloadErrorDesc=" + this.LJIIJ + ", applyErrorCode=" + this.LJIIJJI + ", applyErrorDesc=" + this.LJIIL + ", isMultiContent=" + this.LJIILIIL + ", isHitCache=" + this.LJIILJJIL + ')';
    }

    public C1876220yob(int i) {
        this.LIZ = 0L;
        this.LIZIZ = 0L;
        this.LIZJ = 0L;
        this.LIZLLL = 0L;
        this.LJ = 0L;
        this.LJFF = 0L;
        this.LJI = 0L;
        this.LJII = "";
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = 0;
        this.LJIILJJIL = 0;
    }
}
