package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Mm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C363301Mm {

    @SerializedName("number_times")
    public final Integer LIZ;

    @SerializedName("day_cycle")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C363301Mm)) {
            return false;
        }
        C363301Mm c363301Mm = (C363301Mm) obj;
        return Intrinsics.areEqual(this.LIZ, c363301Mm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c363301Mm.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyGrouponTabFrequencyBean(numberTimes=");
        sb.append(this.LIZ);
        sb.append(", dayCycle=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C363301Mm() {
        this(null, null);
    }

    public C363301Mm(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
