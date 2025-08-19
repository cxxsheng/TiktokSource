package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VW2, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VW2 {

    @SerializedName("max_count")
    public final Integer LIZ;

    @SerializedName("max_time_in_range")
    public final Integer LIZIZ;

    @SerializedName("range_type")
    public final String LIZJ;

    @SerializedName("range_interval")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VW2)) {
            return false;
        }
        C0VW2 c0vw2 = (C0VW2) obj;
        return Intrinsics.areEqual(this.LIZ, c0vw2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0vw2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0vw2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0vw2.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        return iHashCode3 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FrequencyControl(maxCount=");
        sb.append(this.LIZ);
        sb.append(", maxTimeInRange=");
        sb.append(this.LIZIZ);
        sb.append(", rangeType=");
        sb.append(this.LIZJ);
        sb.append(", rangeInterval=");
        sb.append(this.LIZLLL);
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
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C0VW2() {
        this(null, null, null, null);
    }

    public C0VW2(Integer num, Integer num2, String str, Integer num3) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = str;
        this.LIZLLL = num3;
    }
}
