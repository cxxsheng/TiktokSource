package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18ET, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18ET {

    @SerializedName("coupon_id")
    public final String LIZ;

    @SerializedName("toast")
    public final String LIZIZ;

    @SerializedName("biz_error_code")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18ET)) {
            return false;
        }
        C18ET c18et = (C18ET) obj;
        return Intrinsics.areEqual(this.LIZ, c18et.LIZ) && Intrinsics.areEqual(this.LIZIZ, c18et.LIZIZ) && this.LIZJ == c18et.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponData(couponId=");
        sb.append(this.LIZ);
        sb.append(", toast=");
        sb.append(this.LIZIZ);
        sb.append(", code=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C18ET() {
        this(null, null, 0);
    }

    public C18ET(String str, String str2, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
    }
}
