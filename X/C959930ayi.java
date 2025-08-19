package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ayi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959930ayi {

    @SerializedName("nearby_full_diamond_req_ahead")
    public final Integer LIZ;

    @SerializedName("nearby_full_diamond_req_rx")
    public final Integer LIZIZ;

    @SerializedName("nearby_dual_diamond_req_rx")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C959930ayi)) {
            return false;
        }
        C959930ayi c959930ayi = (C959930ayi) obj;
        return Intrinsics.areEqual(this.LIZ, c959930ayi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c959930ayi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c959930ayi.LIZJ);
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
        sb.append("NearbyReqOptConfig(nearbyFullDiamondReqAhead=");
        sb.append(this.LIZ);
        sb.append(", nearbyFullDiamondReqRx=");
        sb.append(this.LIZIZ);
        sb.append(", nearbyDualDiamondReqRx=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public C959930ayi() {
        this(0, 0, 0);
    }

    public C959930ayi(Integer num, Integer num2, Integer num3) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
    }
}
