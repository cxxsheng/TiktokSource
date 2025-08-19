package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18ES, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18ES {

    @SerializedName("coupon_id")
    public final String LIZ;

    @SerializedName("toast")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18ES)) {
            return false;
        }
        C18ES c18es = (C18ES) obj;
        return Intrinsics.areEqual(this.LIZ, c18es.LIZ) && Intrinsics.areEqual(this.LIZIZ, c18es.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponData(couponId=");
        sb.append(this.LIZ);
        sb.append(", toast=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public C18ES() {
        this(null, null);
    }

    public C18ES(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
