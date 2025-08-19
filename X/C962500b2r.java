package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b2r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962500b2r {

    @SerializedName("ec_request_order_opt_enable")
    public final Integer LIZ;

    @SerializedName("ec_get_color_context_opt_enable")
    public final Integer LIZIZ;

    @SerializedName("ec_load_more_opt_enable")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C962500b2r)) {
            return false;
        }
        C962500b2r c962500b2r = (C962500b2r) obj;
        return Intrinsics.areEqual(this.LIZ, c962500b2r.LIZ) && Intrinsics.areEqual(this.LIZIZ, c962500b2r.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c962500b2r.LIZJ);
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
        sb.append("SearchTaskConfig(requestEnable=");
        sb.append(this.LIZ);
        sb.append(", uiModeContextOptEnable=");
        sb.append(this.LIZIZ);
        sb.append(", delayLoadMoreOptEnable=");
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

    public C962500b2r() {
        this(0, 0, 0);
    }

    public C962500b2r(Integer num, Integer num2, Integer num3) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
    }
}
