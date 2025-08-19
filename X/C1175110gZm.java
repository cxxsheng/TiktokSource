package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gZm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1175110gZm {

    @SerializedName("goods")
    public final String LIZ;

    @SerializedName("ecom_live")
    public final String LIZIZ;

    @SerializedName("new_product")
    public final String LIZJ;

    @SerializedName("ecom_on_sale")
    public final String LIZLLL;

    @SerializedName("shop")
    public final String LJ;

    @SerializedName("instant")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1175110gZm)) {
            return false;
        }
        C1175110gZm c1175110gZm = (C1175110gZm) obj;
        return Intrinsics.areEqual(this.LIZ, c1175110gZm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1175110gZm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1175110gZm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1175110gZm.LIZLLL) && Intrinsics.areEqual(this.LJ, c1175110gZm.LJ) && Intrinsics.areEqual(this.LJFF, c1175110gZm.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECSearchResultBtmConfig(allBtm=");
        sb.append(this.LIZ);
        sb.append(", liveBtm=");
        sb.append(this.LIZIZ);
        sb.append(", newProductBtm=");
        sb.append(this.LIZJ);
        sb.append(", saleBtm=");
        sb.append(this.LIZLLL);
        sb.append(", shopBtm=");
        sb.append(this.LJ);
        sb.append(", instantBtm=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJ;
    }

    public C1175110gZm() {
        this(null, null, null, null, null, null);
    }

    public C1175110gZm(String str, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
    }
}
