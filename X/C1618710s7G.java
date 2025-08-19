package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s7G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1618710s7G {

    @SerializedName("anchor_product_id")
    public final String LIZ;

    @SerializedName("coupon_ids")
    public final String LIZIZ;

    @SerializedName("show_goods_detail_mp")
    public final C1618730s7I LIZJ;

    @SerializedName("show_goods_detail")
    public final C1618750s7K LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1618710s7G)) {
            return false;
        }
        C1618710s7G c1618710s7G = (C1618710s7G) obj;
        return Intrinsics.areEqual(this.LIZ, c1618710s7G.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1618710s7G.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1618710s7G.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1618710s7G.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1618730s7I c1618730s7I = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1618730s7I == null ? 0 : c1618730s7I.hashCode())) * 31;
        C1618750s7K c1618750s7K = this.LIZLLL;
        return iHashCode3 + (c1618750s7K != null ? c1618750s7K.hashCode() : 0);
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

    public final C1618750s7K LIZJ() {
        return this.LIZLLL;
    }

    public final C1618730s7I LIZLLL() {
        return this.LIZJ;
    }

    public C1618710s7G() {
        this("", "", null, null);
    }

    public C1618710s7G(String str, String str2, C1618730s7I c1618730s7I, C1618750s7K c1618750s7K) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = c1618730s7I;
        this.LIZLLL = c1618750s7K;
    }
}
