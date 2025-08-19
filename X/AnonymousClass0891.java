package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0891, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0891 {
    public static final /* synthetic */ int LJIJ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final String LJ;
    public final Integer LJFF;
    public final Integer LJI;
    public final Integer LJII;
    public final Integer LJIIIIZZ;
    public final Integer LJIIIZ;
    public final Integer LJIIJ;
    public final Boolean LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final Integer LJIILL;
    public final Boolean LJIILLIIL;
    public final List<C0VWB> LJIIZILJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0891)) {
            return false;
        }
        AnonymousClass0891 anonymousClass0891 = (AnonymousClass0891) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass0891.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass0891.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass0891.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass0891.LIZLLL) && Intrinsics.areEqual(this.LJ, anonymousClass0891.LJ) && Intrinsics.areEqual(this.LJFF, anonymousClass0891.LJFF) && Intrinsics.areEqual(this.LJI, anonymousClass0891.LJI) && Intrinsics.areEqual(this.LJII, anonymousClass0891.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, anonymousClass0891.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, anonymousClass0891.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, anonymousClass0891.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, anonymousClass0891.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, anonymousClass0891.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, anonymousClass0891.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, anonymousClass0891.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, anonymousClass0891.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, anonymousClass0891.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, anonymousClass0891.LJIIZILJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Boolean bool = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num9 = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (num9 == null ? 0 : num9.hashCode())) * 31;
        Boolean bool2 = this.LJIILLIIL;
        int iHashCode17 = (iHashCode16 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        List<C0VWB> list = this.LJIIZILJ;
        return iHashCode17 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "LoginGuideDataConfig(style=" + this.LIZ + ", title=" + this.LIZIZ + ", showFreq=" + this.LIZJ + ", showMaxCount=" + this.LIZLLL + ", rangeType=" + this.LJ + ", maxCountInRange=" + this.LJFF + ", failLimitCount=" + this.LJI + ", failFreeDays=" + this.LJII + ", noActionLimitCount=" + this.LJIIIIZZ + ", noActionFreeLoginDays=" + this.LJIIIZ + ", flushFreqHour=" + this.LJIIJ + ", avoidOtherGuide=" + this.LJIIJJI + ", startTime=" + this.LJIIL + ", endTime=" + this.LJIILIIL + ", userPopType=" + this.LJIILJJIL + ", frequencyUpdateCycle=" + this.LJIILL + ", isLogoutResetFrequency=" + this.LJIILLIIL + ", mostLaunchTimeList=" + this.LJIIZILJ + ')';
    }

    public AnonymousClass0891() {
        this("", "", 0, 0, "", 0, 0, 0, 0, 0, 0, Boolean.FALSE, "", "", "", null, null, null);
    }

    public AnonymousClass0891(String str, String str2, Integer num, Integer num2, String str3, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Boolean bool, String str4, String str5, String str6, Integer num9, Boolean bool2, List<C0VWB> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = str3;
        this.LJFF = num3;
        this.LJI = num4;
        this.LJII = num5;
        this.LJIIIIZZ = num6;
        this.LJIIIZ = num7;
        this.LJIIJ = num8;
        this.LJIIJJI = bool;
        this.LJIIL = str4;
        this.LJIILIIL = str5;
        this.LJIILJJIL = str6;
        this.LJIILL = num9;
        this.LJIILLIIL = bool2;
        this.LJIIZILJ = list;
    }
}
