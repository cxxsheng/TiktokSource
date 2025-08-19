package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fmp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404520Fmp {

    @SerializedName("day_default_remind_interval")
    public final int LIZ;

    @SerializedName("day_primary_title")
    public final String LIZIZ;

    @SerializedName("day_secondary_title")
    public final String LIZJ;

    @SerializedName("night_default_sleep_time")
    public final int LIZLLL;

    @SerializedName("night_primary_title")
    public final String LJ;

    @SerializedName("night_secondary_title")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404520Fmp)) {
            return false;
        }
        C404520Fmp c404520Fmp = (C404520Fmp) obj;
        return this.LIZ == c404520Fmp.LIZ && Intrinsics.areEqual(this.LIZIZ, c404520Fmp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c404520Fmp.LIZJ) && this.LIZLLL == c404520Fmp.LIZLLL && Intrinsics.areEqual(this.LJ, c404520Fmp.LJ) && Intrinsics.areEqual(this.LJFF, c404520Fmp.LJFF);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZLLL) * 31;
        String str3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DayLevelTimeManagerDialogStyle(dayDefaultRemindInterval=");
        sb.append(this.LIZ);
        sb.append(", dayPrimaryTitle=");
        sb.append(this.LIZIZ);
        sb.append(", daySecondaryTitle=");
        sb.append(this.LIZJ);
        sb.append(", nightDefaultSleepTime=");
        sb.append(this.LIZLLL);
        sb.append(", nightPrimaryTitle=");
        sb.append(this.LJ);
        sb.append(", nightSecondaryTitle=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public C404520Fmp() {
        this(0, "", "", 0, "", "");
    }

    public C404520Fmp(int i, String str, String str2, int i2, String str3, String str4) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = i2;
        this.LJ = str3;
        this.LJFF = str4;
    }
}
