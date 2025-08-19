package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bsy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994810bsy {

    @SerializedName("use_new_draw_coupon_framework")
    public final Number LIZ;

    @SerializedName("coupon_visible_event_opt")
    public final Number LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C994810bsy)) {
            return false;
        }
        C994810bsy c994810bsy = (C994810bsy) obj;
        return Intrinsics.areEqual(this.LIZ, c994810bsy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c994810bsy.LIZIZ);
    }

    public final int hashCode() {
        Number number = this.LIZ;
        int iHashCode = (number == null ? 0 : number.hashCode()) * 31;
        Number number2 = this.LIZIZ;
        return iHashCode + (number2 != null ? number2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(useNewDrawCouponFramework=");
        sb.append(this.LIZ);
        sb.append(", couponVisibleEventOpt=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Number LIZ() {
        return this.LIZIZ;
    }

    public final Number LIZIZ() {
        return this.LIZ;
    }

    public C994810bsy() {
        this(0, 0);
    }

    public C994810bsy(Number number, Number number2) {
        this.LIZ = number;
        this.LIZIZ = number2;
    }
}
