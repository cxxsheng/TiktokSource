package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s75, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1618600s75 {

    @SerializedName("anchor_product_id")
    public final String LIZ;

    @SerializedName("show_goods_detail_mp")
    public final C1618610s76 LIZIZ;

    @SerializedName("show_goods_detail")
    public final C1618630s78 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1618600s75)) {
            return false;
        }
        C1618600s75 c1618600s75 = (C1618600s75) obj;
        return Intrinsics.areEqual(this.LIZ, c1618600s75.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1618600s75.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1618600s75.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C1618610s76 c1618610s76 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1618610s76 == null ? 0 : c1618610s76.hashCode())) * 31;
        C1618630s78 c1618630s78 = this.LIZJ;
        return iHashCode2 + (c1618630s78 != null ? c1618630s78.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenShelfParams(anchorProductId=");
        sb.append(this.LIZ);
        sb.append(", showGoodsDetailMp=");
        sb.append(this.LIZIZ);
        sb.append(", showGoodsDetail=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final C1618630s78 LIZIZ() {
        return this.LIZJ;
    }

    public final C1618610s76 LIZJ() {
        return this.LIZIZ;
    }

    public C1618600s75() {
        this("", null, null);
    }

    public C1618600s75(String str, C1618610s76 c1618610s76, C1618630s78 c1618630s78) {
        this.LIZ = str;
        this.LIZIZ = c1618610s76;
        this.LIZJ = c1618630s78;
    }
}
