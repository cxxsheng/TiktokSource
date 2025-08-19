package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1137, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1137 {
    public final int LIZ;
    public final int LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final Integer LJIIIZ;
    public final int LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1137)) {
            return false;
        }
        AnonymousClass1137 anonymousClass1137 = (AnonymousClass1137) obj;
        return this.LIZ == anonymousClass1137.LIZ && this.LIZIZ == anonymousClass1137.LIZIZ && Intrinsics.areEqual(this.LIZJ, anonymousClass1137.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass1137.LIZLLL) && this.LJ == anonymousClass1137.LJ && this.LJFF == anonymousClass1137.LJFF && this.LJI == anonymousClass1137.LJI && this.LJII == anonymousClass1137.LJII && this.LJIIIIZZ == anonymousClass1137.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, anonymousClass1137.LJIIIZ) && this.LJIIJ == anonymousClass1137.LJIIJ;
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        Integer num = this.LIZJ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        Integer num2 = this.LJIIIZ;
        return ((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31) + this.LJIIJ;
    }

    public final String toString() {
        return "FamiliarListRequestParams(count=" + this.LIZ + ", cursor=" + this.LIZIZ + ", recommendType=" + this.LIZJ + ", recImprUsers=" + this.LIZLLL + ", hotsoonFilteredCount=" + this.LJ + ", hotsoonHasMode=" + this.LJFF + ", orderBy=" + this.LJI + ", onlyTotal=" + this.LJII + ", needAllFriend=" + this.LJIIIIZZ + ", source=" + this.LJIIIZ + ", from=" + this.LJIIJ + ')';
    }

    public AnonymousClass1137(int i, int i2, Integer num, String str, int i3, int i4, int i5, boolean z, boolean z2, Integer num2, int i6) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = num;
        this.LIZLLL = str;
        this.LJ = i3;
        this.LJFF = i4;
        this.LJI = i5;
        this.LJII = z;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = num2;
        this.LJIIJ = i6;
    }

    public /* synthetic */ AnonymousClass1137(int i, int i2, Integer num, String str, int i3, int i4, int i5, boolean z, boolean z2, Integer num2, int i6, int i7) {
        this(i, i2, num, str, i3, i4, (i6 & 64) != 0 ? 0 : i5, (i6 & 128) != 0 ? false : z, (i6 & 256) != 0 ? false : z2, (i6 & 512) != 0 ? null : num2, 0);
    }
}
