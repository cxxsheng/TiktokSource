package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.entity.WeekDayDef;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kHk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317690kHk {

    @SerializedName("begin_day")
    public final Integer LIZ;

    @SerializedName("begin_time")
    public final Integer LIZIZ;

    @SerializedName("end_day")
    public final Integer LIZJ;

    @SerializedName("end_time")
    public final Integer LIZLLL;

    @SerializedName("max_times")
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1317690kHk)) {
            return false;
        }
        C1317690kHk c1317690kHk = (C1317690kHk) obj;
        return Intrinsics.areEqual(this.LIZ, c1317690kHk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1317690kHk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1317690kHk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1317690kHk.LIZLLL) && Intrinsics.areEqual(this.LJ, c1317690kHk.LJ);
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
        return iHashCode4 + (num5 != null ? num5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddictionWeekFreqConfig(beginDay=");
        sb.append(this.LIZ);
        sb.append(", beginTime=");
        sb.append(this.LIZIZ);
        sb.append(", endDay=");
        sb.append(this.LIZJ);
        sb.append(", endTime=");
        sb.append(this.LIZLLL);
        sb.append(", maxTimes=");
        sb.append(this.LJ);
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
        return this.LIZJ;
    }

    public final Integer LIZLLL() {
        return this.LIZLLL;
    }

    public final Integer LJ() {
        return this.LJ;
    }

    public C1317690kHk() {
        this(null, null, null, null, null);
    }

    public final boolean LJFF() {
        Integer num;
        if (this.LIZ != null && this.LIZIZ != null && this.LIZJ != null && this.LIZLLL != null && (num = this.LJ) != null && num.intValue() > 0) {
            C1317550kHW c1317550kHW = WeekDayDef.Companion;
            Integer num2 = this.LIZ;
            c1317550kHW.getClass();
            if (C1317550kHW.LIZ(num2) && C1317550kHW.LIZ(this.LIZJ)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public C1317690kHk(Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = num5;
    }
}
