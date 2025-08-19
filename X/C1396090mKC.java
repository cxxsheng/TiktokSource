package X;

import com.bytedance.ies.nle.editor_jni.INLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.ss.android.ugc.aweme.tools.infini.brush.ui.InfiniBrushUIComponentV2$sceneActions$1$3;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mKC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396090mKC {
    public final Function0<NLEEditor> LIZ;
    public final Function0<INLEPlayer> LIZIZ;
    public final Function0<Pair<Float, Float>> LIZJ;
    public final InterfaceC1396320mKZ LIZLLL;
    public final Function0<Unit> LJ;
    public final Function0<Unit> LJFF;
    public final Function0<List<C1396110mKE>> LJI;
    public final Function4<C1396110mKE, Boolean, Boolean, Boolean, Unit> LJII;
    public final Function1<Function0<Unit>, Unit> LJIIIIZZ;
    public final Function1<Function0<Unit>, Unit> LJIIIZ;
    public final Function1<Function0<Unit>, Unit> LJIIJ;
    public final Function1<Function0<Unit>, Unit> LJIIJJI;
    public final Function1<Integer, Unit> LJIIL;
    public final Function1<Integer, Unit> LJIILIIL;
    public final Function0<Unit> LJIILJJIL;
    public final Function0<Unit> LJIILL;
    public final Function0<Unit> LJIILLIIL;
    public final Function0<Boolean> LJIIZILJ;
    public final Function1<Function0<Unit>, Unit> LJIJ;
    public final Function1<String, Boolean> LJIJI;
    public final Function1<C1396110mKE, Boolean> LJIJJ;
    public final Function0<Unit> LJIJJLI;
    public final Function1<Float, Unit> LJIL;
    public final Function0<Unit> LJJ;
    public final Function1<Integer, Unit> LJJI;
    public final Function0<Unit> LJJIFFI;
    public final Function0<Unit> LJJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, this.LJIILL, this.LJIILLIIL, this.LJIIZILJ, this.LJIJ, this.LJIJI, this.LJIJJ, this.LJIJJLI, this.LJIL, this.LJJ, this.LJJI, this.LJJIFFI, this.LJJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1396090mKC) {
            return CheckNpe.checkEqual(((C1396090mKC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniBrushActions:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1396090mKC(Function0 editor, Function0 player, Function0 canvasSize, InfiniBrushUIComponentV2$sceneActions$1$3 onBrushDraw, Function0 save, Function0 cancel, Function0 pencilList, Function4 setPencil, Function1 onArrowClick, Function1 onPaintClick, Function1 highLightClick, Function1 eraserClick, Function1 selectColor, Function1 seekChane, Function0 onUndoClick, Function0 onUndoLongClick, Function0 onRedoClick, Function0 isFetchList, Function1 downloadListSuccessCallback, Function1 isPaintDownLoad, Function1 isEffectDownLoad, Function0 mobClickColorBtn, Function1 mobCanvasPinch, Function0 mobClickThicknessBtn, Function1 mobAdjustEnd, Function0 mobSelectColor, Function0 mobFloatingWindowMove) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(canvasSize, "canvasSize");
        Intrinsics.checkNotNullParameter(onBrushDraw, "onBrushDraw");
        Intrinsics.checkNotNullParameter(save, "save");
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        Intrinsics.checkNotNullParameter(pencilList, "pencilList");
        Intrinsics.checkNotNullParameter(setPencil, "setPencil");
        Intrinsics.checkNotNullParameter(onArrowClick, "onArrowClick");
        Intrinsics.checkNotNullParameter(onPaintClick, "onPaintClick");
        Intrinsics.checkNotNullParameter(highLightClick, "highLightClick");
        Intrinsics.checkNotNullParameter(eraserClick, "eraserClick");
        Intrinsics.checkNotNullParameter(selectColor, "selectColor");
        Intrinsics.checkNotNullParameter(seekChane, "seekChane");
        Intrinsics.checkNotNullParameter(onUndoClick, "onUndoClick");
        Intrinsics.checkNotNullParameter(onUndoLongClick, "onUndoLongClick");
        Intrinsics.checkNotNullParameter(onRedoClick, "onRedoClick");
        Intrinsics.checkNotNullParameter(isFetchList, "isFetchList");
        Intrinsics.checkNotNullParameter(downloadListSuccessCallback, "downloadListSuccessCallback");
        Intrinsics.checkNotNullParameter(isPaintDownLoad, "isPaintDownLoad");
        Intrinsics.checkNotNullParameter(isEffectDownLoad, "isEffectDownLoad");
        Intrinsics.checkNotNullParameter(mobClickColorBtn, "mobClickColorBtn");
        Intrinsics.checkNotNullParameter(mobCanvasPinch, "mobCanvasPinch");
        Intrinsics.checkNotNullParameter(mobClickThicknessBtn, "mobClickThicknessBtn");
        Intrinsics.checkNotNullParameter(mobAdjustEnd, "mobAdjustEnd");
        Intrinsics.checkNotNullParameter(mobSelectColor, "mobSelectColor");
        Intrinsics.checkNotNullParameter(mobFloatingWindowMove, "mobFloatingWindowMove");
        this.LIZ = editor;
        this.LIZIZ = player;
        this.LIZJ = canvasSize;
        this.LIZLLL = onBrushDraw;
        this.LJ = save;
        this.LJFF = cancel;
        this.LJI = pencilList;
        this.LJII = setPencil;
        this.LJIIIIZZ = onArrowClick;
        this.LJIIIZ = onPaintClick;
        this.LJIIJ = highLightClick;
        this.LJIIJJI = eraserClick;
        this.LJIIL = selectColor;
        this.LJIILIIL = seekChane;
        this.LJIILJJIL = onUndoClick;
        this.LJIILL = onUndoLongClick;
        this.LJIILLIIL = onRedoClick;
        this.LJIIZILJ = isFetchList;
        this.LJIJ = downloadListSuccessCallback;
        this.LJIJI = isPaintDownLoad;
        this.LJIJJ = isEffectDownLoad;
        this.LJIJJLI = mobClickColorBtn;
        this.LJIL = mobCanvasPinch;
        this.LJJ = mobClickThicknessBtn;
        this.LJJI = mobAdjustEnd;
        this.LJJIFFI = mobSelectColor;
        this.LJJII = mobFloatingWindowMove;
    }
}
