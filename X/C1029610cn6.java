package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cn6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1029610cn6 {

    @SerializedName("shop_id")
    public String LIZ;

    @SerializedName("store_id")
    public String LIZIZ;

    @SerializedName("sub_product_id")
    public String LIZJ;

    @SerializedName("is_fallback")
    public String LIZLLL;

    @SerializedName("author_id")
    public String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1029610cn6)) {
            return false;
        }
        C1029610cn6 c1029610cn6 = (C1029610cn6) obj;
        return Intrinsics.areEqual(this.LIZ, c1029610cn6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1029610cn6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1029610cn6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1029610cn6.LIZLLL) && Intrinsics.areEqual(this.LJ, c1029610cn6.LJ);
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
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorQueryExtra(shopId=");
        sb.append(this.LIZ);
        sb.append(", storeId=");
        sb.append(this.LIZIZ);
        sb.append(", subProductId=");
        sb.append(this.LIZJ);
        sb.append(", isFallback=");
        sb.append(this.LIZLLL);
        sb.append(", authorId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1029610cn6() {
        this(null, null, null, "", null);
    }

    public C1029610cn6(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
