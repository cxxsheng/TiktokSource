package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OSG, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OSG {

    @SerializedName("success_toast")
    public final String LIZ;

    @SerializedName("failure_toast")
    public final String LIZIZ;

    @SerializedName("hide_default_toast")
    public final boolean LIZJ;

    @SerializedName("add_cart_from")
    public final String LIZLLL;

    @SerializedName("jump_schema")
    public final String LJ;

    @SerializedName("order_to_add_cart")
    public final boolean LJFF;

    @SerializedName("goods_model")
    public C0OP6 LJI;

    @SerializedName("extra_info")
    public Map<String, String> LJII;
    public final transient Object LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OSG)) {
            return false;
        }
        C0OSG c0osg = (C0OSG) obj;
        return Intrinsics.areEqual(this.LIZ, c0osg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0osg.LIZIZ) && this.LIZJ == c0osg.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0osg.LIZLLL) && Intrinsics.areEqual(this.LJ, c0osg.LJ) && this.LJFF == c0osg.LJFF && Intrinsics.areEqual(this.LJI, c0osg.LJI) && Intrinsics.areEqual(this.LJII, c0osg.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0osg.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        C0OP6 c0op6 = this.LJI;
        int iHashCode5 = (iHashCode4 + (c0op6 == null ? 0 : c0op6.hashCode())) * 31;
        Map<String, String> map = this.LJII;
        int iHashCode6 = (iHashCode5 + (map == null ? 0 : map.hashCode())) * 31;
        Object obj = this.LJIIIIZZ;
        return iHashCode6 + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECBizParamsAddCartJump(successToast=");
        sb.append(this.LIZ);
        sb.append(", failureToast=");
        sb.append(this.LIZIZ);
        sb.append(", needHideDefaultToast=");
        sb.append(this.LIZJ);
        sb.append(", addCartFrom=");
        sb.append(this.LIZLLL);
        sb.append(", jumpSchema=");
        sb.append(this.LJ);
        sb.append(", orderToAddCart=");
        sb.append(this.LJFF);
        sb.append(", promotion=");
        sb.append(this.LJI);
        sb.append(", extraInfo=");
        sb.append(this.LJII);
        sb.append(", btmModel=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public C0OSG() {
        this(null, null, true, "", "", false, null, null, null);
    }

    public C0OSG(String str, String str2, boolean z, String str3, String str4, boolean z2, C0OP6 c0op6, Map<String, String> map, Object obj) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = z2;
        this.LJI = c0op6;
        this.LJII = map;
        this.LJIIIIZZ = obj;
    }
}
