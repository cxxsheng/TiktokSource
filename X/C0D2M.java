package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D2M, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D2M {

    @SerializedName("product_id")
    public final String LIZ;

    @SerializedName("page_num")
    public final Integer LIZIZ;

    @SerializedName("page_name")
    public final String LIZJ;

    @SerializedName("cursor")
    public final String LIZLLL;

    @SerializedName("filters")
    public final String LJ;

    @SerializedName("author_id")
    public final String LJFF;

    @SerializedName("meta_param")
    public final String LJI;

    @SerializedName("item_id")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0D2M)) {
            return false;
        }
        C0D2M c0d2m = (C0D2M) obj;
        return Intrinsics.areEqual(this.LIZ, c0d2m.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0d2m.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0d2m.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0d2m.LIZLLL) && Intrinsics.areEqual(this.LJ, c0d2m.LJ) && Intrinsics.areEqual(this.LJFF, c0d2m.LJFF) && Intrinsics.areEqual(this.LJI, c0d2m.LJI) && Intrinsics.areEqual(this.LJII, c0d2m.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJII;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InflowCardListRequestParam(productId=");
        sb.append(this.LIZ);
        sb.append(", pageNum=");
        sb.append(this.LIZIZ);
        sb.append(", pageName=");
        sb.append(this.LIZJ);
        sb.append(", cursor=");
        sb.append(this.LIZLLL);
        sb.append(", filters=");
        sb.append(this.LJ);
        sb.append(", authorId=");
        sb.append(this.LJFF);
        sb.append(", metaParam=");
        sb.append(this.LJI);
        sb.append(", itemId=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0D2M() {
        this(null, null, "product_flow_page", null, null, null, null, null);
    }

    public C0D2M(String str, Integer num, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = str7;
    }
}
