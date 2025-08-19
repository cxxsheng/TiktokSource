package X;

import com.bytedance.als.ui.state.UIEvent;
import com.ss.android.ugc.aweme.filter.repository.api.FilterState;
import com.ss.android.ugc.aweme.shortvideo.infini.AdjustmentData;
import com.ss.android.ugc.aweme.tools.infini.filter.FilterApplyMode;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterPanelCloseFunction;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lap, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1367960lap {
    public final boolean LIZ;
    public final UIEvent<Boolean> LIZIZ;
    public final InfiniFilterApi.ShowPanelFrom LIZJ;
    public final FilterApplyMode LIZLLL;
    public final InfiniFilterPanelCloseFunction LJ;
    public final UIEvent<Boolean> LJFF;
    public final UIEvent<AdjustmentData> LJI;
    public final UIEvent<AdjustmentData> LJII;
    public final UIEvent<AdjustmentData> LJIIIIZZ;
    public final UIEvent<AdjustmentData> LJIIIZ;
    public final AdjustmentData LJIIJ;
    public final UIEvent<Pair<Boolean, AdjustmentData>> LJIIJJI;
    public final UIEvent<Boolean> LJIIL;
    public final UIEvent<Pair<AbstractC1368040lax, List<AdjustmentData>>> LJIILIIL;
    public final C1367660laL LJIILJJIL;
    public final boolean LJIILL;
    public final int LJIILLIIL;
    public final InterfaceC1386040m3z LJIIZILJ;
    public final Integer LJIJ;

    public C1367960lap() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1367960lap)) {
            return false;
        }
        C1367960lap c1367960lap = (C1367960lap) obj;
        return this.LIZ == c1367960lap.LIZ && Intrinsics.areEqual(this.LIZIZ, c1367960lap.LIZIZ) && this.LIZJ == c1367960lap.LIZJ && this.LIZLLL == c1367960lap.LIZLLL && this.LJ == c1367960lap.LJ && Intrinsics.areEqual(this.LJFF, c1367960lap.LJFF) && Intrinsics.areEqual(this.LJI, c1367960lap.LJI) && Intrinsics.areEqual(this.LJII, c1367960lap.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1367960lap.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1367960lap.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1367960lap.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1367960lap.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1367960lap.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1367960lap.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1367960lap.LJIILJJIL) && this.LJIILL == c1367960lap.LJIILL && this.LJIILLIIL == c1367960lap.LJIILLIIL && Intrinsics.areEqual(this.LJIIZILJ, c1367960lap.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c1367960lap.LJIJ);
    }

    public final int hashCode() {
        int iHashCode = (((((((((((((((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31;
        AdjustmentData adjustmentData = this.LJIIJ;
        int iHashCode2 = (((((((iHashCode + (adjustmentData == null ? 0 : adjustmentData.hashCode())) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL.hashCode()) * 31) + this.LJIILIIL.hashCode()) * 31;
        C1367660laL c1367660laL = this.LJIILJJIL;
        int iHashCode3 = (((((iHashCode2 + (c1367660laL == null ? 0 : c1367660laL.hashCode())) * 31) + (this.LJIILL ? 1231 : 1237)) * 31) + this.LJIILLIIL) * 31;
        InterfaceC1386040m3z interfaceC1386040m3z = this.LJIIZILJ;
        int iHashCode4 = (iHashCode3 + (interfaceC1386040m3z == null ? 0 : interfaceC1386040m3z.hashCode())) * 31;
        Integer num = this.LJIJ;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "InfiniAdjustmentStates(show=" + this.LIZ + ", showOrHide=" + this.LIZIZ + ", panelShowFrom=" + this.LIZJ + ", filterApplyMode=" + this.LIZLLL + ", closePanelFunction=" + this.LJ + ", enableFilterTitleBarCancelAndSave=" + this.LJFF + ", updateItemSelectState=" + this.LJI + ", updateItemDownloadState=" + this.LJII + ", updateItemEditState=" + this.LJIIIIZZ + ", cleanAdjustment=" + this.LJIIIZ + ", setSelectAdjustment=" + this.LJIIJ + ", showSeekbar=" + this.LJIIJJI + ", enableCompare=" + this.LJIIL + ", showState=" + this.LJIILIIL + ", updateRightBottomBtn=" + this.LJIILJJIL + ", enableOutsideTouch=" + this.LJIILL + ", seekbarBottomMargin=" + this.LJIILLIIL + ", rightBottomBtnBubble=" + this.LJIIZILJ + ", panelBackgroundColor=" + this.LJIJ + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1367960lap(int i) {
        Boolean bool = Boolean.FALSE;
        this(false, new UIEvent(bool), InfiniFilterApi.ShowPanelFrom.EDIT_PAGE, FilterApplyMode.ALL, InfiniFilterPanelCloseFunction.CLOSE_FILTER_PANEL_ONLY, new UIEvent(bool), new UIEvent(new AdjustmentData(null, 0.0f, 0.0f, false, FilterState.FILTER_STATE_UNKNOWN, false)), new UIEvent(new AdjustmentData(null, 0.0f, 0.0f, false, FilterState.FILTER_STATE_UNKNOWN, false)), new UIEvent(new AdjustmentData(null, 0.0f, 0.0f, false, FilterState.FILTER_STATE_UNKNOWN, false)), new UIEvent(new AdjustmentData(null, 0.0f, 0.0f, false, FilterState.FILTER_STATE_UNKNOWN, false)), null, new UIEvent(new Pair(bool, null)), new UIEvent(bool), new UIEvent(new Pair(C1368060laz.LIZ, CollectionsKt__CollectionsKt.emptyList())), null, true, 0, null, null);
    }

    public static C1367960lap LIZ(C1367960lap c1367960lap, UIEvent uIEvent, UIEvent uIEvent2, UIEvent uIEvent3, UIEvent uIEvent4, UIEvent uIEvent5, AdjustmentData adjustmentData, UIEvent uIEvent6, UIEvent uIEvent7, UIEvent uIEvent8, C1367660laL c1367660laL, boolean z, int i, InterfaceC1386040m3z interfaceC1386040m3z, Integer num, int i2) {
        boolean z2;
        InfiniFilterApi.ShowPanelFrom panelShowFrom;
        FilterApplyMode filterApplyMode;
        InfiniFilterPanelCloseFunction closePanelFunction;
        Integer num2 = num;
        int i3 = i;
        UIEvent enableFilterTitleBarCancelAndSave = uIEvent2;
        UIEvent showState = uIEvent8;
        boolean z3 = z;
        UIEvent enableCompare = uIEvent7;
        UIEvent showSeekbar = uIEvent6;
        UIEvent updateItemSelectState = uIEvent3;
        C1367660laL c1367660laL2 = c1367660laL;
        InterfaceC1386040m3z interfaceC1386040m3z2 = interfaceC1386040m3z;
        AdjustmentData adjustmentData2 = adjustmentData;
        UIEvent showOrHide = uIEvent;
        UIEvent updateItemEditState = uIEvent5;
        UIEvent updateItemDownloadState = uIEvent4;
        if ((i2 & 1) != 0) {
            z2 = c1367960lap.LIZ;
        } else {
            z2 = false;
        }
        if ((i2 & 2) != 0) {
            showOrHide = c1367960lap.LIZIZ;
        }
        UIEvent<AdjustmentData> cleanAdjustment = null;
        if ((i2 & 4) != 0) {
            panelShowFrom = c1367960lap.LIZJ;
        } else {
            panelShowFrom = null;
        }
        if ((i2 & 8) != 0) {
            filterApplyMode = c1367960lap.LIZLLL;
        } else {
            filterApplyMode = null;
        }
        if ((i2 & 16) != 0) {
            closePanelFunction = c1367960lap.LJ;
        } else {
            closePanelFunction = null;
        }
        if ((i2 & 32) != 0) {
            enableFilterTitleBarCancelAndSave = c1367960lap.LJFF;
        }
        if ((i2 & 64) != 0) {
            updateItemSelectState = c1367960lap.LJI;
        }
        if ((i2 & 128) != 0) {
            updateItemDownloadState = c1367960lap.LJII;
        }
        if ((i2 & 256) != 0) {
            updateItemEditState = c1367960lap.LJIIIIZZ;
        }
        if ((i2 & 512) != 0) {
            cleanAdjustment = c1367960lap.LJIIIZ;
        }
        if ((i2 & 1024) != 0) {
            adjustmentData2 = c1367960lap.LJIIJ;
        }
        if ((i2 & 2048) != 0) {
            showSeekbar = c1367960lap.LJIIJJI;
        }
        if ((i2 & 4096) != 0) {
            enableCompare = c1367960lap.LJIIL;
        }
        if ((i2 & 8192) != 0) {
            showState = c1367960lap.LJIILIIL;
        }
        if ((i2 & 16384) != 0) {
            c1367660laL2 = c1367960lap.LJIILJJIL;
        }
        if ((32768 & i2) != 0) {
            z3 = c1367960lap.LJIILL;
        }
        if ((65536 & i2) != 0) {
            i3 = c1367960lap.LJIILLIIL;
        }
        if ((131072 & i2) != 0) {
            interfaceC1386040m3z2 = c1367960lap.LJIIZILJ;
        }
        if ((i2 & 262144) != 0) {
            num2 = c1367960lap.LJIJ;
        }
        c1367960lap.getClass();
        Intrinsics.checkNotNullParameter(showOrHide, "showOrHide");
        Intrinsics.checkNotNullParameter(panelShowFrom, "panelShowFrom");
        Intrinsics.checkNotNullParameter(filterApplyMode, "filterApplyMode");
        Intrinsics.checkNotNullParameter(closePanelFunction, "closePanelFunction");
        Intrinsics.checkNotNullParameter(enableFilterTitleBarCancelAndSave, "enableFilterTitleBarCancelAndSave");
        Intrinsics.checkNotNullParameter(updateItemSelectState, "updateItemSelectState");
        Intrinsics.checkNotNullParameter(updateItemDownloadState, "updateItemDownloadState");
        Intrinsics.checkNotNullParameter(updateItemEditState, "updateItemEditState");
        Intrinsics.checkNotNullParameter(cleanAdjustment, "cleanAdjustment");
        Intrinsics.checkNotNullParameter(showSeekbar, "showSeekbar");
        Intrinsics.checkNotNullParameter(enableCompare, "enableCompare");
        Intrinsics.checkNotNullParameter(showState, "showState");
        return new C1367960lap(z2, showOrHide, panelShowFrom, filterApplyMode, closePanelFunction, enableFilterTitleBarCancelAndSave, updateItemSelectState, updateItemDownloadState, updateItemEditState, cleanAdjustment, adjustmentData2, showSeekbar, enableCompare, showState, c1367660laL2, z3, i3, interfaceC1386040m3z2, num2);
    }

    public C1367960lap(boolean z, UIEvent<Boolean> showOrHide, InfiniFilterApi.ShowPanelFrom panelShowFrom, FilterApplyMode filterApplyMode, InfiniFilterPanelCloseFunction closePanelFunction, UIEvent<Boolean> enableFilterTitleBarCancelAndSave, UIEvent<AdjustmentData> updateItemSelectState, UIEvent<AdjustmentData> updateItemDownloadState, UIEvent<AdjustmentData> updateItemEditState, UIEvent<AdjustmentData> cleanAdjustment, AdjustmentData adjustmentData, UIEvent<Pair<Boolean, AdjustmentData>> showSeekbar, UIEvent<Boolean> enableCompare, UIEvent<Pair<AbstractC1368040lax, List<AdjustmentData>>> showState, C1367660laL c1367660laL, boolean z2, int i, InterfaceC1386040m3z interfaceC1386040m3z, Integer num) {
        Intrinsics.checkNotNullParameter(showOrHide, "showOrHide");
        Intrinsics.checkNotNullParameter(panelShowFrom, "panelShowFrom");
        Intrinsics.checkNotNullParameter(filterApplyMode, "filterApplyMode");
        Intrinsics.checkNotNullParameter(closePanelFunction, "closePanelFunction");
        Intrinsics.checkNotNullParameter(enableFilterTitleBarCancelAndSave, "enableFilterTitleBarCancelAndSave");
        Intrinsics.checkNotNullParameter(updateItemSelectState, "updateItemSelectState");
        Intrinsics.checkNotNullParameter(updateItemDownloadState, "updateItemDownloadState");
        Intrinsics.checkNotNullParameter(updateItemEditState, "updateItemEditState");
        Intrinsics.checkNotNullParameter(cleanAdjustment, "cleanAdjustment");
        Intrinsics.checkNotNullParameter(showSeekbar, "showSeekbar");
        Intrinsics.checkNotNullParameter(enableCompare, "enableCompare");
        Intrinsics.checkNotNullParameter(showState, "showState");
        this.LIZ = z;
        this.LIZIZ = showOrHide;
        this.LIZJ = panelShowFrom;
        this.LIZLLL = filterApplyMode;
        this.LJ = closePanelFunction;
        this.LJFF = enableFilterTitleBarCancelAndSave;
        this.LJI = updateItemSelectState;
        this.LJII = updateItemDownloadState;
        this.LJIIIIZZ = updateItemEditState;
        this.LJIIIZ = cleanAdjustment;
        this.LJIIJ = adjustmentData;
        this.LJIIJJI = showSeekbar;
        this.LJIIL = enableCompare;
        this.LJIILIIL = showState;
        this.LJIILJJIL = c1367660laL;
        this.LJIILL = z2;
        this.LJIILLIIL = i;
        this.LJIIZILJ = interfaceC1386040m3z;
        this.LJIJ = num;
    }
}
