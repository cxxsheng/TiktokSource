package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s7F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1618700s7F {

    @SerializedName("show_goods_detail")
    public final C1618760s7L LIZ;

    @SerializedName("auto_open_live_life_shelf")
    public final Boolean LIZIZ;

    @SerializedName("auto_open_live_life_anchor_shelf")
    public final Boolean LIZJ;

    @SerializedName("show_goods_detail_mp")
    public final C1618740s7J LIZLLL;

    @SerializedName("auto_open_live_life_shelf_tracker")
    public final C1618780s7N LJ;

    @SerializedName("auto_open_live_life_shelf_params")
    public final C1618720s7H LJFF;

    @SerializedName("preview_params")
    public final C1618550s70 LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1618700s7F)) {
            return false;
        }
        C1618700s7F c1618700s7F = (C1618700s7F) obj;
        return Intrinsics.areEqual(this.LIZ, c1618700s7F.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1618700s7F.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1618700s7F.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1618700s7F.LIZLLL) && Intrinsics.areEqual(this.LJ, c1618700s7F.LJ) && Intrinsics.areEqual(this.LJFF, c1618700s7F.LJFF) && Intrinsics.areEqual(this.LJI, c1618700s7F.LJI);
    }

    public final int hashCode() {
        C1618760s7L c1618760s7L = this.LIZ;
        int iHashCode = (c1618760s7L == null ? 0 : c1618760s7L.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        C1618740s7J c1618740s7J = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1618740s7J == null ? 0 : c1618740s7J.hashCode())) * 31;
        C1618780s7N c1618780s7N = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1618780s7N == null ? 0 : c1618780s7N.hashCode())) * 31;
        C1618720s7H c1618720s7H = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1618720s7H == null ? 0 : c1618720s7H.hashCode())) * 31;
        C1618550s70 c1618550s70 = this.LJI;
        return iHashCode6 + (c1618550s70 != null ? c1618550s70.hashCode() : 0);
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

    public final C1618780s7N LIZ() {
        return this.LJ;
    }

    public final C1618720s7H LIZIZ() {
        return this.LJFF;
    }

    public final Boolean LIZJ() {
        return this.LIZJ;
    }

    public final C1618760s7L LIZLLL() {
        return this.LIZ;
    }

    public final C1618740s7J LJ() {
        return this.LIZLLL;
    }

    public final Boolean LJFF() {
        return this.LIZIZ;
    }

    public C1618700s7F() {
        this(null, Boolean.FALSE, Boolean.FALSE, null, null, null, null);
    }

    public C1618700s7F(C1618760s7L c1618760s7L, Boolean bool, Boolean bool2, C1618740s7J c1618740s7J, C1618780s7N c1618780s7N, C1618720s7H c1618720s7H, C1618550s70 c1618550s70) {
        this.LIZ = c1618760s7L;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
        this.LIZLLL = c1618740s7J;
        this.LJ = c1618780s7N;
        this.LJFF = c1618720s7H;
        this.LJI = c1618550s70;
    }
}
