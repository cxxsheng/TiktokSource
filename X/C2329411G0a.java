package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G0a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2329411G0a {

    @SerializedName("is_order_card")
    public final String LIZ;

    @SerializedName("icon_type")
    public final String LIZIZ;

    @SerializedName("icon_is_repeat")
    public final boolean LIZJ;

    @SerializedName("shop_id")
    public final String LIZLLL;

    @SerializedName("product_count")
    public final Integer LJ;

    @SerializedName("store_type")
    public final String LJFF;

    @SerializedName("display_order")
    public final Integer LJI;

    @SerializedName("is_promotion_icon")
    public final boolean LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2329411G0a)) {
            return false;
        }
        C2329411G0a c2329411G0a = (C2329411G0a) obj;
        return Intrinsics.areEqual(this.LIZ, c2329411G0a.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2329411G0a.LIZIZ) && this.LIZJ == c2329411G0a.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2329411G0a.LIZLLL) && Intrinsics.areEqual(this.LJ, c2329411G0a.LJ) && Intrinsics.areEqual(this.LJFF, c2329411G0a.LJFF) && Intrinsics.areEqual(this.LJI, c2329411G0a.LJI) && this.LJII == c2329411G0a.LJII;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.LJI;
        return ((iHashCode5 + (num2 != null ? num2.hashCode() : 0)) * 31) + (this.LJII ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECExtraMessage(isOrder=");
        sb.append(this.LIZ);
        sb.append(", iconType=");
        sb.append(this.LIZIZ);
        sb.append(", iconIsRepeat=");
        sb.append(this.LIZJ);
        sb.append(", shopId=");
        sb.append(this.LIZLLL);
        sb.append(", productCount=");
        sb.append(this.LJ);
        sb.append(", storeType=");
        sb.append(this.LJFF);
        sb.append(", displayOrder=");
        sb.append(this.LJI);
        sb.append(", isPromotionIcon=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final boolean LJFF() {
        return this.LJII;
    }

    public C2329411G0a() {
        this(null, null, false, null, null, null, null, false);
    }

    public C2329411G0a(String str, String str2, boolean z, String str3, Integer num, String str4, Integer num2, boolean z2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = str3;
        this.LJ = num;
        this.LJFF = str4;
        this.LJI = num2;
        this.LJII = z2;
    }
}
