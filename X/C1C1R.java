package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C1R, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C1R {
    public final String LIZ;
    public final String LIZIZ;
    public final List<Long> LIZJ;
    public final Long LIZLLL;
    public final Long LJ;
    public final long LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1C1R)) {
            return false;
        }
        C1C1R c1c1r = (C1C1R) obj;
        return Intrinsics.areEqual(this.LIZ, c1c1r.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1c1r.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1c1r.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1c1r.LIZLLL) && Intrinsics.areEqual(this.LJ, c1c1r.LJ) && this.LJFF == c1c1r.LJFF && Intrinsics.areEqual(this.LJI, c1c1r.LJI) && Intrinsics.areEqual(this.LJII, c1c1r.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1c1r.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1c1r.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1c1r.LJIIJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Long> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJ;
        int iHashCode5 = l2 == null ? 0 : l2.hashCode();
        long j = this.LJFF;
        int i = (((iHashCode4 + iHashCode5) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str3 = this.LJI;
        int iHashCode6 = (i + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIJ;
        return iHashCode9 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        return "ActivityInfo(activityName=" + this.LIZ + ", activityId=" + this.LIZIZ + ", taskIds=" + this.LIZJ + ", effectiveStartTime=" + this.LIZLLL + ", effectiveEndTime=" + this.LJ + ", effectiveEndDuration=" + this.LJFF + ", activityIconUrl=" + this.LJI + ", activityTitleMain=" + this.LJII + ", activityTitleSub=" + this.LJIIIIZZ + ", iconBottomTips=" + this.LJIIIZ + ", activitySchemaUrl=" + this.LJIIJ + ')';
    }

    public C1C1R(String str, String str2, List<Long> list, Long l, Long l2, long j, String str3, String str4, String str5, String str6, String str7) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = l;
        this.LJ = l2;
        this.LJFF = j;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = str6;
        this.LJIIJ = str7;
    }
}
