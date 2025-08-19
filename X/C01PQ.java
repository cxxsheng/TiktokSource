package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01PQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01PQ {

    @SerializedName("component_id")
    public final String LIZ;

    @SerializedName("coupon_jump_schema")
    public final String LIZIZ;

    @SerializedName("main_feed_ecom_plan_id")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01PQ)) {
            return false;
        }
        C01PQ c01pq = (C01PQ) obj;
        return Intrinsics.areEqual(this.LIZ, c01pq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01pq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01pq.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Extra3(componentId=");
        sb.append(this.LIZ);
        sb.append(", couponJumpSchema=");
        sb.append(this.LIZIZ);
        sb.append(", mainFeedEcomPlanId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01PQ() {
        this(null, null, null);
    }

    public C01PQ(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
