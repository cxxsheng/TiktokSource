package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B8F, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B8F {
    public final C0MET LIZ;
    public final C2179271AAo LIZIZ;
    public final C569020MDh LIZJ;
    public final C2204121B8d LIZLLL;
    public final List<C1B8J> LJ;
    public final boolean LJFF;
    public final C555770LkC LJI;
    public final Integer LJII;
    public final boolean LJIIIIZZ;
    public final C1B8G LJIIIZ;
    public final boolean LJIIJ;
    public final C8175031e LJIIJJI;
    public final C1B8P LJIIL;

    public C1B8F() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1B8F)) {
            return false;
        }
        C1B8F c1b8f = (C1B8F) obj;
        return Intrinsics.areEqual(this.LIZ, c1b8f.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1b8f.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1b8f.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1b8f.LIZLLL) && Intrinsics.areEqual(this.LJ, c1b8f.LJ) && this.LJFF == c1b8f.LJFF && Intrinsics.areEqual(this.LJI, c1b8f.LJI) && Intrinsics.areEqual(this.LJII, c1b8f.LJII) && this.LJIIIIZZ == c1b8f.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1b8f.LJIIIZ) && this.LJIIJ == c1b8f.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c1b8f.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1b8f.LJIIL);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI.hashCode()) * 31;
        Integer num = this.LJII;
        int iHashCode2 = (((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        C1B8G c1b8g = this.LJIIIZ;
        int iHashCode3 = (((iHashCode2 + (c1b8g == null ? 0 : c1b8g.hashCode())) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31;
        C8175031e c8175031e = this.LJIIJJI;
        int iHashCode4 = (iHashCode3 + (c8175031e == null ? 0 : c8175031e.hashCode())) * 31;
        C1B8P c1b8p = this.LJIIL;
        return iHashCode4 + (c1b8p != null ? c1b8p.hashCode() : 0);
    }

    public final String toString() {
        return "PageAbilityConfig(refreshConfig=" + this.LIZ + ", preloadConfig=" + this.LIZIZ + ", cacheConfig=" + this.LIZJ + ", sightConfig=" + this.LIZLLL + ", components=" + this.LJ + ", enableCommonMonitor=" + this.LJFF + ", requestPoolConfig=" + this.LJI + ", forceRefreshAfterSearch=" + this.LJII + ", disableLoadmoreTriggerredByFirstRefresh=" + this.LJIIIIZZ + ", autoRefreshConfig=" + this.LJIIIZ + ", disableDataDistinctSelector=" + this.LJIIJ + ", monitorSampleConfig=" + this.LJIIJJI + ", dedupStatsConfig=" + this.LJIIL + ')';
    }

    public /* synthetic */ C1B8F(int i) {
        this(new C0MET(0), new C2179271AAo(null, 0, false, false, 31), new C569020MDh(null), new C2204121B8d(null), CollectionsKt__CollectionsKt.emptyList(), false, new C555770LkC(false), 0, false, null, false, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1B8F(C0MET refreshConfig, C2179271AAo preloadConfig, C569020MDh cacheConfig, C2204121B8d sightConfig, List<? extends C1B8J> components, boolean z, C555770LkC requestPoolConfig, Integer num, boolean z2, C1B8G c1b8g, boolean z3, C8175031e c8175031e, C1B8P c1b8p) {
        Intrinsics.checkNotNullParameter(refreshConfig, "refreshConfig");
        Intrinsics.checkNotNullParameter(preloadConfig, "preloadConfig");
        Intrinsics.checkNotNullParameter(cacheConfig, "cacheConfig");
        Intrinsics.checkNotNullParameter(sightConfig, "sightConfig");
        Intrinsics.checkNotNullParameter(components, "components");
        Intrinsics.checkNotNullParameter(requestPoolConfig, "requestPoolConfig");
        this.LIZ = refreshConfig;
        this.LIZIZ = preloadConfig;
        this.LIZJ = cacheConfig;
        this.LIZLLL = sightConfig;
        this.LJ = components;
        this.LJFF = z;
        this.LJI = requestPoolConfig;
        this.LJII = num;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = c1b8g;
        this.LJIIJ = z3;
        this.LJIIJJI = c8175031e;
        this.LJIIL = c1b8p;
    }
}
