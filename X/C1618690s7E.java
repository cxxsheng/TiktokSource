package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s7E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1618690s7E {

    @SerializedName("show_goods_detail")
    public final C1618750s7K LIZ;

    @SerializedName("auto_open_live_life_shelf")
    public final Boolean LIZIZ;

    @SerializedName("auto_open_live_life_anchor_shelf")
    public final Boolean LIZJ;

    @SerializedName("show_goods_detail_mp")
    public final C1618730s7I LIZLLL;

    @SerializedName("auto_open_live_life_shelf_tracker")
    public final C1618770s7M LJ;

    @SerializedName("auto_open_live_life_shelf_params")
    public final C1618710s7G LJFF;

    @SerializedName("preview_params")
    public final C1618530s6y LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1618690s7E)) {
            return false;
        }
        C1618690s7E c1618690s7E = (C1618690s7E) obj;
        return Intrinsics.areEqual(this.LIZ, c1618690s7E.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1618690s7E.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1618690s7E.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1618690s7E.LIZLLL) && Intrinsics.areEqual(this.LJ, c1618690s7E.LJ) && Intrinsics.areEqual(this.LJFF, c1618690s7E.LJFF) && Intrinsics.areEqual(this.LJI, c1618690s7E.LJI);
    }

    public final int hashCode() {
        C1618750s7K c1618750s7K = this.LIZ;
        int iHashCode = (c1618750s7K == null ? 0 : c1618750s7K.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        C1618730s7I c1618730s7I = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1618730s7I == null ? 0 : c1618730s7I.hashCode())) * 31;
        C1618770s7M c1618770s7M = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1618770s7M == null ? 0 : c1618770s7M.hashCode())) * 31;
        C1618710s7G c1618710s7G = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1618710s7G == null ? 0 : c1618710s7G.hashCode())) * 31;
        C1618530s6y c1618530s6y = this.LJI;
        return iHashCode6 + (c1618530s6y != null ? c1618530s6y.hashCode() : 0);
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

    public final C1618770s7M LIZ() {
        return this.LJ;
    }

    public final C1618710s7G LIZIZ() {
        return this.LJFF;
    }

    public final Boolean LIZJ() {
        return this.LIZJ;
    }

    public final C1618750s7K LIZLLL() {
        return this.LIZ;
    }

    public final C1618730s7I LJ() {
        return this.LIZLLL;
    }

    public final Boolean LJFF() {
        return this.LIZIZ;
    }

    public C1618690s7E() {
        this(null, Boolean.FALSE, Boolean.FALSE, null, null, null, null);
    }

    public C1618690s7E(C1618750s7K c1618750s7K, Boolean bool, Boolean bool2, C1618730s7I c1618730s7I, C1618770s7M c1618770s7M, C1618710s7G c1618710s7G, C1618530s6y c1618530s6y) {
        this.LIZ = c1618750s7K;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
        this.LIZLLL = c1618730s7I;
        this.LJ = c1618770s7M;
        this.LJFF = c1618710s7G;
        this.LJI = c1618530s6y;
    }
}
