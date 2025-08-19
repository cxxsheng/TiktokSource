package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.entity.WeekDayDef;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kHf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317640kHf {

    @SerializedName("begin_day")
    public final Integer LIZ;

    @SerializedName("begin_time")
    public final Integer LIZIZ;

    @SerializedName("end_day")
    public final Integer LIZJ;

    @SerializedName("end_time")
    public final Integer LIZLLL;

    @SerializedName("count")
    public final Integer LJ;

    @SerializedName("duration")
    public final Integer LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1317640kHf)) {
            return false;
        }
        C1317640kHf c1317640kHf = (C1317640kHf) obj;
        return Intrinsics.areEqual(this.LIZ, c1317640kHf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1317640kHf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1317640kHf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1317640kHf.LIZLLL) && Intrinsics.areEqual(this.LJ, c1317640kHf.LJ) && Intrinsics.areEqual(this.LJFF, c1317640kHf.LJFF);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.LJFF;
        return iHashCode5 + (num6 != null ? num6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddictionOnTimeVideoSuppressLimit(beginDay=");
        sb.append(this.LIZ);
        sb.append(", beginTime=");
        sb.append(this.LIZIZ);
        sb.append(", endDay=");
        sb.append(this.LIZJ);
        sb.append(", endTime=");
        sb.append(this.LIZLLL);
        sb.append(", count=");
        sb.append(this.LJ);
        sb.append(", duration=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LJ;
    }

    public final Integer LIZLLL() {
        return this.LJFF;
    }

    public final Integer LJ() {
        return this.LIZJ;
    }

    public final Integer LJFF() {
        return this.LIZLLL;
    }

    public C1317640kHf() {
        this(null, null, null, null, null, null);
    }

    public final boolean LJI() {
        Integer num;
        Integer num2 = this.LIZ;
        if (num2 != null) {
            WeekDayDef.Companion.getClass();
            if (C1317550kHW.LIZ(num2) && this.LIZIZ != null && (num = this.LIZJ) != null && C1317550kHW.LIZ(num) && this.LIZLLL != null && this.LJ != null && this.LJFF != null) {
                return false;
            }
            return true;
        }
        return true;
    }

    public C1317640kHf(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = num5;
        this.LJFF = num6;
    }
}
