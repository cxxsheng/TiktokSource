package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s70, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1618550s70 {

    @SerializedName("from")
    public final String LIZ;

    @SerializedName("action")
    public final String LIZIZ;

    @SerializedName("anchor_product_id")
    public final String LIZJ;

    @SerializedName("group_purchase_card_params")
    public final C1618540s6z LIZLLL;

    @SerializedName("open_shelf_params")
    public final C01ME LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1618550s70)) {
            return false;
        }
        C1618550s70 c1618550s70 = (C1618550s70) obj;
        return Intrinsics.areEqual(this.LIZ, c1618550s70.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1618550s70.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1618550s70.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1618550s70.LIZLLL) && Intrinsics.areEqual(this.LJ, c1618550s70.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C1618540s6z c1618540s6z = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1618540s6z == null ? 0 : c1618540s6z.hashCode())) * 31;
        C01ME c01me = this.LJ;
        return iHashCode4 + (c01me != null ? c01me.hashCode() : 0);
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

    public C1618550s70() {
        this("", "", "", null, null);
    }

    public C1618550s70(String str, String str2, String str3, C1618540s6z c1618540s6z, C01ME c01me) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = c1618540s6z;
        this.LJ = c01me;
    }
}
