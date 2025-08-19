package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16XB, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16XB {

    @SerializedName("violation_time_date_utc")
    public final String LIZ;

    @SerializedName("violation_reason")
    public final String LIZIZ;

    @SerializedName("punishment")
    public final String LIZJ;

    @SerializedName("punishment_id")
    public final String LIZLLL;

    @SerializedName("appeal_deadline_date_utc")
    public final String LJ;

    @SerializedName("violation_detail_schema")
    public final String LJFF;

    @SerializedName("source")
    public final Integer LJI;

    @SerializedName("punish_start_time_utc")
    public final String LJII;

    @SerializedName("punish_end_time_utc")
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16XB)) {
            return false;
        }
        C16XB c16xb = (C16XB) obj;
        return Intrinsics.areEqual(this.LIZ, c16xb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16xb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c16xb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c16xb.LIZLLL) && Intrinsics.areEqual(this.LJ, c16xb.LJ) && Intrinsics.areEqual(this.LJFF, c16xb.LJFF) && Intrinsics.areEqual(this.LJI, c16xb.LJI) && Intrinsics.areEqual(this.LJII, c16xb.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c16xb.LJIIIIZZ);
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
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.LJI;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str7 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIIZZ;
        return iHashCode8 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LifeGovernNotice(violationTime=");
        sb.append(this.LIZ);
        sb.append(", reason=");
        sb.append(this.LIZIZ);
        sb.append(", punishment=");
        sb.append(this.LIZJ);
        sb.append(", punishmentId=");
        sb.append(this.LIZLLL);
        sb.append(", appealDeadTime=");
        sb.append(this.LJ);
        sb.append(", detailSchema=");
        sb.append(this.LJFF);
        sb.append(", source=");
        sb.append(this.LJI);
        sb.append(", beginTime=");
        sb.append(this.LJII);
        sb.append(", endTime=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LJII;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public final Integer LJII() {
        return this.LJI;
    }

    public final String LJIIIIZZ() {
        return this.LIZ;
    }

    public C16XB() {
        this("", "", "", "", "", "", 0, "", "");
    }

    public C16XB(String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, String str8) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = num;
        this.LJII = str7;
        this.LJIIIIZZ = str8;
    }
}
