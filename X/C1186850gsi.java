package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gsi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1186850gsi {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public boolean LJI;
    public int LJII;

    public C1186850gsi() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1186850gsi)) {
            return false;
        }
        C1186850gsi c1186850gsi = (C1186850gsi) obj;
        return Intrinsics.areEqual(this.LIZ, c1186850gsi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1186850gsi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1186850gsi.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1186850gsi.LIZLLL) && Intrinsics.areEqual(this.LJ, c1186850gsi.LJ) && Intrinsics.areEqual(this.LJFF, c1186850gsi.LJFF) && this.LJI == c1186850gsi.LJI && this.LJII == c1186850gsi.LJII;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        return ((((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CalenderInfo(startDateHint=");
        sb.append(this.LIZ);
        sb.append(", endDateHint=");
        sb.append(this.LIZIZ);
        sb.append(", startDateText=");
        sb.append(this.LIZJ);
        sb.append(", endDateText=");
        sb.append(this.LIZLLL);
        sb.append(", startDate=");
        sb.append(this.LJ);
        sb.append(", endDate=");
        sb.append(this.LJFF);
        sb.append(", hasDateSelected=");
        sb.append(this.LJI);
        sb.append(", isMorning=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1186850gsi(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = false;
        this.LJII = 0;
    }
}
