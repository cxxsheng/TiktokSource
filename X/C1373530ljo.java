package X;

import com.bytedance.als.ui.state.UIEvent;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarState;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ljo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1373530ljo {
    public final boolean LIZ;
    public final C772670UCo LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final AbstractC772710UCs LJ;
    public final C0UCY LJFF;
    public final boolean LJI;
    public final List<C0T8Q> LJII;
    public final CommonUiState LJIIIIZZ;
    public final UIEvent<Boolean> LJIIIZ;
    public final C693630R2o<String> LJIIJ;
    public final C693630R2o<Boolean> LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;
    public final int LJIILJJIL;
    public final int LJIILL;
    public final ToolsSeekBarState.Action LJIILLIIL;
    public final boolean LJIIZILJ;
    public final int LJIJ;
    public final int LJIJI;
    public final Integer LJIJJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1373530ljo)) {
            return false;
        }
        C1373530ljo c1373530ljo = (C1373530ljo) obj;
        return this.LIZ == c1373530ljo.LIZ && Intrinsics.areEqual(this.LIZIZ, c1373530ljo.LIZIZ) && this.LIZJ == c1373530ljo.LIZJ && this.LIZLLL == c1373530ljo.LIZLLL && Intrinsics.areEqual(this.LJ, c1373530ljo.LJ) && Intrinsics.areEqual(this.LJFF, c1373530ljo.LJFF) && this.LJI == c1373530ljo.LJI && Intrinsics.areEqual(this.LJII, c1373530ljo.LJII) && this.LJIIIIZZ == c1373530ljo.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1373530ljo.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1373530ljo.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1373530ljo.LJIIJJI) && this.LJIIL == c1373530ljo.LJIIL && this.LJIILIIL == c1373530ljo.LJIILIIL && this.LJIILJJIL == c1373530ljo.LJIILJJIL && this.LJIILL == c1373530ljo.LJIILL && this.LJIILLIIL == c1373530ljo.LJIILLIIL && this.LJIIZILJ == c1373530ljo.LJIIZILJ && this.LJIJ == c1373530ljo.LJIJ && this.LJIJI == c1373530ljo.LJIJI && Intrinsics.areEqual(this.LJIJJ, c1373530ljo.LJIJJ);
    }

    public final int hashCode() {
        int iHashCode = (((((((((((((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31;
        UIEvent<Boolean> uIEvent = this.LJIIIZ;
        int iHashCode2 = (iHashCode + (uIEvent == null ? 0 : uIEvent.hashCode())) * 31;
        C693630R2o<String> c693630R2o = this.LJIIJ;
        int iHashCode3 = (iHashCode2 + (c693630R2o == null ? 0 : c693630R2o.hashCode())) * 31;
        C693630R2o<Boolean> c693630R2o2 = this.LJIIJJI;
        int iHashCode4 = (((((((((((((((((iHashCode3 + (c693630R2o2 == null ? 0 : c693630R2o2.hashCode())) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + this.LJIILJJIL) * 31) + this.LJIILL) * 31) + this.LJIILLIIL.hashCode()) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31) + this.LJIJ) * 31) + this.LJIJI) * 31;
        Integer num = this.LJIJJ;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "GenericTemplateState(panelShow=" + this.LIZ + ", dataSource=" + this.LIZIZ + ", playing=" + this.LIZJ + ", supportPause=" + this.LIZLLL + ", downloadStatus=" + this.LJ + ", editState=" + this.LJFF + ", enterEdit=" + this.LJI + ", chooseExchange=" + this.LJII + ", dataState=" + this.LJIIIIZZ + ", clickPlayControlEvent=" + this.LJIIIZ + ", refreshItem=" + this.LJIIJ + ", topLayoutVisibility=" + this.LJIIJJI + ", supportProgressLayout=" + this.LJIIL + ", showProgress=" + this.LJIILIIL + ", currentTime=" + this.LJIILJJIL + ", totalTime=" + this.LJIILL + ", progressAction=" + this.LJIILLIIL + ", showTimeHint=" + this.LJIIZILJ + ", videoContainerMarginBottomBar=" + this.LJIJ + ", progressMarginHorizontal=" + this.LJIJI + ", playStateRes=" + this.LJIJJ + ')';
    }

    public C1373530ljo(boolean z, C772670UCo dataSource, boolean z2, boolean z3, AbstractC772710UCs downloadStatus, C0UCY editState, boolean z4, List<C0T8Q> chooseExchange, CommonUiState dataState, UIEvent<Boolean> uIEvent, C693630R2o<String> c693630R2o, C693630R2o<Boolean> c693630R2o2, boolean z5, boolean z6, int i, int i2, ToolsSeekBarState.Action progressAction, boolean z7, int i3, int i4, Integer num) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(downloadStatus, "downloadStatus");
        Intrinsics.checkNotNullParameter(editState, "editState");
        Intrinsics.checkNotNullParameter(chooseExchange, "chooseExchange");
        Intrinsics.checkNotNullParameter(dataState, "dataState");
        Intrinsics.checkNotNullParameter(progressAction, "progressAction");
        this.LIZ = z;
        this.LIZIZ = dataSource;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = downloadStatus;
        this.LJFF = editState;
        this.LJI = z4;
        this.LJII = chooseExchange;
        this.LJIIIIZZ = dataState;
        this.LJIIIZ = uIEvent;
        this.LJIIJ = c693630R2o;
        this.LJIIJJI = c693630R2o2;
        this.LJIIL = z5;
        this.LJIILIIL = z6;
        this.LJIILJJIL = i;
        this.LJIILL = i2;
        this.LJIILLIIL = progressAction;
        this.LJIIZILJ = z7;
        this.LJIJ = i3;
        this.LJIJI = i4;
        this.LJIJJ = num;
    }

    public static C1373530ljo LIZ(C1373530ljo c1373530ljo, boolean z, C772670UCo c772670UCo, boolean z2, boolean z3, AbstractC772710UCs abstractC772710UCs, boolean z4, List list, CommonUiState commonUiState, UIEvent uIEvent, C693630R2o c693630R2o, C693630R2o c693630R2o2, boolean z5, boolean z6, int i, int i2, ToolsSeekBarState.Action action, boolean z7, int i3, int i4, int i5) {
        C0UCY editState;
        Integer num;
        int i6 = i4;
        int i7 = i3;
        ToolsSeekBarState.Action progressAction = action;
        int i8 = i;
        boolean z8 = z6;
        boolean z9 = z5;
        boolean z10 = z7;
        C693630R2o c693630R2o3 = c693630R2o;
        UIEvent uIEvent2 = uIEvent;
        CommonUiState dataState = commonUiState;
        List chooseExchange = list;
        boolean z11 = z4;
        AbstractC772710UCs downloadStatus = abstractC772710UCs;
        boolean z12 = z3;
        boolean z13 = z2;
        C772670UCo dataSource = c772670UCo;
        C693630R2o c693630R2o4 = c693630R2o2;
        int i9 = i2;
        boolean z14 = z;
        if ((i5 & 1) != 0) {
            z14 = c1373530ljo.LIZ;
        }
        if ((i5 & 2) != 0) {
            dataSource = c1373530ljo.LIZIZ;
        }
        if ((i5 & 4) != 0) {
            z13 = c1373530ljo.LIZJ;
        }
        if ((i5 & 8) != 0) {
            z12 = c1373530ljo.LIZLLL;
        }
        if ((i5 & 16) != 0) {
            downloadStatus = c1373530ljo.LJ;
        }
        if ((i5 & 32) != 0) {
            editState = c1373530ljo.LJFF;
        } else {
            editState = null;
        }
        if ((i5 & 64) != 0) {
            z11 = c1373530ljo.LJI;
        }
        if ((i5 & 128) != 0) {
            chooseExchange = c1373530ljo.LJII;
        }
        if ((i5 & 256) != 0) {
            dataState = c1373530ljo.LJIIIIZZ;
        }
        if ((i5 & 512) != 0) {
            uIEvent2 = c1373530ljo.LJIIIZ;
        }
        if ((i5 & 1024) != 0) {
            c693630R2o3 = c1373530ljo.LJIIJ;
        }
        if ((i5 & 2048) != 0) {
            c693630R2o4 = c1373530ljo.LJIIJJI;
        }
        if ((i5 & 4096) != 0) {
            z9 = c1373530ljo.LJIIL;
        }
        if ((i5 & 8192) != 0) {
            z8 = c1373530ljo.LJIILIIL;
        }
        if ((i5 & 16384) != 0) {
            i8 = c1373530ljo.LJIILJJIL;
        }
        if ((32768 & i5) != 0) {
            i9 = c1373530ljo.LJIILL;
        }
        if ((65536 & i5) != 0) {
            progressAction = c1373530ljo.LJIILLIIL;
        }
        if ((131072 & i5) != 0) {
            z10 = c1373530ljo.LJIIZILJ;
        }
        if ((262144 & i5) != 0) {
            i7 = c1373530ljo.LJIJ;
        }
        if ((524288 & i5) != 0) {
            i6 = c1373530ljo.LJIJI;
        }
        if ((i5 & 1048576) != 0) {
            num = c1373530ljo.LJIJJ;
        } else {
            num = null;
        }
        c1373530ljo.getClass();
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(downloadStatus, "downloadStatus");
        Intrinsics.checkNotNullParameter(editState, "editState");
        Intrinsics.checkNotNullParameter(chooseExchange, "chooseExchange");
        Intrinsics.checkNotNullParameter(dataState, "dataState");
        Intrinsics.checkNotNullParameter(progressAction, "progressAction");
        UIEvent uIEvent3 = uIEvent2;
        C693630R2o c693630R2o5 = c693630R2o3;
        C693630R2o c693630R2o6 = c693630R2o4;
        return new C1373530ljo(z14, dataSource, z13, z12, downloadStatus, editState, z11, chooseExchange, dataState, uIEvent3, c693630R2o5, c693630R2o6, z9, z8, i8, i9, progressAction, z10, i7, i6, num);
    }
}
