package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.coupon.CouponData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Ej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2125808Ej {

    @SerializedName("code")
    public final Integer LIZ;

    @SerializedName("msg")
    public final String LIZIZ;

    @SerializedName("data")
    public final CouponData LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2125808Ej)) {
            return false;
        }
        C2125808Ej c2125808Ej = (C2125808Ej) obj;
        return Intrinsics.areEqual(this.LIZ, c2125808Ej.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2125808Ej.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2125808Ej.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CouponData couponData = this.LIZJ;
        return iHashCode2 + (couponData != null ? couponData.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckCouponStatusResponse(code=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CouponData LIZ() {
        return this.LIZJ;
    }

    public C2125808Ej() {
        this(-1, "", null);
    }

    public C2125808Ej(Integer num, String str, CouponData couponData) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = couponData;
    }
}
