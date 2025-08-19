package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967660bBB {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("enable_promote_gapworker_shoot")
    public final int LIZIZ;

    @SerializedName("prerender_strategy")
    public final int LIZJ;

    @SerializedName("prerender_pool_size")
    public final int LIZLLL;

    @SerializedName("cache_pool_size")
    public final int LJ;

    @SerializedName("cache_pool_max_size")
    public final int LJFF;

    @SerializedName("support_card_tag")
    public final List<C967680bBD> LJI;

    @SerializedName("enable_prerender_after_scrolled")
    public final int LJII;

    @SerializedName("forbid_scenes")
    public final List<Integer> LJIIIIZZ;

    @SerializedName("enable_bug_fix")
    public final int LJIIIZ;

    @SerializedName("prerender_timing_opt")
    public final int LJIIJ;

    @SerializedName("enable_preload_covers")
    public final int LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967660bBB)) {
            return false;
        }
        C967660bBB c967660bBB = (C967660bBB) obj;
        return this.LIZ == c967660bBB.LIZ && this.LIZIZ == c967660bBB.LIZIZ && this.LIZJ == c967660bBB.LIZJ && this.LIZLLL == c967660bBB.LIZLLL && this.LJ == c967660bBB.LJ && this.LJFF == c967660bBB.LJFF && Intrinsics.areEqual(this.LJI, c967660bBB.LJI) && this.LJII == c967660bBB.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c967660bBB.LJIIIIZZ) && this.LJIIIZ == c967660bBB.LJIIIZ && this.LJIIJ == c967660bBB.LJIIJ && this.LJIIJJI == c967660bBB.LJIIJJI;
    }

    public final int hashCode() {
        int i = ((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31;
        List<C967680bBD> list = this.LJI;
        int iHashCode = (((i + (list == null ? 0 : list.hashCode())) * 31) + this.LJII) * 31;
        List<Integer> list2 = this.LJIIIIZZ;
        return ((((((iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31) + this.LJIIJJI;
    }

    public final String toString() {
        return "Config(enable=" + this.LIZ + ", enablePromoteGapWorkerShoot=" + this.LIZIZ + ", prerenderStrategy=" + this.LIZJ + ", prerenderPoolSize=" + this.LIZLLL + ", cachePoolSize=" + this.LJ + ", cachePoolMaxSize=" + this.LJFF + ", supportCardTags=" + this.LJI + ", enablePrerenderAfterScrolled=" + this.LJII + ", forbid_scenes=" + this.LJIIIIZZ + ", enableBugFix=" + this.LJIIIZ + ", timingOpt=" + this.LJIIJ + ", enablePreloadCovers=" + this.LJIIJJI + ')';
    }

    public final int LIZ() {
        return this.LJFF;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LJIIIZ;
    }

    public final int LJ() {
        return this.LJIIJJI;
    }

    public final int LJFF() {
        return this.LJII;
    }

    public final int LJI() {
        return this.LIZIZ;
    }

    public final List<Integer> LJII() {
        return this.LJIIIIZZ;
    }

    public final int LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final int LJIIIZ() {
        return this.LIZJ;
    }

    public final List<C967680bBD> LJIIJ() {
        return this.LJI;
    }

    public final int LJIIJJI() {
        return this.LJIIJ;
    }

    public C967660bBB() {
        this(0, 0, 0, 0, 2, 4, new ArrayList(), 0, new ArrayList(), 0, 0, 0);
    }

    public C967660bBB(int i, int i2, int i3, int i4, int i5, int i6, List<C967680bBD> list, int i7, List<Integer> list2, int i8, int i9, int i10) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = list;
        this.LJII = i7;
        this.LJIIIIZZ = list2;
        this.LJIIIZ = i8;
        this.LJIIJ = i9;
        this.LJIIJJI = i10;
    }
}
