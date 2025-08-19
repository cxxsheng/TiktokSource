package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18EX, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18EX {

    @SerializedName("amount")
    public final String LIZ;

    @SerializedName("coupon_meta_id")
    public final String LIZIZ;

    @SerializedName("coupon_id")
    public final String LIZJ;

    @SerializedName("toast")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18EX)) {
            return false;
        }
        C18EX c18ex = (C18EX) obj;
        return Intrinsics.areEqual(this.LIZ, c18ex.LIZ) && Intrinsics.areEqual(this.LIZIZ, c18ex.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c18ex.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c18ex.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponData(amount=");
        sb.append(this.LIZ);
        sb.append(", couponMetaId=");
        sb.append(this.LIZIZ);
        sb.append(", couponId=");
        sb.append(this.LIZJ);
        sb.append(", toast=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public C18EX() {
        this(null, null, null, null);
    }

    public C18EX(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
