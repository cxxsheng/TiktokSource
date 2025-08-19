package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s74, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1618590s74 {

    @SerializedName("show_goods_detail")
    public final C1618630s78 LIZ;

    @SerializedName("auto_open_live_life_shelf")
    public final Boolean LIZIZ;

    @SerializedName("auto_open_live_life_anchor_shelf")
    public final Boolean LIZJ;

    @SerializedName("show_goods_detail_mp")
    public final C1618610s76 LIZLLL;

    @SerializedName("auto_open_live_life_shelf_tracker")
    public final C1618640s79 LJ;

    @SerializedName("auto_open_live_life_shelf_params")
    public final C1618600s75 LJFF;

    @SerializedName("preview_params")
    public final C1618500s6v LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1618590s74)) {
            return false;
        }
        C1618590s74 c1618590s74 = (C1618590s74) obj;
        return Intrinsics.areEqual(this.LIZ, c1618590s74.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1618590s74.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1618590s74.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1618590s74.LIZLLL) && Intrinsics.areEqual(this.LJ, c1618590s74.LJ) && Intrinsics.areEqual(this.LJFF, c1618590s74.LJFF) && Intrinsics.areEqual(this.LJI, c1618590s74.LJI);
    }

    public final int hashCode() {
        C1618630s78 c1618630s78 = this.LIZ;
        int iHashCode = (c1618630s78 == null ? 0 : c1618630s78.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        C1618610s76 c1618610s76 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1618610s76 == null ? 0 : c1618610s76.hashCode())) * 31;
        C1618640s79 c1618640s79 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1618640s79 == null ? 0 : c1618640s79.hashCode())) * 31;
        C1618600s75 c1618600s75 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1618600s75 == null ? 0 : c1618600s75.hashCode())) * 31;
        C1618500s6v c1618500s6v = this.LJI;
        return iHashCode6 + (c1618500s6v != null ? c1618500s6v.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalLifeParam(showGoodsDetail=");
        sb.append(this.LIZ);
        sb.append(", showShelf=");
        sb.append(this.LIZIZ);
        sb.append(", showAnchorShelf=");
        sb.append(this.LIZJ);
        sb.append(", showGoodsDetailMp=");
        sb.append(this.LIZLLL);
        sb.append(", autoOpenLiveLifeShelfTracker=");
        sb.append(this.LJ);
        sb.append(", autoOpenShelfParams=");
        sb.append(this.LJFF);
        sb.append(", previewParams=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1618640s79 LIZ() {
        return this.LJ;
    }

    public final C1618600s75 LIZIZ() {
        return this.LJFF;
    }

    public final C1618500s6v LIZJ() {
        return this.LJI;
    }

    public final Boolean LIZLLL() {
        return this.LIZJ;
    }

    public final C1618630s78 LJ() {
        return this.LIZ;
    }

    public final C1618610s76 LJFF() {
        return this.LIZLLL;
    }

    public final Boolean LJI() {
        return this.LIZIZ;
    }

    public C1618590s74() {
        this(null, Boolean.FALSE, Boolean.FALSE, null, null, null, null);
    }

    public C1618590s74(C1618630s78 c1618630s78, Boolean bool, Boolean bool2, C1618610s76 c1618610s76, C1618640s79 c1618640s79, C1618600s75 c1618600s75, C1618500s6v c1618500s6v) {
        this.LIZ = c1618630s78;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
        this.LIZLLL = c1618610s76;
        this.LJ = c1618640s79;
        this.LJFF = c1618600s75;
        this.LJI = c1618500s6v;
    }
}
