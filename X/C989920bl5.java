package X;

import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bl5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C989920bl5 {

    @SerializedName("load_cache_card_in_post")
    public final Integer LIZ;

    @SerializedName("load_cache_card_with_loading")
    public final Integer LIZIZ;

    @SerializedName("delay_init_nearby_pendant")
    public final Integer LIZJ;

    @SerializedName("delay_init_nearby_c2_back_top")
    public final Integer LIZLLL;

    @SerializedName("append_queries_mode")
    public final Integer LJ;

    @SerializedName("append_queries")
    public final C993140bqH[] LJFF;

    @SerializedName("use_cache_location")
    public final Integer LJI;

    @SerializedName("preload_diamond_loading_view")
    public final Integer LJII;

    @SerializedName("enable_work_thread_locate")
    public final Integer LJIIIIZZ;

    @SerializedName("preload_diamond_cache")
    public final Integer LJIIIZ;

    @SerializedName("mob_gecko_info_in_work_thread")
    public final Integer LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C989920bl5)) {
            return false;
        }
        C989920bl5 c989920bl5 = (C989920bl5) obj;
        return Intrinsics.areEqual(this.LIZ, c989920bl5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c989920bl5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c989920bl5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c989920bl5.LIZLLL) && Intrinsics.areEqual(this.LJ, c989920bl5.LJ) && Intrinsics.areEqual(this.LJFF, c989920bl5.LJFF) && Intrinsics.areEqual(this.LJI, c989920bl5.LJI) && Intrinsics.areEqual(this.LJII, c989920bl5.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c989920bl5.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c989920bl5.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c989920bl5.LJIIJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        C993140bqH[] c993140bqHArr = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c993140bqHArr == null ? 0 : Arrays.hashCode(c993140bqHArr))) * 31;
        Integer num6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (num9 == null ? 0 : num9.hashCode())) * 31;
        Integer num10 = this.LJIIJ;
        return iHashCode10 + (num10 != null ? num10.hashCode() : 0);
    }

    public final String toString() {
        return "GrouponPageTtiOptConfig(loadCacheCardInPost=" + this.LIZ + ", loadCacheCardWithLoading=" + this.LIZIZ + ", delayInitNearbyPendant=" + this.LIZJ + ", delayInitNearbyC2BackTop=" + this.LIZLLL + ", appendQueriesMode=" + this.LJ + ", appendQueries=" + Arrays.toString(this.LJFF) + ", useCacheLocation=" + this.LJI + ", preloadDiamondLoadingView=" + this.LJII + ", enableWorkThreadLocate=" + this.LJIIIIZZ + ", preloadDiamondCache=" + this.LJIIIZ + ", mobGeckoInfoInWorkThread=" + this.LJIIJ + ')';
    }

    public final C993140bqH[] LIZ() {
        return this.LJFF;
    }

    public final Integer LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final Integer LIZLLL() {
        return this.LIZJ;
    }

    public final Integer LJ() {
        return this.LJIIIIZZ;
    }

    public final Integer LJFF() {
        return this.LIZ;
    }

    public final Integer LJI() {
        return this.LIZIZ;
    }

    public final Integer LJII() {
        return this.LJIIJ;
    }

    public final Integer LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final Integer LJIIIZ() {
        return this.LJII;
    }

    public final Integer LJIIJ() {
        return this.LJI;
    }

    public C989920bl5() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public C989920bl5(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, C993140bqH[] c993140bqHArr, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = num5;
        this.LJFF = c993140bqHArr;
        this.LJI = num6;
        this.LJII = num7;
        this.LJIIIIZZ = num8;
        this.LJIIIZ = num9;
        this.LJIIJ = num10;
    }
}
