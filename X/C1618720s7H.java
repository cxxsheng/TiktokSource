package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s7H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1618720s7H {

    @SerializedName("anchor_product_id")
    public final String LIZ;

    @SerializedName("coupon_ids")
    public final String LIZIZ;

    @SerializedName("show_goods_detail_mp")
    public final C1618740s7J LIZJ;

    @SerializedName("show_goods_detail")
    public final C1618760s7L LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1618720s7H)) {
            return false;
        }
        C1618720s7H c1618720s7H = (C1618720s7H) obj;
        return Intrinsics.areEqual(this.LIZ, c1618720s7H.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1618720s7H.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1618720s7H.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1618720s7H.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1618740s7J c1618740s7J = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1618740s7J == null ? 0 : c1618740s7J.hashCode())) * 31;
        C1618760s7L c1618760s7L = this.LIZLLL;
        return iHashCode3 + (c1618760s7L != null ? c1618760s7L.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenShelfParams(anchorProductId=");
        sb.append(this.LIZ);
        sb.append(", couponIds=");
        sb.append(this.LIZIZ);
        sb.append(", showGoodsDetailMp=");
        sb.append(this.LIZJ);
        sb.append(", showGoodsDetail=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final C1618760s7L LIZJ() {
        return this.LIZLLL;
    }

    public final C1618740s7J LIZLLL() {
        return this.LIZJ;
    }

    public C1618720s7H() {
        this("", "", null, null);
    }

    public C1618720s7H(String str, String str2, C1618740s7J c1618740s7J, C1618760s7L c1618760s7L) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c1618740s7J;
        this.LIZLLL = c1618760s7L;
    }
}
