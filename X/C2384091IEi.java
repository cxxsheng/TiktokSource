package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IEi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384091IEi {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final int LJIIIZ;
    public final long LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2384091IEi)) {
            return false;
        }
        C2384091IEi c2384091IEi = (C2384091IEi) obj;
        return this.LIZ == c2384091IEi.LIZ && this.LIZIZ == c2384091IEi.LIZIZ && this.LIZJ == c2384091IEi.LIZJ && this.LIZLLL == c2384091IEi.LIZLLL && this.LJ == c2384091IEi.LJ && this.LJFF == c2384091IEi.LJFF && Intrinsics.areEqual(this.LJI, c2384091IEi.LJI) && Intrinsics.areEqual(this.LJII, c2384091IEi.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2384091IEi.LJIIIIZZ) && this.LJIIIZ == c2384091IEi.LJIIIZ && this.LJIIJ == c2384091IEi.LJIIJ;
    }

    public final int hashCode() {
        int i = ((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31;
        String str = this.LJI;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJII;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIIIZZ;
        int iHashCode3 = (((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LJIIIZ) * 31;
        long j = this.LJIIJ;
        return iHashCode3 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        return "FirstScreenRenderMobInfo(tabType=" + this.LIZ + ", count=" + this.LIZIZ + ", videoCount=" + this.LIZJ + ", photoCount=" + this.LIZLLL + ", column=" + this.LJ + ", memoryHitCount=" + this.LJFF + ", memoryHitRate=" + this.LJI + ", shootWay=" + this.LJII + ", enterFrom=" + this.LJIIIIZZ + ", chooseScene=" + this.LJIIIZ + ", loadTime=" + this.LJIIJ + ')';
    }

    public C2384091IEi(long j, int i, int i2, int i3, int i4, int i5, int i6, String str, String str2, String str3, int i7) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = str;
        this.LJII = str2;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = i7;
        this.LJIIJ = j;
    }
}
