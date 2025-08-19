package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11AB, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11AB {

    @SerializedName("style")
    public final Integer LIZ;

    @SerializedName("typ")
    public final Integer LIZIZ;

    @SerializedName("subscribe_status")
    public final Integer LIZJ;

    @SerializedName("top_title")
    public final String LIZLLL;

    @SerializedName("top_subtitle")
    public final String LJ;

    @SerializedName("appointment_id")
    public final Long LJFF;

    @SerializedName("cycle")
    public final Long LJI;

    @SerializedName("scheduled_week_days")
    public final List<Integer> LJII;

    @SerializedName("next_scheduled_time")
    public final Long LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11AB)) {
            return false;
        }
        C11AB c11ab = (C11AB) obj;
        return Intrinsics.areEqual(this.LIZ, c11ab.LIZ) && Intrinsics.areEqual(this.LIZIZ, c11ab.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c11ab.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c11ab.LIZLLL) && Intrinsics.areEqual(this.LJ, c11ab.LJ) && Intrinsics.areEqual(this.LJFF, c11ab.LJFF) && Intrinsics.areEqual(this.LJI, c11ab.LJI) && Intrinsics.areEqual(this.LJII, c11ab.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c11ab.LJIIIIZZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LJFF;
        int iHashCode6 = (iHashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (l2 == null ? 0 : l2.hashCode())) * 31;
        List<Integer> list = this.LJII;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        Long l3 = this.LJIIIIZZ;
        return iHashCode8 + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveEntryCardData(style=");
        sb.append(this.LIZ);
        sb.append(", typ=");
        sb.append(this.LIZIZ);
        sb.append(", status=");
        sb.append(this.LIZJ);
        sb.append(", preText=");
        sb.append(this.LIZLLL);
        sb.append(", midText=");
        sb.append(this.LJ);
        sb.append(", appointmentId=");
        sb.append(this.LJFF);
        sb.append(", cycle=");
        sb.append(this.LJI);
        sb.append(", scheduledWeekDays=");
        sb.append(this.LJII);
        sb.append(", nextScheduledTime=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LJFF;
    }

    public final Long LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final Long LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final List<Integer> LJFF() {
        return this.LJII;
    }

    public final Integer LJI() {
        return this.LIZJ;
    }

    public final Integer LJII() {
        return this.LIZ;
    }

    public final Integer LJIIIIZZ() {
        return this.LIZIZ;
    }

    public C11AB() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C11AB(Integer num, Integer num2, Integer num3, String str, String str2, Long l, Long l2, List<Integer> list, Long l3) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = l;
        this.LJI = l2;
        this.LJII = list;
        this.LJIIIIZZ = l3;
    }
}
