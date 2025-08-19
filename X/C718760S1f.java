package X;

import Y.AObjectS0S0200002_17;
import Y.AObjectS0S0200004_17;
import Y.AObjectS12S0100001_17;
import Y.AObjectS13S0102000_17;
import Y.AObjectS189S0200000_17;
import Y.AObjectS308S0100000_17;
import Y.AObjectS4S0200001_17;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.InfoStickerEditView;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0S1f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C718760S1f {
    public C0SVY LIZIZ;
    public int LIZJ;
    public final InfoStickerEditView LIZLLL;
    public final C0S1H LJ;
    public InterfaceC718740S1d LJFF;
    public InterfaceC726750SVy LJI;
    public final Function1<String, EffectCategoryModel> LJII;
    public final EditInfoStickerConfigure LJIIIZ;
    public float[] LJIIJ;
    public Function1<C0SVY, Unit> LJIIJJI;
    public final List<C0SVY> LIZ = new ArrayList();
    public final InterfaceC699930RQu LJIIIIZZ = CukaieManifest.LJFF();

    public final void LIZ() {
        C0SVY c0svy = this.LIZIZ;
        if (c0svy != null) {
            if (!c0svy.q) {
                C715310Ruw.LIZLLL("infosep#cancelCurrentStickerSelectState", this.LJ, new AObjectS308S0100000_17(this, 7));
                this.LIZIZ.e = false;
            }
            this.LIZIZ = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Boolean] */
    public final boolean LIZIZ(C0SVY c0svy) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = Boolean.FALSE;
        C715310Ruw.LIZLLL("infosep#isPinStickerNotVisible", this.LJ, new AObjectS189S0200000_17(objectRef, c0svy, 4));
        return ((Boolean) objectRef.element).booleanValue();
    }

    public final void LJII(C0SVY c0svy) {
        if (c0svy != null && ((ArrayList) this.LIZ).contains(c0svy) && !c0svy.q) {
            C715310Ruw.LIZLLL("infosep#restoreTimeOnTouchEnd", this.LJ, new AObjectS189S0200000_17(this, c0svy, 3));
        }
    }

    public final void LJIIIIZZ(C0SVY c0svy) {
        boolean z;
        if (!c0svy.LJIILIIL() && c0svy.q) {
            z = false;
        } else {
            z = true;
        }
        c0svy.e = z;
        this.LIZIZ = c0svy;
    }

    public final void LJIIIZ(C0SVY c0svy) {
        if (c0svy != null && !c0svy.q) {
            C715310Ruw.LIZLLL("infosep#setTimeOnTouchBegin", this.LJ, new AObjectS189S0200000_17(this, c0svy, 7));
        }
    }

    public final void LJI(C0SVY c0svy) {
        if (c0svy != null && !c0svy.c.isSubtitleRule()) {
            StickerItemModel stickerItemModel = c0svy.c;
            if (stickerItemModel.layerWeight < C718750S1e.LIZIZ) {
                stickerItemModel.updateLayerWeight(C718750S1e.LIZ());
                C715310Ruw.LIZLLL("infosep#aboveStickLayer", this.LJ, new AObjectS308S0100000_17(c0svy, 11));
                Function1<C0SVY, Unit> function1 = this.LJIIJJI;
                if (function1 != null) {
                    function1.invoke(c0svy);
                }
            }
        }
    }

    public final boolean LIZJ(C0SVY c0svy, int i) {
        if (c0svy.q) {
            StickerItemModel stickerItemModel = c0svy.c;
            if (i >= stickerItemModel.startTime && i <= stickerItemModel.endTime) {
                return true;
            }
            return false;
        }
        StickerItemModel stickerItemModel2 = c0svy.c;
        if ((i >= stickerItemModel2.startTime && i <= stickerItemModel2.endTime) || c0svy.equals(this.LIZIZ)) {
            return true;
        }
        return false;
    }

    public final void LJ(C0SVY c0svy, float f) {
        if (c0svy.q || f == 0.0f) {
            return;
        }
        c0svy.c.rotateAngle += f;
        C715310Ruw.LIZLLL("infosep#onStickerRotate", this.LJ, new AObjectS308S0100000_17(c0svy, 4));
        c0svy.n.postRotate(f, c0svy.l.centerX(), c0svy.l.centerY());
        c0svy.j = false;
    }

    public final void LJFF(C0SVY c0svy, float f) {
        if (c0svy.q) {
            if (!c0svy.c.isSubtitleRule()) {
                C715310Ruw.LIZLLL("infosep#onStickerScale", this.LJ, new AObjectS4S0200001_17(f, this, c0svy, 1));
            }
        } else if (c0svy.c.isMagnifier()) {
            LJIIJ(c0svy, f, c0svy.a, c0svy.b);
        } else {
            LJIIJ(c0svy, f, c0svy.a, Float.MAX_VALUE);
        }
    }

    public final void LJIIJJI(C0SVY c0svy, int i, int i2) {
        if (c0svy != null) {
            StickerItemModel stickerItemModel = c0svy.c;
            stickerItemModel.startTime = i;
            stickerItemModel.endTime = i2;
            int iLJJJJLI = this.LJ.LJJJJLI(i);
            int iLJJJJLI2 = this.LJ.LJJJJLI(i2);
            StickerItemModel stickerItemModel2 = c0svy.c;
            stickerItemModel2.uiStartTime = iLJJJJLI;
            stickerItemModel2.uiEndTime = iLJJJJLI2;
            C715310Ruw.LIZLLL("infosep#setTimeBoundary", this.LJ, new AObjectS13S0102000_17(c0svy, i, i2, 0));
        }
    }

    public final void LIZLLL(C0SVY c0svy, float f, float f2) {
        if (c0svy.q) {
            C715310Ruw.LIZLLL("infosep#onStickerPositionChange#isSubtitle", this.LJ, new AObjectS4S0200001_17(f2, this, c0svy, 0));
            return;
        }
        if (c0svy.c.isLyric()) {
            InfoStickerEditView infoStickerEditView = this.LIZLLL;
            C715310Ruw.LIZLLL("infosep#onStickerPositionChange#isLyric", this.LJ, new AObjectS0S0200004_17(this, c0svy, f / infoStickerEditView.c, f2 / infoStickerEditView.d, f, f2, 0));
            return;
        }
        C715310Ruw.LIZLLL("infosep#onStickerPositionChange#else", this.LJ, new AObjectS0S0200002_17(this, c0svy, f, f2, 0));
    }

    public C718760S1f(InfoStickerEditView infoStickerEditView, C0S1H c0s1h, Function1 function1, EditInfoStickerConfigure editInfoStickerConfigure) {
        this.LIZLLL = infoStickerEditView;
        this.LJ = c0s1h;
        this.LIZJ = c0s1h.getDuration();
        this.LJII = function1;
        this.LJIIIZ = editInfoStickerConfigure;
        int iLLILZIL = c0s1h.LLILZIL();
        int i = C718750S1e.LIZ;
        if (iLLILZIL >= i) {
            int i2 = C718750S1e.LIZLLL - i;
            int i3 = iLLILZIL + 1;
            C718750S1e.LIZ = i3;
            int i4 = i3 + i2;
            C718750S1e.LIZLLL = i4;
            int i5 = C718750S1e.LIZIZ - C718750S1e.LJ;
            int i6 = i4 + 1;
            C718750S1e.LJ = i6;
            C718750S1e.LIZIZ = i6 + i5;
        }
    }

    public final void LJIIJ(C0SVY c0svy, float f, float f2, float f3) {
        float f4 = c0svy.c.scale * f;
        if (f4 < f2 && f < 1.0f) {
            return;
        }
        if (f4 > f3 && f > 1.0f) {
            return;
        }
        C715310Ruw.LIZLLL("infosep#updateStickerScale", this.LJ, new AObjectS12S0100001_17(c0svy, f, 0));
        c0svy.c.scale = f4;
        c0svy.LJIJJ(f);
        c0svy.c.stickerDrawScale = c0svy.p;
    }
}
