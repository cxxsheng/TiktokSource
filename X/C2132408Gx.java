package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Gx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2132408Gx {

    @SerializedName("coupon_meta_id")
    public final Long LIZ;

    @SerializedName("coupon_id")
    public final List<Long> LIZIZ;

    @SerializedName("error_code")
    public final Long LIZJ;

    @SerializedName("error_msg")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2132408Gx)) {
            return false;
        }
        C2132408Gx c2132408Gx = (C2132408Gx) obj;
        return Intrinsics.areEqual(this.LIZ, c2132408Gx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2132408Gx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2132408Gx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2132408Gx.LIZLLL);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        List<Long> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApplyCouponMetaRespItem(couponMetaId=");
        sb.append(this.LIZ);
        sb.append(", list=");
        sb.append(this.LIZIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZJ);
        sb.append(", errorMsg=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public C2132408Gx() {
        this(null, null, null, null);
    }

    public C2132408Gx(Long l, List<Long> list, Long l2, String str) {
        this.LIZ = l;
        this.LIZIZ = list;
        this.LIZJ = l2;
        this.LIZLLL = str;
    }
}
