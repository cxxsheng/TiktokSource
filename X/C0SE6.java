package X;

import Y.AObjectS0S0200002_17;
import Y.AObjectS0S0200004_17;
import Y.AObjectS12S0100001_17;
import Y.AObjectS13S0102000_17;
import Y.AObjectS189S0200000_17;
import Y.AObjectS308S0100000_17;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.teen.edit.sticker.infosticker.InfoStickerEditView;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0SE6, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SE6 {
    public C0SVZ LIZIZ;
    public int LIZJ;
    public final InfoStickerEditView LIZLLL;
    public final C0S1H LJ;
    public C0SE8 LJFF;
    public C0SX2 LJI;
    public C0SEA LJII;
    public final Function1<String, EffectCategoryModel> LJIIIIZZ;
    public float[] LJIIJ;
    public Function1<C0SVZ, Unit> LJIIJJI;
    public final List<C0SVZ> LIZ = new ArrayList();
    public final C0SE9 LJIIIZ = C728550SbC.LIZ();

    public final void LIZ() {
        if (this.LIZIZ != null) {
            C0SEB.LIZ("infosep#cancelCurrentStickerSelectState", this.LJ, new AObjectS308S0100000_17(this, 40));
            this.LIZIZ.e = false;
            this.LIZIZ = null;
        }
    }

    public final void LJI() {
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            C0SEB.LIZ("infosep#setEditAlpha", this.LJ, new AObjectS308S0100000_17((C0SVZ) it.next(), 49));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Boolean] */
    public final boolean LIZIZ(C0SVZ c0svz) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = Boolean.FALSE;
        C0SEB.LIZ("infosep#isPinStickerNotVisible", this.LJ, new AObjectS189S0200000_17(objectRef, c0svz, 26));
        return ((Boolean) objectRef.element).booleanValue();
    }

    public final void LJIIIIZZ(C0SVZ c0svz) {
        if (c0svz != null) {
            C0SEB.LIZ("infosep#setTimeOnTouchBegin", this.LJ, new AObjectS189S0200000_17(this, c0svz, 22));
        }
    }

    public final void LIZJ(C0SVZ c0svz) {
        if (c0svz == null) {
            return;
        }
        LIZ();
        C0SEB.LIZ("infosep#onStickerDeleteClick", this.LJ, new AObjectS308S0100000_17(c0svz, 36));
        ((ArrayList) this.LIZ).remove(c0svz);
        this.LIZLLL.invalidate();
        C0SE8 c0se8 = this.LJFF;
        if (c0se8 != null) {
            c0se8.LIZ(c0svz.c);
        }
    }

    public final void LJFF(C0SVZ c0svz) {
        if (c0svz != null && !c0svz.c.isSubtitleRule()) {
            StickerItemModel stickerItemModel = c0svz.c;
            if (stickerItemModel.layerWeight < C0SE7.LIZIZ) {
                stickerItemModel.updateLayerWeight(C0SE7.LIZ());
                C0SEB.LIZ("infosep#aboveStickLayer", this.LJ, new AObjectS308S0100000_17(c0svz, 51));
                Function1<C0SVZ, Unit> function1 = this.LJIIJJI;
                if (function1 != null) {
                    function1.invoke(c0svz);
                }
            }
        }
    }

    public final void LJ(C0SVZ c0svz, float f) {
        c0svz.getClass();
        if (f == 0.0f) {
            return;
        }
        c0svz.c.rotateAngle += f;
        C0SEB.LIZ("infosep#onStickerRotate", this.LJ, new AObjectS308S0100000_17(c0svz, 33));
        c0svz.n.postRotate(f, c0svz.l.centerX(), c0svz.l.centerY());
        c0svz.j = false;
    }

    public final void LIZLLL(C0SVZ c0svz, float f, float f2) {
        c0svz.getClass();
        if (c0svz.c.isLyric()) {
            InfoStickerEditView infoStickerEditView = this.LIZLLL;
            C0SEB.LIZ("infosep#onStickerPositionChange#isLyric", this.LJ, new AObjectS0S0200004_17(this, c0svz, f / infoStickerEditView.c, f2 / infoStickerEditView.d, f, f2, 1));
            return;
        }
        C0SEB.LIZ("infosep#onStickerPositionChange#else", this.LJ, new AObjectS0S0200002_17(this, c0svz, f, f2, 1));
    }

    public final void LJII(C0SVZ c0svz, int i, int i2) {
        StickerItemModel stickerItemModel = c0svz.c;
        stickerItemModel.startTime = i;
        stickerItemModel.endTime = i2;
        int iLJJJJLI = this.LJ.LJJJJLI(i);
        int iLJJJJLI2 = this.LJ.LJJJJLI(i2);
        StickerItemModel stickerItemModel2 = c0svz.c;
        stickerItemModel2.uiStartTime = iLJJJJLI;
        stickerItemModel2.uiEndTime = iLJJJJLI2;
        C0SEB.LIZ("infosep#setTimeBoundary", this.LJ, new AObjectS13S0102000_17(c0svz, i, i2, 1));
    }

    public final void LJIIIZ(C0SVZ c0svz, float f, float f2, float f3) {
        float f4 = c0svz.c.scale * f;
        if (f4 < f2 && f < 1.0f) {
            return;
        }
        if (f4 > f3 && f > 1.0f) {
            return;
        }
        C0SEB.LIZ("infosep#updateStickerScale", this.LJ, new AObjectS12S0100001_17(c0svz, f, 4));
        c0svz.c.scale = f4;
        c0svz.LJIILL(f);
        c0svz.c.stickerDrawScale = c0svz.p;
    }

    public C0SE6(FragmentActivity fragmentActivity, InfoStickerEditView infoStickerEditView, C0S1H c0s1h, Function1 function1) {
        this.LIZLLL = infoStickerEditView;
        this.LJ = c0s1h;
        this.LIZJ = c0s1h.getDuration();
        this.LJIIIIZZ = function1;
        if (fragmentActivity != null) {
            this.LJII = (C0SEA) ViewModelProviders.of(fragmentActivity).get(C0SEA.class);
        }
        int iLLILZIL = c0s1h.LLILZIL();
        int i = C0SE7.LIZ;
        if (iLLILZIL >= i) {
            int i2 = C0SE7.LJ - i;
            int i3 = iLLILZIL + 1;
            C0SE7.LIZ = i3;
            int i4 = i3 + i2;
            C0SE7.LJ = i4;
            int i5 = C0SE7.LIZIZ - C0SE7.LJFF;
            int i6 = i4 + 1;
            C0SE7.LJFF = i6;
            C0SE7.LIZIZ = i6 + i5;
        }
    }
}
