package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01P0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01P0 {

    @SerializedName("is_enterprise_mode")
    public final Integer LIZ;

    @SerializedName("is_incentive_task_finished")
    public final Integer LIZIZ;

    @SerializedName("message_banner_incentive_show_count")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01P0)) {
            return false;
        }
        C01P0 c01p0 = (C01P0) obj;
        return Intrinsics.areEqual(this.LIZ, c01p0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01p0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01p0.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PushGuideExtraFeatures(isEnterpriseMode=");
        sb.append(this.LIZ);
        sb.append(", isIncentiveTaskFinished=");
        sb.append(this.LIZIZ);
        sb.append(", incentiveShowCount=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01P0() {
        this(0, 0, 0);
    }

    public C01P0(Integer num, Integer num2, Integer num3) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
    }
}
