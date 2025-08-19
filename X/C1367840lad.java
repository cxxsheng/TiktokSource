package X;

import com.bytedance.als.ui.state.UIEvent;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.tools.infini.filter.FilterApplyMode;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterPanelCloseFunction;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1367840lad {
    public final C1367820lab LIZ;
    public final FilterBean LIZIZ;
    public final UIEvent<C1367670laM> LIZJ;
    public final C1367850lae LIZLLL;
    public final Map<EffectCategoryResponse, List<FilterBean>> LJ;
    public final InfiniFilterApi.ShowPanelFrom LJFF;
    public final FilterApplyMode LJI;
    public final C1367660laL LJII;
    public final InfiniFilterPanelCloseFunction LJIIIIZZ;
    public final boolean LJIIIZ;
    public final int LJIIJ;
    public final float LJIIJJI;
    public final UIEvent<Unit> LJIIL;
    public final Integer LJIILIIL;
    public final InfiniFilterApi.ShowPanelFrom LJIILJJIL;
    public final UIEvent<C1367640laJ> LJIILL;
    public final UIEvent<Boolean> LJIILLIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1367840lad)) {
            return false;
        }
        C1367840lad c1367840lad = (C1367840lad) obj;
        return Intrinsics.areEqual(this.LIZ, c1367840lad.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1367840lad.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1367840lad.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1367840lad.LIZLLL) && Intrinsics.areEqual(this.LJ, c1367840lad.LJ) && this.LJFF == c1367840lad.LJFF && this.LJI == c1367840lad.LJI && Intrinsics.areEqual(this.LJII, c1367840lad.LJII) && this.LJIIIIZZ == c1367840lad.LJIIIIZZ && this.LJIIIZ == c1367840lad.LJIIIZ && this.LJIIJ == c1367840lad.LJIIJ && Float.compare(this.LJIIJJI, c1367840lad.LJIIJJI) == 0 && Intrinsics.areEqual(this.LJIIL, c1367840lad.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1367840lad.LJIILIIL) && this.LJIILJJIL == c1367840lad.LJIILJJIL && Intrinsics.areEqual(this.LJIILL, c1367840lad.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1367840lad.LJIILLIIL);
    }

    public final int hashCode() {
        C1367820lab c1367820lab = this.LIZ;
        int iHashCode = (c1367820lab == null ? 0 : c1367820lab.hashCode()) * 31;
        FilterBean filterBean = this.LIZIZ;
        int iHashCode2 = (iHashCode + (filterBean == null ? 0 : filterBean.hashCode())) * 31;
        UIEvent<C1367670laM> uIEvent = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (uIEvent == null ? 0 : uIEvent.hashCode())) * 31;
        C1367850lae c1367850lae = this.LIZLLL;
        int iHashCode4 = (((((((((((((((((iHashCode3 + (c1367850lae == null ? 0 : c1367850lae.hashCode())) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + this.LJIIJ) * 31) + Float.floatToIntBits(this.LJIIJJI)) * 31;
        UIEvent<Unit> uIEvent2 = this.LJIIL;
        int iHashCode5 = (iHashCode4 + (uIEvent2 == null ? 0 : uIEvent2.hashCode())) * 31;
        Integer num = this.LJIILIIL;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        InfiniFilterApi.ShowPanelFrom showPanelFrom = this.LJIILJJIL;
        int iHashCode7 = (((iHashCode6 + (showPanelFrom == null ? 0 : showPanelFrom.hashCode())) * 31) + this.LJIILL.hashCode()) * 31;
        UIEvent<Boolean> uIEvent3 = this.LJIILLIIL;
        return iHashCode7 + (uIEvent3 != null ? uIEvent3.hashCode() : 0);
    }

    public final String toString() {
        return "InfiniFilterStates(panelShow=" + this.LIZ + ", curFilter=" + this.LIZIZ + ", updateFilterEvent=" + this.LIZJ + ", curFilterIndicator=" + this.LIZLLL + ", data=" + this.LJ + ", panelShowFrom=" + this.LJFF + ", filterApplyMode=" + this.LJI + ", bottomRightBtnState=" + this.LJII + ", closePanelFunction=" + this.LJIIIIZZ + ", enableOutsideTouch=" + this.LJIIIZ + ", seekbarBottomMargin=" + this.LJIIJ + ", curIntensity=" + this.LJIIJJI + ", scrollToLeftSideEvent=" + this.LJIIL + ", panelBackgroundColor=" + this.LJIILIIL + ", showPanelFrom=" + this.LJIILJJIL + ", enableFilterTitleBar=" + this.LJIILL + ", showOrHidePanelTemporary=" + this.LJIILLIIL + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1367840lad(C1367820lab c1367820lab, FilterBean filterBean, UIEvent<C1367670laM> uIEvent, C1367850lae c1367850lae, Map<EffectCategoryResponse, ? extends List<? extends FilterBean>> data, InfiniFilterApi.ShowPanelFrom panelShowFrom, FilterApplyMode filterApplyMode, C1367660laL bottomRightBtnState, InfiniFilterPanelCloseFunction closePanelFunction, boolean z, int i, float f, UIEvent<Unit> uIEvent2, Integer num, InfiniFilterApi.ShowPanelFrom showPanelFrom, UIEvent<C1367640laJ> enableFilterTitleBar, UIEvent<Boolean> uIEvent3) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(panelShowFrom, "panelShowFrom");
        Intrinsics.checkNotNullParameter(filterApplyMode, "filterApplyMode");
        Intrinsics.checkNotNullParameter(bottomRightBtnState, "bottomRightBtnState");
        Intrinsics.checkNotNullParameter(closePanelFunction, "closePanelFunction");
        Intrinsics.checkNotNullParameter(enableFilterTitleBar, "enableFilterTitleBar");
        this.LIZ = c1367820lab;
        this.LIZIZ = filterBean;
        this.LIZJ = uIEvent;
        this.LIZLLL = c1367850lae;
        this.LJ = data;
        this.LJFF = panelShowFrom;
        this.LJI = filterApplyMode;
        this.LJII = bottomRightBtnState;
        this.LJIIIIZZ = closePanelFunction;
        this.LJIIIZ = z;
        this.LJIIJ = i;
        this.LJIIJJI = f;
        this.LJIIL = uIEvent2;
        this.LJIILIIL = num;
        this.LJIILJJIL = showPanelFrom;
        this.LJIILL = enableFilterTitleBar;
        this.LJIILLIIL = uIEvent3;
    }

    public static C1367840lad LIZ(C1367840lad c1367840lad, C1367820lab c1367820lab, FilterBean filterBean, UIEvent uIEvent, C1367850lae c1367850lae, Map map, InfiniFilterApi.ShowPanelFrom showPanelFrom, FilterApplyMode filterApplyMode, C1367660laL c1367660laL, InfiniFilterPanelCloseFunction infiniFilterPanelCloseFunction, boolean z, int i, float f, UIEvent uIEvent2, Integer num, InfiniFilterApi.ShowPanelFrom showPanelFrom2, UIEvent uIEvent3, UIEvent uIEvent4, int i2) {
        UIEvent uIEvent5 = uIEvent4;
        UIEvent enableFilterTitleBar = uIEvent3;
        Integer num2 = num;
        UIEvent uIEvent6 = uIEvent2;
        float f2 = f;
        int i3 = i;
        boolean z2 = z;
        InfiniFilterPanelCloseFunction closePanelFunction = infiniFilterPanelCloseFunction;
        C1367660laL bottomRightBtnState = c1367660laL;
        FilterApplyMode filterApplyMode2 = filterApplyMode;
        InfiniFilterApi.ShowPanelFrom panelShowFrom = showPanelFrom;
        Map data = map;
        C1367850lae c1367850lae2 = c1367850lae;
        InfiniFilterApi.ShowPanelFrom showPanelFrom3 = showPanelFrom2;
        UIEvent uIEvent7 = uIEvent;
        FilterBean filterBean2 = filterBean;
        C1367820lab c1367820lab2 = c1367820lab;
        if ((i2 & 1) != 0) {
            c1367820lab2 = c1367840lad.LIZ;
        }
        if ((i2 & 2) != 0) {
            filterBean2 = c1367840lad.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            uIEvent7 = c1367840lad.LIZJ;
        }
        if ((i2 & 8) != 0) {
            c1367850lae2 = c1367840lad.LIZLLL;
        }
        if ((i2 & 16) != 0) {
            data = c1367840lad.LJ;
        }
        if ((i2 & 32) != 0) {
            panelShowFrom = c1367840lad.LJFF;
        }
        if ((i2 & 64) != 0) {
            filterApplyMode2 = c1367840lad.LJI;
        }
        if ((i2 & 128) != 0) {
            bottomRightBtnState = c1367840lad.LJII;
        }
        if ((i2 & 256) != 0) {
            closePanelFunction = c1367840lad.LJIIIIZZ;
        }
        if ((i2 & 512) != 0) {
            z2 = c1367840lad.LJIIIZ;
        }
        if ((i2 & 1024) != 0) {
            i3 = c1367840lad.LJIIJ;
        }
        if ((i2 & 2048) != 0) {
            f2 = c1367840lad.LJIIJJI;
        }
        if ((i2 & 4096) != 0) {
            uIEvent6 = c1367840lad.LJIIL;
        }
        if ((i2 & 8192) != 0) {
            num2 = c1367840lad.LJIILIIL;
        }
        if ((i2 & 16384) != 0) {
            showPanelFrom3 = c1367840lad.LJIILJJIL;
        }
        if ((32768 & i2) != 0) {
            enableFilterTitleBar = c1367840lad.LJIILL;
        }
        if ((i2 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) != 0) {
            uIEvent5 = c1367840lad.LJIILLIIL;
        }
        c1367840lad.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(panelShowFrom, "panelShowFrom");
        Intrinsics.checkNotNullParameter(filterApplyMode2, "filterApplyMode");
        Intrinsics.checkNotNullParameter(bottomRightBtnState, "bottomRightBtnState");
        Intrinsics.checkNotNullParameter(closePanelFunction, "closePanelFunction");
        Intrinsics.checkNotNullParameter(enableFilterTitleBar, "enableFilterTitleBar");
        return new C1367840lad(c1367820lab2, filterBean2, uIEvent7, c1367850lae2, data, panelShowFrom, filterApplyMode2, bottomRightBtnState, closePanelFunction, z2, i3, f2, uIEvent6, num2, showPanelFrom3, enableFilterTitleBar, uIEvent5);
    }
}
