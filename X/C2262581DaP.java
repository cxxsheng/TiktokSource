package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DaP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262581DaP {
    public final int LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final List<Integer> LJFF;
    public final String LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final int LJIIIZ;
    public final Long LJIIJ;
    public final Integer LJIIJJI;

    public C2262581DaP() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2262581DaP)) {
            return false;
        }
        C2262581DaP c2262581DaP = (C2262581DaP) obj;
        return this.LIZ == c2262581DaP.LIZ && Intrinsics.areEqual(this.LIZIZ, c2262581DaP.LIZIZ) && this.LIZJ == c2262581DaP.LIZJ && this.LIZLLL == c2262581DaP.LIZLLL && this.LJ == c2262581DaP.LJ && Intrinsics.areEqual(this.LJFF, c2262581DaP.LJFF) && Intrinsics.areEqual(this.LJI, c2262581DaP.LJI) && this.LJII == c2262581DaP.LJII && this.LJIIIIZZ == c2262581DaP.LJIIIIZZ && this.LJIIIZ == c2262581DaP.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c2262581DaP.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c2262581DaP.LJIIJJI);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZJ;
        int i2 = (((((((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        List<Integer> list = this.LJFF;
        int iHashCode2 = (((((((((i2 + (list == null ? 0 : list.hashCode())) * 31) + this.LJI.hashCode()) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + this.LJIIIZ) * 31;
        Long l = this.LJIIJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.LJIIJJI;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "Params(queryType=" + this.LIZ + ", awemeId=" + this.LIZIZ + ", cursor=" + this.LIZJ + ", placeHolderCount=" + this.LIZLLL + ", filterType=" + this.LJ + ", filterRules=" + this.LJFF + ", newPageFrom=" + this.LJI + ", useNewRequest=" + this.LJII + ", isPreLoad=" + this.LJIIIIZZ + ", count=" + this.LJIIIZ + ", totalFavorited=" + this.LJIIJ + ", totalAwemeCount=" + this.LJIIJJI + ')';
    }

    public C2262581DaP(int i, String str, long j, int i2, int i3, List list, String str2, boolean z, boolean z2, int i4, Long l, Integer num, int i5) {
        int i6 = i3;
        int i7 = i2;
        String newPageFrom = str2;
        List list2 = list;
        boolean z3 = z2;
        boolean z4 = z;
        Long l2 = l;
        int i8 = i4;
        Integer num2 = num;
        long j2 = (i5 & 4) != 0 ? -1L : j;
        i7 = (i5 & 8) != 0 ? 0 : i7;
        i6 = (i5 & 16) != 0 ? 0 : i6;
        list2 = (i5 & 32) != 0 ? null : list2;
        newPageFrom = (i5 & 64) != 0 ? "" : newPageFrom;
        z4 = (i5 & 128) != 0 ? false : z4;
        z3 = (i5 & 256) != 0 ? false : z3;
        i8 = (i5 & 512) != 0 ? 0 : i8;
        l2 = (i5 & 1024) != 0 ? 0L : l2;
        num2 = (i5 & 2048) != 0 ? 0 : num2;
        Intrinsics.checkNotNullParameter(newPageFrom, "newPageFrom");
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = j2;
        this.LIZLLL = i7;
        this.LJ = i6;
        this.LJFF = list2;
        this.LJI = newPageFrom;
        this.LJII = z4;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = i8;
        this.LJIIJ = l2;
        this.LJIIJJI = num2;
    }
}
