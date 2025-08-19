package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.toolbar.ToolbarMoreConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RE3, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RE3 {
    public final MutableLiveData<Boolean> LIZ;
    public final MutableLiveData<Boolean> LIZIZ;
    public final MutableLiveData<Boolean> LIZJ;
    public final MutableLiveData<Integer> LIZLLL;
    public final MutableLiveData<Unit> LJ;
    public final C0RDV LJFF;
    public final ToolbarMoreConfig LJI;
    public final C1353740lDt LJII;
    public final InterfaceC696430RDi LJIIIIZZ;
    public final InterfaceC1394870mIE LJIIIZ;
    public final long LJIIJ;
    public final Function2<Integer, Boolean, Integer> LJIIJJI;
    public final Function1<Integer, Boolean> LJIIL;
    public final Function1<C0RDW, Boolean> LJIILIIL;
    public final MutableLiveData<AbsToolbarItemConfiguration> LJIILJJIL;
    public final Function0<Boolean> LJIILL;
    public final AbstractC673860QOn LJIILLIIL;
    public final boolean LJIIZILJ;
    public final InterfaceC1395170mIi LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0RE3)) {
            return false;
        }
        C0RE3 c0re3 = (C0RE3) obj;
        return Intrinsics.areEqual(this.LIZ, c0re3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0re3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0re3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0re3.LIZLLL) && Intrinsics.areEqual(this.LJ, c0re3.LJ) && Intrinsics.areEqual(this.LJFF, c0re3.LJFF) && Intrinsics.areEqual(this.LJI, c0re3.LJI) && Intrinsics.areEqual(this.LJII, c0re3.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0re3.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0re3.LJIIIZ) && this.LJIIJ == c0re3.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c0re3.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c0re3.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c0re3.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c0re3.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c0re3.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c0re3.LJIILLIIL) && this.LJIIZILJ == c0re3.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c0re3.LJIJ) && this.LJIJI == c0re3.LJIJI && this.LJIJJ == c0re3.LJIJJ;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31;
        long j = this.LJIIJ;
        int iHashCode2 = (((((((((((((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL.hashCode()) * 31) + this.LJIILIIL.hashCode()) * 31) + this.LJIILJJIL.hashCode()) * 31) + this.LJIILL.hashCode()) * 31) + this.LJIILLIIL.hashCode()) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31;
        InterfaceC1395170mIi interfaceC1395170mIi = this.LJIJ;
        return ((((iHashCode2 + (interfaceC1395170mIi == null ? 0 : interfaceC1395170mIi.hashCode())) * 31) + (this.LJIJI ? 1231 : 1237)) * 31) + (this.LJIJJ ? 1231 : 1237);
    }

    public final String toString() {
        return "ToolbarComponentConfiguration(hasMore=" + this.LIZ + ", hasDecoration=" + this.LIZIZ + ", showMore=" + this.LIZJ + ", visibleCount=" + this.LIZLLL + ", updateMore=" + this.LJ + ", manager=" + this.LJFF + ", toolbarMoreConfig=" + this.LJI + ", toolbarDecorationConfig=" + this.LJII + ", positionProvider=" + this.LJIIIIZZ + ", sectionProvider=" + this.LJIIIZ + ", textDisappearTime=" + this.LJIIJ + ", calVisibleCount=" + this.LJIIJJI + ", calHasMore=" + this.LJIIL + ", itemEnabledBySettings=" + this.LJIILIIL + ", clickItemEvent=" + this.LJIILJJIL + ", canClickToolBar=" + this.LJIILL + ", asyncInflater=" + this.LJIILLIIL + ", asyncLoad=" + this.LJIIZILJ + ", nitaViewGetter=" + this.LJIJ + ", forceToolbarContentDescUnder=" + this.LJIJI + ", forceToolbarAllTextNotDisappear=" + this.LJIJJ + ')';
    }

    public /* synthetic */ C0RE3(MutableLiveData mutableLiveData, MutableLiveData mutableLiveData2, MutableLiveData mutableLiveData3, MutableLiveData mutableLiveData4, MutableLiveData mutableLiveData5, C0RDV c0rdv, ToolbarMoreConfig toolbarMoreConfig, C1353740lDt c1353740lDt, InterfaceC696430RDi interfaceC696430RDi, InterfaceC1394870mIE interfaceC1394870mIE, long j, Function2 function2, Function1 function1, Function1 function12, MutableLiveData mutableLiveData6, Function0 function0, AbstractC673860QOn abstractC673860QOn, boolean z, C687700QrV c687700QrV, int i) {
        this(mutableLiveData, mutableLiveData2, mutableLiveData3, mutableLiveData4, mutableLiveData5, c0rdv, toolbarMoreConfig, c1353740lDt, interfaceC696430RDi, interfaceC1394870mIE, j, function2, function1, function12, mutableLiveData6, function0, abstractC673860QOn, (i & 131072) != 0 ? false : z, (i & 262144) != 0 ? null : c687700QrV, false, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0RE3(MutableLiveData<Boolean> hasMore, MutableLiveData<Boolean> hasDecoration, MutableLiveData<Boolean> showMore, MutableLiveData<Integer> visibleCount, MutableLiveData<Unit> updateMore, C0RDV manager, ToolbarMoreConfig toolbarMoreConfig, C1353740lDt toolbarDecorationConfig, InterfaceC696430RDi positionProvider, InterfaceC1394870mIE sectionProvider, long j, Function2<? super Integer, ? super Boolean, Integer> calVisibleCount, Function1<? super Integer, Boolean> calHasMore, Function1<? super C0RDW, Boolean> itemEnabledBySettings, MutableLiveData<AbsToolbarItemConfiguration> clickItemEvent, Function0<Boolean> canClickToolBar, AbstractC673860QOn asyncInflater, boolean z, InterfaceC1395170mIi interfaceC1395170mIi, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(hasMore, "hasMore");
        Intrinsics.checkNotNullParameter(hasDecoration, "hasDecoration");
        Intrinsics.checkNotNullParameter(showMore, "showMore");
        Intrinsics.checkNotNullParameter(visibleCount, "visibleCount");
        Intrinsics.checkNotNullParameter(updateMore, "updateMore");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(toolbarMoreConfig, "toolbarMoreConfig");
        Intrinsics.checkNotNullParameter(toolbarDecorationConfig, "toolbarDecorationConfig");
        Intrinsics.checkNotNullParameter(positionProvider, "positionProvider");
        Intrinsics.checkNotNullParameter(sectionProvider, "sectionProvider");
        Intrinsics.checkNotNullParameter(calVisibleCount, "calVisibleCount");
        Intrinsics.checkNotNullParameter(calHasMore, "calHasMore");
        Intrinsics.checkNotNullParameter(itemEnabledBySettings, "itemEnabledBySettings");
        Intrinsics.checkNotNullParameter(clickItemEvent, "clickItemEvent");
        Intrinsics.checkNotNullParameter(canClickToolBar, "canClickToolBar");
        Intrinsics.checkNotNullParameter(asyncInflater, "asyncInflater");
        this.LIZ = hasMore;
        this.LIZIZ = hasDecoration;
        this.LIZJ = showMore;
        this.LIZLLL = visibleCount;
        this.LJ = updateMore;
        this.LJFF = manager;
        this.LJI = toolbarMoreConfig;
        this.LJII = toolbarDecorationConfig;
        this.LJIIIIZZ = positionProvider;
        this.LJIIIZ = sectionProvider;
        this.LJIIJ = j;
        this.LJIIJJI = calVisibleCount;
        this.LJIIL = calHasMore;
        this.LJIILIIL = itemEnabledBySettings;
        this.LJIILJJIL = clickItemEvent;
        this.LJIILL = canClickToolBar;
        this.LJIILLIIL = asyncInflater;
        this.LJIIZILJ = z;
        this.LJIJ = interfaceC1395170mIi;
        this.LJIJI = z2;
        this.LJIJJ = z3;
    }
}
