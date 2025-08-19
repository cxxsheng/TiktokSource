package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s6y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1618530s6y {

    @SerializedName("from")
    public final String LIZ;

    @SerializedName("action")
    public final String LIZIZ;

    @SerializedName("anchor_product_id")
    public final String LIZJ;

    @SerializedName("group_purchase_card_params")
    public final C1618520s6x LIZLLL;

    @SerializedName("open_shelf_params")
    public final C01MD LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1618530s6y)) {
            return false;
        }
        C1618530s6y c1618530s6y = (C1618530s6y) obj;
        return Intrinsics.areEqual(this.LIZ, c1618530s6y.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1618530s6y.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1618530s6y.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1618530s6y.LIZLLL) && Intrinsics.areEqual(this.LJ, c1618530s6y.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C1618520s6x c1618520s6x = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1618520s6x == null ? 0 : c1618520s6x.hashCode())) * 31;
        C01MD c01md = this.LJ;
        return iHashCode4 + (c01md != null ? c01md.hashCode() : 0);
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

    public C1618530s6y() {
        this("", "", "", null, null);
    }

    public C1618530s6y(String str, String str2, String str3, C1618520s6x c1618520s6x, C01MD c01md) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = c1618520s6x;
        this.LJ = c01md;
    }
}
