package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ru, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21073117Ru {

    @SerializedName("coupon_type")
    public final int LIZ;

    @SerializedName("coupon_id")
    public final long LIZIZ;

    @SerializedName("is_life_lottery")
    public final Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21073117Ru)) {
            return false;
        }
        C21073117Ru c21073117Ru = (C21073117Ru) obj;
        return this.LIZ == c21073117Ru.LIZ && this.LIZIZ == c21073117Ru.LIZIZ && Intrinsics.areEqual(this.LIZJ, c21073117Ru.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        Boolean bool = this.LIZJ;
        return i2 + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcommerceCoupon(couponType=");
        sb.append(this.LIZ);
        sb.append(", couponId=");
        sb.append(this.LIZIZ);
        sb.append(", isLifeLottery=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public C21073117Ru() {
        this(0, 0L, null);
    }

    public C21073117Ru(int i, long j, Boolean bool) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = bool;
    }
}
