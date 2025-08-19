package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X9a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C848190X9a {
    public final C527550Kfm LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final long LJI;
    public final int LJII;
    public final boolean LJIIIIZZ;
    public final Integer LJIIIZ;
    public final Integer LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C848190X9a)) {
            return false;
        }
        C848190X9a c848190X9a = (C848190X9a) obj;
        return Intrinsics.areEqual(this.LIZ, c848190X9a.LIZ) && Intrinsics.areEqual(this.LIZIZ, c848190X9a.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c848190X9a.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c848190X9a.LIZLLL) && Intrinsics.areEqual(this.LJ, c848190X9a.LJ) && Intrinsics.areEqual(this.LJFF, c848190X9a.LJFF) && this.LJI == c848190X9a.LJI && this.LJII == c848190X9a.LJII && this.LJIIIIZZ == c848190X9a.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c848190X9a.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c848190X9a.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = str5 == null ? 0 : str5.hashCode();
        long j = this.LJI;
        int i = (((((((iHashCode5 + iHashCode6) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LJII) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        Integer num = this.LJIIIZ;
        int iHashCode7 = (i + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJIIJ;
        return iHashCode7 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        return "DanmakuEggContext(eggMaterial=" + this.LIZ + ", enterFrom=" + this.LIZIZ + ", aid=" + this.LIZJ + ", authorId=" + this.LIZLLL + ", danmakuId=" + this.LJ + ", logPb=" + this.LJFF + ", videoTime=" + this.LJI + ", videoPct=" + this.LJII + ", isLandscape=" + this.LJIIIIZZ + ", eggActivityId=" + this.LJIIIZ + ", eggMaterialId=" + this.LJIIJ + ')';
    }

    public C848190X9a(C527550Kfm eggMaterial, String str, String str2, String str3, String str4, long j, int i, boolean z, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(eggMaterial, "eggMaterial");
        this.LIZ = eggMaterial;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = null;
        this.LJFF = str4;
        this.LJI = j;
        this.LJII = i;
        this.LJIIIIZZ = z;
        this.LJIIIZ = num;
        this.LJIIJ = num2;
    }
}
