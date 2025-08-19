package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v3Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1731730v3Y {
    public final String LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public C1737120vCF LJII;
    public boolean LJIIIIZZ;
    public final String LJIIIZ;
    public final Long LJIIJ;
    public final int LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1731730v3Y)) {
            return false;
        }
        C1731730v3Y c1731730v3Y = (C1731730v3Y) obj;
        return Intrinsics.areEqual(this.LIZ, c1731730v3Y.LIZ) && this.LIZIZ == c1731730v3Y.LIZIZ && this.LIZJ == c1731730v3Y.LIZJ && this.LIZLLL == c1731730v3Y.LIZLLL && Intrinsics.areEqual(this.LJ, c1731730v3Y.LJ) && Intrinsics.areEqual(this.LJFF, c1731730v3Y.LJFF) && Intrinsics.areEqual(this.LJI, c1731730v3Y.LJI) && Intrinsics.areEqual(this.LJII, c1731730v3Y.LJII) && this.LJIIIIZZ == c1731730v3Y.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1731730v3Y.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1731730v3Y.LJIIJ) && this.LJIIJJI == c1731730v3Y.LJIIJJI;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        int iHashCode2 = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C1737120vCF c1737120vCF = this.LJII;
        int iHashCode5 = (((iHashCode4 + (c1737120vCF == null ? 0 : c1737120vCF.hashCode())) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        String str4 = this.LJIIIZ;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l = this.LJIIJ;
        return ((iHashCode6 + (l != null ? l.hashCode() : 0)) * 31) + this.LJIIJJI;
    }

    public final String toString() {
        return "IMAweme(aid=" + this.LIZ + ", index=" + this.LIZIZ + ", isStory=" + this.LIZJ + ", msgType=" + this.LIZLLL + ", cid=" + this.LJ + ", profileUid=" + this.LJFF + ", profileSecUid=" + this.LJI + ", diggInfo=" + this.LJII + ", validateOnly=" + this.LJIIIIZZ + ", shareId=" + this.LJIIIZ + ", orderIndex=" + this.LJIIJ + ", plogIndex=" + this.LJIIJJI + ')';
    }

    public C1731730v3Y(String aid, long j, boolean z, int i, String str, String str2, String str3, boolean z2, String str4, Long l, int i2, int i3) {
        String str5 = str4;
        Long l2 = l;
        int i4 = i2;
        z = (i3 & 4) != 0 ? false : z;
        i = (i3 & 8) != 0 ? 0 : i;
        str = (i3 & 16) != 0 ? null : str;
        str2 = (i3 & 32) != 0 ? null : str2;
        str3 = (i3 & 64) != 0 ? null : str3;
        boolean z3 = (i3 & 256) == 0 ? z2 : false;
        str5 = (i3 & 512) != 0 ? null : str5;
        l2 = (i3 & 1024) != 0 ? null : l2;
        i4 = (i3 & 2048) != 0 ? -1 : i4;
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ = aid;
        this.LIZIZ = j;
        this.LIZJ = z;
        this.LIZLLL = i;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = str3;
        this.LJII = null;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = str5;
        this.LJIIJ = l2;
        this.LJIIJJI = i4;
    }
}
