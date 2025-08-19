package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777390UUs {

    @SerializedName("days_per_period")
    public final Long LIZ;

    @SerializedName("max_times_per_period")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C777390UUs)) {
            return false;
        }
        C777390UUs c777390UUs = (C777390UUs) obj;
        return Intrinsics.areEqual(this.LIZ, c777390UUs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c777390UUs.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddictionFrequencyControlItem(days=");
        sb.append(this.LIZ);
        sb.append(", maxTimes=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C777390UUs() {
        this(null, null);
    }

    public final boolean LIZJ() {
        Long l = this.LIZ;
        if (l != null && this.LIZIZ != null && l.longValue() > 0 && this.LIZIZ.intValue() > 0) {
            return false;
        }
        return true;
    }

    public C777390UUs(Long l, Integer num) {
        this.LIZ = l;
        this.LIZIZ = num;
    }
}
