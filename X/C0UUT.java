package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUT, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UUT {

    @SerializedName("async_load_dialog_bg")
    public final Boolean LIZ;

    @SerializedName("draw_coupon_in_outer")
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UUT)) {
            return false;
        }
        C0UUT c0uut = (C0UUT) obj;
        return Intrinsics.areEqual(this.LIZ, c0uut.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0uut.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(asyncLoadDialogBg=");
        sb.append(this.LIZ);
        sb.append(", drawCouponInOuter=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public C0UUT() {
        this(Boolean.FALSE, Boolean.FALSE);
    }

    public C0UUT(Boolean bool, Boolean bool2) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
    }
}
