package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NaN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C600640NaN {

    @SerializedName("shop_score_style")
    public final C600700NaT LIZ;

    @SerializedName("flag_ship_style")
    public final C0A4D LIZIZ;

    @SerializedName("search_bar_style")
    public final C600100NYv LIZJ;

    @SerializedName("shop_selling_point_style")
    public final C600740NaX LIZLLL;

    @SerializedName("shop_living_viewers_style")
    public final C600750NaY LJ;

    @SerializedName("shop_selling_point_living_style")
    public final C600740NaX LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C600640NaN)) {
            return false;
        }
        C600640NaN c600640NaN = (C600640NaN) obj;
        return Intrinsics.areEqual(this.LIZ, c600640NaN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c600640NaN.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c600640NaN.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c600640NaN.LIZLLL) && Intrinsics.areEqual(this.LJ, c600640NaN.LJ) && Intrinsics.areEqual(this.LJFF, c600640NaN.LJFF);
    }

    public final int hashCode() {
        C600700NaT c600700NaT = this.LIZ;
        int iHashCode = (c600700NaT == null ? 0 : c600700NaT.hashCode()) * 31;
        C0A4D c0a4d = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c0a4d == null ? 0 : c0a4d.hashCode())) * 31;
        C600100NYv c600100NYv = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c600100NYv == null ? 0 : c600100NYv.hashCode())) * 31;
        C600740NaX c600740NaX = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c600740NaX == null ? 0 : c600740NaX.hashCode())) * 31;
        C600750NaY c600750NaY = this.LJ;
        int iHashCode5 = (iHashCode4 + (c600750NaY == null ? 0 : c600750NaY.hashCode())) * 31;
        C600740NaX c600740NaX2 = this.LJFF;
        return iHashCode5 + (c600740NaX2 != null ? c600740NaX2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeaderStyleConfig(shopScoreInfo=");
        sb.append(this.LIZ);
        sb.append(", awemeFlagshipShopStyle=");
        sb.append(this.LIZIZ);
        sb.append(", searchBarConfig=");
        sb.append(this.LIZJ);
        sb.append(", shopSellingPointStyle=");
        sb.append(this.LIZLLL);
        sb.append(", shopLiveViewersStyle=");
        sb.append(this.LJ);
        sb.append(", shopSellingPointLivingStyle=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C600100NYv LIZ() {
        return this.LIZJ;
    }

    public final C600700NaT LIZIZ() {
        return this.LIZ;
    }

    public final C600740NaX LIZJ() {
        return this.LJFF;
    }

    public final C600740NaX LIZLLL() {
        return this.LIZLLL;
    }

    public C600640NaN() {
        this(null, null, null, null, null, null);
    }

    public C600640NaN(C600700NaT c600700NaT, C0A4D c0a4d, C600100NYv c600100NYv, C600740NaX c600740NaX, C600750NaY c600750NaY, C600740NaX c600740NaX2) {
        this.LIZ = c600700NaT;
        this.LIZIZ = c0a4d;
        this.LIZJ = c600100NYv;
        this.LIZLLL = c600740NaX;
        this.LJ = c600750NaY;
        this.LJFF = c600740NaX2;
    }
}
