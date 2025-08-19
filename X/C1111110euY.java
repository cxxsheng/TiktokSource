package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0euY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1111110euY {

    @SerializedName("what_coupon")
    public final String LIZ;

    @SerializedName("coupon_desc")
    public final String LIZIZ;

    @SerializedName("discount_desc")
    public final String LIZJ;

    @SerializedName("coupon_meta_id")
    public final Long LIZLLL;

    @SerializedName("coupon_id")
    public final Long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1111110euY)) {
            return false;
        }
        C1111110euY c1111110euY = (C1111110euY) obj;
        return Intrinsics.areEqual(this.LIZ, c1111110euY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1111110euY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1111110euY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1111110euY.LIZLLL) && Intrinsics.areEqual(this.LJ, c1111110euY.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJ;
        return iHashCode4 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Coupon(couponUnit=");
        sb.append(this.LIZ);
        sb.append(", couponDesc=");
        sb.append(this.LIZIZ);
        sb.append(", couponValue=");
        sb.append(this.LIZJ);
        sb.append(", couponMetaId=");
        sb.append(this.LIZLLL);
        sb.append(", couponId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Long LIZIZ() {
        return this.LJ;
    }

    public final Long LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public C1111110euY() {
        this("", "", "", null, null);
    }

    public C1111110euY(String str, String str2, String str3, Long l, Long l2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = l;
        this.LJ = l2;
    }
}
