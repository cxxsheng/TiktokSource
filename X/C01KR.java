package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01KR, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01KR {

    @SerializedName("max_industry_dequeue_count")
    public Integer LIZ;

    @SerializedName("auto_refresh_leave_mall_time")
    public Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01KR)) {
            return false;
        }
        C01KR c01kr = (C01KR) obj;
        return Intrinsics.areEqual(this.LIZ, c01kr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01kr.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallIndustryTabConfigModel(maxIndustryDequeueCount=");
        sb.append(this.LIZ);
        sb.append(", autoRefreshLeaveMallTime=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public C01KR() {
        this(4, 1800L);
    }

    public final int LIZIZ() {
        Integer num = this.LIZ;
        if (num != null) {
            return num.intValue();
        }
        return 4;
    }

    public C01KR(Integer num, Long l) {
        this.LIZ = num;
        this.LIZIZ = l;
    }
}
