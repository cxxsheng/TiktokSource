package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OSH, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OSH {

    @SerializedName("success_toast")
    public final String LIZ;

    @SerializedName("failure_toast")
    public final String LIZIZ;

    @SerializedName("hide_default_toast")
    public final boolean LIZJ;

    @SerializedName("add_cart_from")
    public final String LIZLLL;

    @SerializedName("order_to_add_cart")
    public final boolean LJ;

    @SerializedName("goods_model")
    public C0OP6 LJFF;

    @SerializedName("extra_info")
    public Map<String, String> LJI;
    public final transient Object LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OSH)) {
            return false;
        }
        C0OSH c0osh = (C0OSH) obj;
        return Intrinsics.areEqual(this.LIZ, c0osh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0osh.LIZIZ) && this.LIZJ == c0osh.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0osh.LIZLLL) && this.LJ == c0osh.LJ && Intrinsics.areEqual(this.LJFF, c0osh.LJFF) && Intrinsics.areEqual(this.LJI, c0osh.LJI) && Intrinsics.areEqual(this.LJII, c0osh.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        C0OP6 c0op6 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (c0op6 == null ? 0 : c0op6.hashCode())) * 31;
        Map<String, String> map = this.LJI;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        Object obj = this.LJII;
        return iHashCode5 + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECBizParamsAddCartOpenPageList(successToast=");
        sb.append(this.LIZ);
        sb.append(", failureToast=");
        sb.append(this.LIZIZ);
        sb.append(", needHideDefaultToast=");
        sb.append(this.LIZJ);
        sb.append(", addCartFrom=");
        sb.append(this.LIZLLL);
        sb.append(", orderToAddCart=");
        sb.append(this.LJ);
        sb.append(", promotion=");
        sb.append(this.LJFF);
        sb.append(", extraInfo=");
        sb.append(this.LJI);
        sb.append(", btmModel=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C0OSH() {
        this(null, null, true, "", false, null, null, null);
    }

    public C0OSH(String str, String str2, boolean z, String str3, boolean z2, C0OP6 c0op6, Map<String, String> map, Object obj) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = str3;
        this.LJ = z2;
        this.LJFF = c0op6;
        this.LJI = map;
        this.LJII = obj;
    }
}
