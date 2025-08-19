package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NFN, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NFN {

    @SerializedName("xtab_ai_prefetch_enable")
    public final Integer LIZ;

    @SerializedName("ai_prefetch_allow_fail_count")
    public final Integer LIZIZ;

    @SerializedName("xtab_api_result_valid_dur")
    public final Long LIZJ;

    @SerializedName("ec_mall_preload_first_screen_image")
    public final boolean LIZLLL;

    @SerializedName("ec_mall_preload_loadmore_image")
    public final boolean LJ;

    @SerializedName("pre_connect_domain")
    public final List<String> LJFF;

    @SerializedName("pre_connect_interval")
    public final Long LJI;

    @SerializedName("na_image_preload")
    public final boolean LJII;

    @SerializedName("na_load_more_image_preload")
    public final boolean LJIIIIZZ;

    @SerializedName("immediately_load_more_image")
    public final boolean LJIIIZ;

    @SerializedName("slide_load_image_num")
    public final int LJIIJ;

    @SerializedName("great_promotion_image_preload")
    public final boolean LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NFN)) {
            return false;
        }
        C0NFN c0nfn = (C0NFN) obj;
        return Intrinsics.areEqual(this.LIZ, c0nfn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0nfn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0nfn.LIZJ) && this.LIZLLL == c0nfn.LIZLLL && this.LJ == c0nfn.LJ && Intrinsics.areEqual(this.LJFF, c0nfn.LJFF) && Intrinsics.areEqual(this.LJI, c0nfn.LJI) && this.LJII == c0nfn.LJII && this.LJIIIIZZ == c0nfn.LJIIIIZZ && this.LJIIIZ == c0nfn.LJIIIZ && this.LJIIJ == c0nfn.LJIIJ && this.LJIIJJI == c0nfn.LJIIJJI;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (((((iHashCode2 + (l == null ? 0 : l.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        List<String> list = this.LJFF;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Long l2 = this.LJI;
        return ((((((((((iHashCode4 + (l2 != null ? l2.hashCode() : 0)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + this.LJIIJ) * 31) + (this.LJIIJJI ? 1231 : 1237);
    }

    public final String toString() {
        return "ECPrefetchConfig(xTabAIPrefetch=" + this.LIZ + ", xTabAIPrefetchAllowFailCount=" + this.LIZIZ + ", xTabAIPrefetchResultValidDur=" + this.LIZJ + ", ecMallPreloadImage=" + this.LIZLLL + ", loadMorePreloadImage=" + this.LJ + ", preConnectDomain=" + this.LJFF + ", preConnectIntervalTime=" + this.LJI + ", naImagePreload=" + this.LJII + ", naLoadMoreImagePreload=" + this.LJIIIIZZ + ", immediateLoadMoreImage=" + this.LJIIIZ + ", slideLoadImageNum=" + this.LJIIJ + ", greatPromotionImagePreload=" + this.LJIIJJI + ')';
    }

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LJIIJJI;
    }

    public final boolean LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LJII;
    }

    public final boolean LJ() {
        return this.LJIIIIZZ;
    }

    public final List<String> LJFF() {
        return this.LJFF;
    }

    public final Long LJI() {
        return this.LJI;
    }

    public final int LJII() {
        return this.LJIIJ;
    }

    public final Integer LJIIIIZZ() {
        return this.LIZ;
    }

    public final Integer LJIIIZ() {
        return this.LIZIZ;
    }

    public final Long LJIIJ() {
        return this.LIZJ;
    }

    public C0NFN() {
        this(null, null, null, false, false, new ArrayList(), null, false, false, false, -1, false);
    }

    public C0NFN(Integer num, Integer num2, Long l, boolean z, boolean z2, List<String> list, Long l2, boolean z3, boolean z4, boolean z5, int i, boolean z6) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = l;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = list;
        this.LJI = l2;
        this.LJII = z3;
        this.LJIIIIZZ = z4;
        this.LJIIIZ = z5;
        this.LJIIJ = i;
        this.LJIIJJI = z6;
    }
}
