package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Lp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21311818Lp {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final Integer LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final List<Integer> LJIIJ;
    public final String LJIIJJI;
    public final Integer LJIIL;
    public final Integer LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21311818Lp)) {
            return false;
        }
        C21311818Lp c21311818Lp = (C21311818Lp) obj;
        return Intrinsics.areEqual(this.LIZ, c21311818Lp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21311818Lp.LIZIZ) && this.LIZJ == c21311818Lp.LIZJ && this.LIZLLL == c21311818Lp.LIZLLL && Intrinsics.areEqual(this.LJ, c21311818Lp.LJ) && Intrinsics.areEqual(this.LJFF, c21311818Lp.LJFF) && Intrinsics.areEqual(this.LJI, c21311818Lp.LJI) && Intrinsics.areEqual(this.LJII, c21311818Lp.LJII) && this.LJIIIIZZ == c21311818Lp.LJIIIIZZ && this.LJIIIZ == c21311818Lp.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c21311818Lp.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c21311818Lp.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c21311818Lp.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c21311818Lp.LJIILIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        long j = this.LIZJ;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        Integer num = this.LJ;
        int iHashCode3 = (((i2 + (num == null ? 0 : num.hashCode())) * 31) + this.LJFF.hashCode()) * 31;
        String str3 = this.LJI;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode5 = (((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31;
        List<Integer> list = this.LJIIJ;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.LJIIJJI;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.LJIIL;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJIILIIL;
        return iHashCode8 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        return "CalendarEventRecord(title=" + this.LIZ + ", description=" + this.LIZIZ + ", startTime=" + this.LIZJ + ", endTime=" + this.LIZLLL + ", alarmMinutes=" + this.LJ + ", eventId=" + this.LJFF + ", appUrl=" + this.LJI + ", location=" + this.LJII + ", allDay=" + this.LJIIIIZZ + ", isRepeat=" + this.LJIIIZ + ", scheduledWeekDays=" + this.LJIIJ + ", repeatFrequency=" + this.LJIIJJI + ", repeatInterval=" + this.LJIIL + ", repeatCount=" + this.LJIILIIL + ')';
    }

    public C21311818Lp(String str, String str2, long j, long j2, Integer num, String eventId, String str3, String str4, boolean z, boolean z2, List<Integer> list, String str5, Integer num2, Integer num3) {
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = num;
        this.LJFF = eventId;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = z;
        this.LJIIIZ = z2;
        this.LJIIJ = list;
        this.LJIIJJI = str5;
        this.LJIIL = num2;
        this.LJIILIIL = num3;
    }
}
