package X;

import com.lynx.tasm.ThreadStrategyForRendering;
import com.ss.ugc.android.cachalot.api.Trigger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yum, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C893570Yum {
    public boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public final int LJIIIZ;
    public Integer LJIIJ;
    public boolean LJIIJJI;
    public int LJIIL;
    public boolean LJIILIIL;
    public final ThreadStrategyForRendering LJIILJJIL;
    public final boolean LJIILL;
    public boolean LJIILLIIL;
    public final boolean LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public final boolean LJIJJ;
    public boolean LJIJJLI;
    public final boolean LJIL;
    public final boolean LJJ;
    public boolean LJJI;
    public boolean LJJIFFI;
    public Trigger LJJII;
    public boolean LJJIII;

    /* JADX WARN: Multi-variable type inference failed */
    public C893570Yum() {
        this(false, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 268435455);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C893570Yum)) {
            return false;
        }
        C893570Yum c893570Yum = (C893570Yum) obj;
        return this.LIZ == c893570Yum.LIZ && this.LIZIZ == c893570Yum.LIZIZ && this.LIZJ == c893570Yum.LIZJ && this.LIZLLL == c893570Yum.LIZLLL && this.LJ == c893570Yum.LJ && this.LJFF == c893570Yum.LJFF && this.LJI == c893570Yum.LJI && this.LJII == c893570Yum.LJII && this.LJIIIIZZ == c893570Yum.LJIIIIZZ && this.LJIIIZ == c893570Yum.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c893570Yum.LJIIJ) && this.LJIIJJI == c893570Yum.LJIIJJI && this.LJIIL == c893570Yum.LJIIL && this.LJIILIIL == c893570Yum.LJIILIIL && this.LJIILJJIL == c893570Yum.LJIILJJIL && this.LJIILL == c893570Yum.LJIILL && this.LJIILLIIL == c893570Yum.LJIILLIIL && this.LJIIZILJ == c893570Yum.LJIIZILJ && this.LJIJ == c893570Yum.LJIJ && this.LJIJI == c893570Yum.LJIJI && this.LJIJJ == c893570Yum.LJIJJ && this.LJIJJLI == c893570Yum.LJIJJLI && this.LJIL == c893570Yum.LJIL && this.LJJ == c893570Yum.LJJ && this.LJJI == c893570Yum.LJJI && this.LJJIFFI == c893570Yum.LJJIFFI && this.LJJII == c893570Yum.LJJII && this.LJJIII == c893570Yum.LJJIII;
    }

    public final int hashCode() {
        int i = (((((((((((((((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + this.LJIIIZ) * 31;
        Integer num = this.LJIIJ;
        int iHashCode = (((((((((((((((((((((((((((((((i + (num == null ? 0 : num.hashCode())) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + this.LJIIL) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + this.LJIILJJIL.hashCode()) * 31) + (this.LJIILL ? 1231 : 1237)) * 31) + (this.LJIILLIIL ? 1231 : 1237)) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31) + (this.LJIJ ? 1231 : 1237)) * 31) + (this.LJIJI ? 1231 : 1237)) * 31) + (this.LJIJJ ? 1231 : 1237)) * 31) + (this.LJIJJLI ? 1231 : 1237)) * 31) + (this.LJIL ? 1231 : 1237)) * 31) + (this.LJJ ? 1231 : 1237)) * 31) + (this.LJJI ? 1231 : 1237)) * 31) + (this.LJJIFFI ? 1231 : 1237)) * 31;
        Trigger trigger = this.LJJII;
        return ((iHashCode + (trigger != null ? trigger.hashCode() : 0)) * 31) + (this.LJJIII ? 1231 : 1237);
    }

    public final String toString() {
        return "RenderEngineOption(pendingJS=" + this.LIZ + ", templateDataReadOnly=" + this.LIZIZ + ", useSyncFlush=" + this.LIZJ + ", useAsync=" + this.LIZLLL + ", useMultiThreads=" + this.LJ + ", asyncBind=" + this.LJFF + ", forceAsync=" + this.LJI + ", skipSyncFlush=" + this.LJII + ", canReload=" + this.LJIIIIZZ + ", reloadMethod=" + this.LJIIIZ + ", customReloadMethod=" + this.LJIIJ + ", isSSR=" + this.LJIIJJI + ", hydrateType=" + this.LJIIL + ", throwException=" + this.LJIILIIL + ", defaultThreadStrategy=" + this.LJIILJJIL + ", enableLayoutSafepoint=" + this.LJIILL + ", useFakeData=" + this.LJIILLIIL + ", createImageAsync=" + this.LJIIZILJ + ", skipBind=" + this.LJIJ + ", modelGlobalPropsFirst=" + this.LJIJI + ", enablePreUpdateData=" + this.LJIJJ + ", enableSyncReuse=" + this.LJIJJLI + ", enableContextFreePreload=" + this.LJIL + ", skipInjectData=" + this.LJJ + ", enablePendingUIOpt=" + this.LJJI + ", enableUIFlush=" + this.LJJIFFI + ", asyncBindTrigger=" + this.LJJII + ", enableALog=" + this.LJJIII + ')';
    }

    public static C893570Yum LIZ(C893570Yum c893570Yum) {
        boolean z = c893570Yum.LIZ;
        boolean z2 = c893570Yum.LIZIZ;
        boolean z3 = c893570Yum.LIZJ;
        boolean z4 = c893570Yum.LIZLLL;
        boolean z5 = c893570Yum.LJ;
        boolean z6 = c893570Yum.LJFF;
        boolean z7 = c893570Yum.LJI;
        boolean z8 = c893570Yum.LJII;
        boolean z9 = c893570Yum.LJIIIIZZ;
        int i = c893570Yum.LJIIIZ;
        Integer num = c893570Yum.LJIIJ;
        boolean z10 = c893570Yum.LJIIJJI;
        int i2 = c893570Yum.LJIIL;
        boolean z11 = c893570Yum.LJIILIIL;
        ThreadStrategyForRendering defaultThreadStrategy = c893570Yum.LJIILJJIL;
        boolean z12 = c893570Yum.LJIILL;
        boolean z13 = c893570Yum.LJIILLIIL;
        boolean z14 = c893570Yum.LJIIZILJ;
        boolean z15 = c893570Yum.LJIJ;
        boolean z16 = c893570Yum.LJIJI;
        boolean z17 = c893570Yum.LJIJJ;
        boolean z18 = c893570Yum.LJIJJLI;
        boolean z19 = c893570Yum.LJIL;
        boolean z20 = c893570Yum.LJJ;
        boolean z21 = c893570Yum.LJJI;
        boolean z22 = c893570Yum.LJJIFFI;
        Trigger trigger = c893570Yum.LJJII;
        boolean z23 = c893570Yum.LJJIII;
        c893570Yum.getClass();
        Intrinsics.checkNotNullParameter(defaultThreadStrategy, "defaultThreadStrategy");
        return new C893570Yum(z, z2, z3, z4, z5, z6, z7, z8, z9, i, num, z10, i2, z11, defaultThreadStrategy, z12, z13, z14, z15, z16, z17, z18, z19, z20, z21, z22, trigger, z23);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C893570Yum(boolean z, boolean z2, boolean z3, int i, boolean z4, ThreadStrategyForRendering threadStrategyForRendering, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, int i2) {
        int i3;
        boolean z11;
        boolean z12;
        boolean z13 = z9;
        boolean z14 = z2;
        boolean z15 = z7;
        boolean z16 = z6;
        boolean z17 = z10;
        boolean z18 = z5;
        ThreadStrategyForRendering threadStrategyForRendering2 = threadStrategyForRendering;
        boolean z19 = z8;
        int i4 = i;
        boolean z20 = z3;
        boolean z21 = z4;
        boolean z22 = (i2 & 4) != 0 ? false : z;
        z14 = (i2 & 128) != 0 ? false : z14;
        z20 = (i2 & 256) != 0 ? false : z20;
        i4 = (i2 & 512) != 0 ? 2 : i4;
        if ((i2 & 4096) != 0) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        z21 = (i2 & 8192) != 0 ? false : z21;
        threadStrategyForRendering2 = (i2 & 16384) != 0 ? ThreadStrategyForRendering.PART_ON_LAYOUT : threadStrategyForRendering2;
        if ((32768 & i2) != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        z18 = (1048576 & i2) != 0 ? false : z18;
        z16 = (2097152 & i2) != 0 ? false : z16;
        z15 = (4194304 & i2) != 0 ? false : z15;
        z19 = (8388608 & i2) != 0 ? false : z19;
        z13 = (16777216 & i2) != 0 ? false : z13;
        if ((33554432 & i2) != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        this(false, false, z22, false, false, false, false, z14, z20, i4, null, false, i3, z21, threadStrategyForRendering2, z11, false, false, false, false, z18, z16, z15, z19, z13, z12, null, (i2 & 134217728) != 0 ? false : z17);
    }

    public C893570Yum(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, int i, Integer num, boolean z10, int i2, boolean z11, ThreadStrategyForRendering defaultThreadStrategy, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, Trigger trigger, boolean z23) {
        Intrinsics.checkNotNullParameter(defaultThreadStrategy, "defaultThreadStrategy");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
        this.LJI = z7;
        this.LJII = z8;
        this.LJIIIIZZ = z9;
        this.LJIIIZ = i;
        this.LJIIJ = num;
        this.LJIIJJI = z10;
        this.LJIIL = i2;
        this.LJIILIIL = z11;
        this.LJIILJJIL = defaultThreadStrategy;
        this.LJIILL = z12;
        this.LJIILLIIL = z13;
        this.LJIIZILJ = z14;
        this.LJIJ = z15;
        this.LJIJI = z16;
        this.LJIJJ = z17;
        this.LJIJJLI = z18;
        this.LJIL = z19;
        this.LJJ = z20;
        this.LJJI = z21;
        this.LJJIFFI = z22;
        this.LJJII = trigger;
        this.LJJIII = z23;
    }
}
