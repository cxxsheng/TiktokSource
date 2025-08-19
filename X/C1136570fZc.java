package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fZc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1136570fZc {

    @SerializedName("task_id")
    public final Integer LIZ;

    @SerializedName("series_type")
    public final Integer LIZIZ;

    @SerializedName("max_duration")
    public final Integer LIZJ;

    @SerializedName("max_percent")
    public final Integer LIZLLL;

    @SerializedName("total_times")
    public final Integer LJ;

    @SerializedName("cur_times")
    public final Integer LJFF;

    @SerializedName("task_key")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1136570fZc)) {
            return false;
        }
        C1136570fZc c1136570fZc = (C1136570fZc) obj;
        return Intrinsics.areEqual(this.LIZ, c1136570fZc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1136570fZc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1136570fZc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1136570fZc.LIZLLL) && Intrinsics.areEqual(this.LJ, c1136570fZc.LJ) && Intrinsics.areEqual(this.LJFF, c1136570fZc.LJFF) && Intrinsics.areEqual(this.LJI, c1136570fZc.LJI);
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
        int iHashCode6 = (iHashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str = this.LJI;
        return iHashCode6 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReadTask(taskId=");
        sb.append(this.LIZ);
        sb.append(", seriesType=");
        sb.append(this.LIZIZ);
        sb.append(", maxDuration=");
        sb.append(this.LIZJ);
        sb.append(", maxPercent=");
        sb.append(this.LIZLLL);
        sb.append(", totalTimes=");
        sb.append(this.LJ);
        sb.append(", curTimes=");
        sb.append(this.LJFF);
        sb.append(", taskKey=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LJI;
    }

    public C1136570fZc() {
        this(null, null, 120, 90, null, null, null);
    }

    public final boolean LJFF() {
        Integer num = this.LJFF;
        if (num == null) {
            return true;
        }
        num.intValue();
        Integer num2 = this.LJ;
        if (num2 == null) {
            return true;
        }
        num2.intValue();
        if (this.LJFF.intValue() >= this.LJ.intValue()) {
            return true;
        }
        return false;
    }

    public C1136570fZc(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, String str) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = num5;
        this.LJFF = num6;
        this.LJI = str;
    }
}
