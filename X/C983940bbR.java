package X;

import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabInfo;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabItemConfig;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bbR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C983940bbR {

    @SerializedName("pre_render_enable")
    public final boolean LIZ;

    @SerializedName("shared_view_pool")
    public final boolean LIZIZ;

    @SerializedName("recycler_view_pool_size")
    public final int LIZJ;

    @SerializedName("load_screen_card")
    public final boolean LIZLLL;

    @SerializedName("diamond_render_opt")
    public final boolean LJ;

    @SerializedName("tab_preload")
    public final boolean LJFF;

    @SerializedName("lazy_load_opt")
    public final boolean LJI;

    @SerializedName("component_opt")
    public final boolean LJII;

    @SerializedName("view_preload")
    public final boolean LJIIIIZZ;

    @SerializedName("multi_tab_info")
    public final List<FeedTabInfo> LJIIIZ;

    @SerializedName("view_pool_opt")
    public final boolean LJIIJ;

    @SerializedName("feed_item_config_list")
    public final List<FeedTabItemConfig> LJIIJJI;

    @SerializedName("custom_view_preload")
    public final boolean LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C983940bbR)) {
            return false;
        }
        C983940bbR c983940bbR = (C983940bbR) obj;
        return this.LIZ == c983940bbR.LIZ && this.LIZIZ == c983940bbR.LIZIZ && this.LIZJ == c983940bbR.LIZJ && this.LIZLLL == c983940bbR.LIZLLL && this.LJ == c983940bbR.LJ && this.LJFF == c983940bbR.LJFF && this.LJI == c983940bbR.LJI && this.LJII == c983940bbR.LJII && this.LJIIIIZZ == c983940bbR.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c983940bbR.LJIIIZ) && this.LJIIJ == c983940bbR.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c983940bbR.LJIIJJI) && this.LJIIL == c983940bbR.LJIIL;
    }

    public final int hashCode() {
        int i = (((((((((((((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        List<FeedTabInfo> list = this.LJIIIZ;
        int iHashCode = (((i + (list == null ? 0 : list.hashCode())) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31;
        List<FeedTabItemConfig> list2 = this.LJIIJJI;
        return ((iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31) + (this.LJIIL ? 1231 : 1237);
    }

    public final String toString() {
        return "NearbyC2MultiTabOptConfig(preRenderEnable=" + this.LIZ + ", sharedViewPool=" + this.LIZIZ + ", recyclerViewPoolSize=" + this.LIZJ + ", loadScreenCard=" + this.LIZLLL + ", diamondRenderOpt=" + this.LJ + ", tabPreload=" + this.LJFF + ", lazyLoadOpt=" + this.LJI + ", componentOpt=" + this.LJII + ", viewPreload=" + this.LJIIIIZZ + ", multiTabInfo=" + this.LJIIIZ + ", viewPoolOpt=" + this.LJIIJ + ", feedTabItemConfig=" + this.LJIIJJI + ", customViewPreload=" + this.LJIIL + ')';
    }

    public final boolean LIZ() {
        return this.LJII;
    }

    public final boolean LIZIZ() {
        return this.LJIIL;
    }

    public final List<FeedTabItemConfig> LIZJ() {
        return this.LJIIJJI;
    }

    public final boolean LIZLLL() {
        return this.LJI;
    }

    public final boolean LJ() {
        return this.LIZLLL;
    }

    public final List<FeedTabInfo> LJFF() {
        return this.LJIIIZ;
    }

    public final boolean LJI() {
        return this.LIZ;
    }

    public final int LJII() {
        return this.LIZJ;
    }

    public final boolean LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final boolean LJIIIZ() {
        return this.LJFF;
    }

    public final boolean LJIIJ() {
        return this.LJIIJ;
    }

    public final boolean LJIIJJI() {
        return this.LJIIIIZZ;
    }

    public C983940bbR() {
        this(true, false, 10, false, true, false, false, false, false, null, false, null, false);
    }

    public C983940bbR(boolean z, boolean z2, int i, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, List<FeedTabInfo> list, boolean z9, List<FeedTabItemConfig> list2, boolean z10) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = z5;
        this.LJI = z6;
        this.LJII = z7;
        this.LJIIIIZZ = z8;
        this.LJIIIZ = list;
        this.LJIIJ = z9;
        this.LJIIJJI = list2;
        this.LJIIL = z10;
    }
}
