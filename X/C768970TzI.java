package X;

import android.graphics.Rect;
import com.bytedance.als.ui.state.UIEvent;
import com.ss.android.ugc.aweme.tools.infini.unifyeditor.previewgesture.crop.UnifyEditorCropPreviewApi;
import com.ss.android.ugc.aweme.tools.seekbar.ToolsSeekBarState;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TzI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C768970TzI {
    public final C767630Tx8 LIZ;
    public final Pair<Integer, Integer> LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final ToolsSeekBarState.Action LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final UIEvent<C767620Tx7> LJII;
    public final UIEvent<Unit> LJIIIIZZ;
    public final UIEvent<Unit> LJIIIZ;
    public final UIEvent<UnifyEditorCropPreviewApi.SaveCropInfoFrom> LJIIJ;
    public final UIEvent<C767610Tx6> LJIIJJI;
    public final Rect LJIIL;
    public final boolean LJIILIIL;
    public final boolean LJIILJJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C768970TzI)) {
            return false;
        }
        C768970TzI c768970TzI = (C768970TzI) obj;
        return Intrinsics.areEqual(this.LIZ, c768970TzI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c768970TzI.LIZIZ) && this.LIZJ == c768970TzI.LIZJ && this.LIZLLL == c768970TzI.LIZLLL && this.LJ == c768970TzI.LJ && this.LJFF == c768970TzI.LJFF && this.LJI == c768970TzI.LJI && Intrinsics.areEqual(this.LJII, c768970TzI.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c768970TzI.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c768970TzI.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c768970TzI.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c768970TzI.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c768970TzI.LJIIL) && this.LJIILIIL == c768970TzI.LJIILIIL && this.LJIILJJIL == c768970TzI.LJIILJJIL;
    }

    public final int hashCode() {
        C767630Tx8 c767630Tx8 = this.LIZ;
        int iHashCode = (((((((((((((c767630Tx8 == null ? 0 : c767630Tx8.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        UIEvent<C767620Tx7> uIEvent = this.LJII;
        int iHashCode2 = (iHashCode + (uIEvent == null ? 0 : uIEvent.hashCode())) * 31;
        UIEvent<Unit> uIEvent2 = this.LJIIIIZZ;
        int iHashCode3 = (iHashCode2 + (uIEvent2 == null ? 0 : uIEvent2.hashCode())) * 31;
        UIEvent<Unit> uIEvent3 = this.LJIIIZ;
        int iHashCode4 = (iHashCode3 + (uIEvent3 == null ? 0 : uIEvent3.hashCode())) * 31;
        UIEvent<UnifyEditorCropPreviewApi.SaveCropInfoFrom> uIEvent4 = this.LJIIJ;
        int iHashCode5 = (iHashCode4 + (uIEvent4 == null ? 0 : uIEvent4.hashCode())) * 31;
        UIEvent<C767610Tx6> uIEvent5 = this.LJIIJJI;
        return ((((((iHashCode5 + (uIEvent5 != null ? uIEvent5.hashCode() : 0)) * 31) + this.LJIIL.hashCode()) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + (this.LJIILJJIL ? 1231 : 1237);
    }

    public final String toString() {
        return "UnifyEditorCropPreviewState(curCropLayerData=" + this.LIZ + ", previewMargin=" + this.LIZIZ + ", currentPlayTime=" + this.LIZJ + ", totalPlayTime=" + this.LIZLLL + ", progressAction=" + this.LJ + ", showTimeHint=" + this.LJFF + ", supportProgress=" + this.LJI + ", ratioClick=" + this.LJII + ", rotationClick=" + this.LJIIIIZZ + ", mirrorClick=" + this.LJIIIZ + ", saveCropInfo=" + this.LJIIJ + ", resetEvent=" + this.LJIIJJI + ", previewSize=" + this.LJIIL + ", showState=" + this.LJIILIIL + ", blockAll=" + this.LJIILJJIL + ')';
    }

    public C768970TzI(C767630Tx8 c767630Tx8, Pair<Integer, Integer> previewMargin, int i, int i2, ToolsSeekBarState.Action progressAction, boolean z, boolean z2, UIEvent<C767620Tx7> uIEvent, UIEvent<Unit> uIEvent2, UIEvent<Unit> uIEvent3, UIEvent<UnifyEditorCropPreviewApi.SaveCropInfoFrom> uIEvent4, UIEvent<C767610Tx6> uIEvent5, Rect previewSize, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(previewMargin, "previewMargin");
        Intrinsics.checkNotNullParameter(progressAction, "progressAction");
        Intrinsics.checkNotNullParameter(previewSize, "previewSize");
        this.LIZ = c767630Tx8;
        this.LIZIZ = previewMargin;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = progressAction;
        this.LJFF = z;
        this.LJI = z2;
        this.LJII = uIEvent;
        this.LJIIIIZZ = uIEvent2;
        this.LJIIIZ = uIEvent3;
        this.LJIIJ = uIEvent4;
        this.LJIIJJI = uIEvent5;
        this.LJIIL = previewSize;
        this.LJIILIIL = z3;
        this.LJIILJJIL = z4;
    }

    public static C768970TzI LIZ(C768970TzI c768970TzI, C767630Tx8 c767630Tx8, Pair pair, int i, int i2, ToolsSeekBarState.Action action, boolean z, boolean z2, UIEvent uIEvent, UIEvent uIEvent2, UIEvent uIEvent3, UIEvent uIEvent4, UIEvent uIEvent5, Rect rect, boolean z3, boolean z4, int i3) {
        boolean z5 = z4;
        boolean z6 = z3;
        Rect previewSize = rect;
        UIEvent uIEvent6 = uIEvent5;
        UIEvent uIEvent7 = uIEvent4;
        UIEvent uIEvent8 = uIEvent3;
        UIEvent uIEvent9 = uIEvent2;
        UIEvent uIEvent10 = uIEvent;
        boolean z7 = z2;
        boolean z8 = z;
        ToolsSeekBarState.Action progressAction = action;
        int i4 = i2;
        int i5 = i;
        Pair previewMargin = pair;
        C767630Tx8 c767630Tx82 = c767630Tx8;
        if ((i3 & 1) != 0) {
            c767630Tx82 = c768970TzI.LIZ;
        }
        if ((i3 & 2) != 0) {
            previewMargin = c768970TzI.LIZIZ;
        }
        if ((i3 & 4) != 0) {
            i5 = c768970TzI.LIZJ;
        }
        if ((i3 & 8) != 0) {
            i4 = c768970TzI.LIZLLL;
        }
        if ((i3 & 16) != 0) {
            progressAction = c768970TzI.LJ;
        }
        if ((i3 & 32) != 0) {
            z8 = c768970TzI.LJFF;
        }
        if ((i3 & 64) != 0) {
            z7 = c768970TzI.LJI;
        }
        if ((i3 & 128) != 0) {
            uIEvent10 = c768970TzI.LJII;
        }
        if ((i3 & 256) != 0) {
            uIEvent9 = c768970TzI.LJIIIIZZ;
        }
        if ((i3 & 512) != 0) {
            uIEvent8 = c768970TzI.LJIIIZ;
        }
        if ((i3 & 1024) != 0) {
            uIEvent7 = c768970TzI.LJIIJ;
        }
        if ((i3 & 2048) != 0) {
            uIEvent6 = c768970TzI.LJIIJJI;
        }
        if ((i3 & 4096) != 0) {
            previewSize = c768970TzI.LJIIL;
        }
        if ((i3 & 8192) != 0) {
            z6 = c768970TzI.LJIILIIL;
        }
        if ((i3 & 16384) != 0) {
            z5 = c768970TzI.LJIILJJIL;
        }
        c768970TzI.getClass();
        Intrinsics.checkNotNullParameter(previewMargin, "previewMargin");
        Intrinsics.checkNotNullParameter(progressAction, "progressAction");
        Intrinsics.checkNotNullParameter(previewSize, "previewSize");
        int i6 = i5;
        return new C768970TzI(c767630Tx82, previewMargin, i6, i4, progressAction, z8, z7, uIEvent10, uIEvent9, uIEvent8, uIEvent7, uIEvent6, previewSize, z6, z5);
    }
}
