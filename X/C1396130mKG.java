package X;

import com.ss.android.ugc.aweme.brush.BaseBrushUIComponent$createDefaultActions$2;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mKG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396130mKG {
    public final Function2<String, C1396120mKF, Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function0<Unit> LJ;
    public final Function1<Integer, Unit> LJFF;
    public final Function1<Integer, Unit> LJI;
    public final InterfaceC1396320mKZ LJII;
    public final Function1<Integer, Unit> LJIIIIZZ;
    public final InterfaceC1396350mKc LJIIIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1396130mKG) {
            return CheckNpe.checkEqual(((C1396130mKG) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BrushSceneActions:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1396130mKG(Function2 onPaintClicked, Function0 onSaveClicked, Function0 onCancelClick, Function0 onUndoClick, Function0 onClearBrush, Function1 onColorSelect, Function1 onBrushWidthChange, C1396300mKX onBrushDraw, Function1 onSliderMove, BaseBrushUIComponent$createDefaultActions$2 onTouchListener) {
        Intrinsics.checkNotNullParameter(onPaintClicked, "onPaintClicked");
        Intrinsics.checkNotNullParameter(onSaveClicked, "onSaveClicked");
        Intrinsics.checkNotNullParameter(onCancelClick, "onCancelClick");
        Intrinsics.checkNotNullParameter(onUndoClick, "onUndoClick");
        Intrinsics.checkNotNullParameter(onClearBrush, "onClearBrush");
        Intrinsics.checkNotNullParameter(onColorSelect, "onColorSelect");
        Intrinsics.checkNotNullParameter(onBrushWidthChange, "onBrushWidthChange");
        Intrinsics.checkNotNullParameter(onBrushDraw, "onBrushDraw");
        Intrinsics.checkNotNullParameter(onSliderMove, "onSliderMove");
        Intrinsics.checkNotNullParameter(onTouchListener, "onTouchListener");
        this.LIZ = onPaintClicked;
        this.LIZIZ = onSaveClicked;
        this.LIZJ = onCancelClick;
        this.LIZLLL = onUndoClick;
        this.LJ = onClearBrush;
        this.LJFF = onColorSelect;
        this.LJI = onBrushWidthChange;
        this.LJII = onBrushDraw;
        this.LJIIIIZZ = onSliderMove;
        this.LJIIIZ = onTouchListener;
    }
}
