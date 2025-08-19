package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NpU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C610010NpU {

    @SerializedName("coupon_list")
    public final List<C611120NrH> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C610010NpU) && Intrinsics.areEqual(this.LIZ, ((C610010NpU) obj).LIZ);
    }

    public final int hashCode() {
        List<C611120NrH> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowCouponItemDTO(couponList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C611120NrH> LIZ() {
        return this.LIZ;
    }

    public C610010NpU() {
        this(null);
    }

    public C610010NpU(List<C611120NrH> list) {
        this.LIZ = list;
    }
}
