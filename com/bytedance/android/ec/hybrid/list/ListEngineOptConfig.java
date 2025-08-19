package com.bytedance.android.ec.hybrid.list;

import java.util.ArrayList;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ListEngineOptConfig {
    public static final Lazy<ArrayList<String>> LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(81));
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final Boolean LJI;
    public final Boolean LJII;
    public final Set<String> LJIIIIZZ;
    public final Integer LJIIIZ;
    public final Integer LJIIJ;
    public final Integer LJIIJJI;

    public ListEngineOptConfig() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ListEngineOptConfig)) {
            return false;
        }
        ListEngineOptConfig listEngineOptConfig = (ListEngineOptConfig) obj;
        return Intrinsics.areEqual(this.LIZ, listEngineOptConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, listEngineOptConfig.LIZIZ) && Intrinsics.areEqual(this.LIZJ, listEngineOptConfig.LIZJ) && Intrinsics.areEqual(this.LIZLLL, listEngineOptConfig.LIZLLL) && Intrinsics.areEqual(this.LJ, listEngineOptConfig.LJ) && Intrinsics.areEqual(this.LJFF, listEngineOptConfig.LJFF) && Intrinsics.areEqual(this.LJI, listEngineOptConfig.LJI) && Intrinsics.areEqual(this.LJII, listEngineOptConfig.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, listEngineOptConfig.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, listEngineOptConfig.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, listEngineOptConfig.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, listEngineOptConfig.LJIIJJI);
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
        Integer num6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Boolean bool = this.LJI;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Set<String> set = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (set == null ? 0 : set.hashCode())) * 31;
        Integer num7 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.LJIIJJI;
        return iHashCode11 + (num9 != null ? num9.hashCode() : 0);
    }

    public final String toString() {
        return "ListEngineOptConfig(firstScreenPreloadCount=" + this.LIZ + ", notFirstScreenPreloadCount=" + this.LIZIZ + ", allowAutoLoadCount=" + this.LIZJ + ", gulLoadOnFirstExposure=" + this.LIZLLL + ", gulLoadOnFirstExposureInFistScreen=" + this.LJ + ", gulLoadOnFirstExposureAfterScroll=" + this.LJFF + ", scroll0NotAllowLoadMore=" + this.LJI + ", allowLoadMoreInFirstScreen=" + this.LJII + ", preInflaterView=" + this.LJIIIIZZ + ", loadMoreImageImmPreloadNum=" + this.LJIIIZ + ", loadMoreEndPreloadImageRadicalizationNum=" + this.LJIIJ + ", loadMoreEndRadicalization=" + this.LJIIJJI + ')';
    }

    public ListEngineOptConfig(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Boolean bool, Boolean bool2, Set set, Integer num7, Integer num8, Integer num9, int i) {
        num = (i & 1) != 0 ? null : num;
        num2 = (i & 2) != 0 ? null : num2;
        num3 = (i & 4) != 0 ? null : num3;
        num4 = (i & 8) != 0 ? null : num4;
        num5 = (i & 16) != 0 ? null : num5;
        num6 = (i & 32) != 0 ? null : num6;
        bool = (i & 64) != 0 ? null : bool;
        bool2 = (i & 128) != 0 ? null : bool2;
        set = (i & 256) != 0 ? null : set;
        num8 = (i & 1024) != 0 ? null : num8;
        num9 = (i & 2048) != 0 ? null : num9;
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = num5;
        this.LJFF = num6;
        this.LJI = bool;
        this.LJII = bool2;
        this.LJIIIIZZ = set;
        this.LJIIIZ = num7;
        this.LJIIJ = num8;
        this.LJIIJJI = num9;
    }
}
