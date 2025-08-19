package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s6v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1618500s6v {

    @SerializedName("from")
    public final String LIZ;

    @SerializedName("action")
    public final String LIZIZ;

    @SerializedName("anchor_product_id")
    public final String LIZJ;

    @SerializedName("group_purchase_card_params")
    public final C1618510s6w LIZLLL;

    @SerializedName("open_shelf_params")
    public final C01MF LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1618500s6v)) {
            return false;
        }
        C1618500s6v c1618500s6v = (C1618500s6v) obj;
        return Intrinsics.areEqual(this.LIZ, c1618500s6v.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1618500s6v.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1618500s6v.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1618500s6v.LIZLLL) && Intrinsics.areEqual(this.LJ, c1618500s6v.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C1618510s6w c1618510s6w = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1618510s6w == null ? 0 : c1618510s6w.hashCode())) * 31;
        C01MF c01mf = this.LJ;
        return iHashCode4 + (c01mf != null ? c01mf.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewParams(from=");
        sb.append(this.LIZ);
        sb.append(", action=");
        sb.append(this.LIZIZ);
        sb.append(", anchorProductId=");
        sb.append(this.LIZJ);
        sb.append(", groupPurchaseCardParams=");
        sb.append(this.LIZLLL);
        sb.append(", openShelfParams=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final C1618510s6w LIZJ() {
        return this.LIZLLL;
    }

    public final C01MF LIZLLL() {
        return this.LJ;
    }

    public C1618500s6v() {
        this("", "", "", null, null);
    }

    public C1618500s6v(String str, String str2, String str3, C1618510s6w c1618510s6w, C01MF c01mf) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = c1618510s6w;
        this.LJ = c01mf;
    }
}
