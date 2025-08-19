package X;

import android.text.TextPaint;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0FEE, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FEE extends TextPaint {
    public final C0FJN LIZ;
    public C0FIX LIZIZ;
    public C0FD6 LIZJ;
    public AbstractC390430FCk LIZLLL;

    public C0FEE(float f) {
        super(1);
        ((TextPaint) this).density = f;
        this.LIZ = new C0FJN(this);
        this.LIZIZ = C0FIX.LIZIZ;
        this.LIZJ = C0FD6.LIZLLL;
    }

    public final void LIZIZ(long j) {
        if (j != C0FBA.LJII) {
            this.LIZ.LJII(j);
            this.LIZ.LJIIIZ(null);
        }
    }

    public final void LIZLLL(C0FD6 c0fd6) {
        if (c0fd6 != null && !Intrinsics.areEqual(this.LIZJ, c0fd6)) {
            this.LIZJ = c0fd6;
            if (Intrinsics.areEqual(c0fd6, C0FD6.LIZLLL)) {
                clearShadowLayer();
                return;
            }
            C0FD6 c0fd62 = this.LIZJ;
            float f = c0fd62.LIZJ;
            if (f == 0.0f) {
                f = Float.MIN_VALUE;
            }
            setShadowLayer(f, C0EYM.LIZLLL(c0fd62.LIZIZ), C0EYM.LJ(this.LIZJ.LIZIZ), C0FB9.LJII(this.LIZJ.LIZ));
        }
    }

    public final void LJ(C0FIX c0fix) {
        if (c0fix != null && !Intrinsics.areEqual(this.LIZIZ, c0fix)) {
            this.LIZIZ = c0fix;
            setUnderlineText(c0fix.LIZ(C0FIX.LIZJ));
            setStrikeThruText(this.LIZIZ.LIZ(C0FIX.LIZLLL));
        }
    }

    public final void LIZJ(AbstractC390430FCk abstractC390430FCk) {
        if (abstractC390430FCk != null && !Intrinsics.areEqual(this.LIZLLL, abstractC390430FCk)) {
            this.LIZLLL = abstractC390430FCk;
            if (Intrinsics.areEqual(abstractC390430FCk, C390410FCi.LIZ)) {
                this.LIZ.LIZIZ(0);
                return;
            }
            if (!(abstractC390430FCk instanceof C390400FCh)) {
                return;
            }
            this.LIZ.LIZIZ(1);
            C390400FCh c390400FCh = (C390400FCh) abstractC390430FCk;
            this.LIZ.setStrokeWidth(c390400FCh.LIZ);
            C0FJN c0fjn = this.LIZ;
            c0fjn.LIZ.setStrokeMiter(c390400FCh.LIZIZ);
            this.LIZ.LJIIL(c390400FCh.LIZLLL);
            this.LIZ.LJIIJJI(c390400FCh.LIZJ);
            this.LIZ.LIZLLL(c390400FCh.LJ);
        }
    }

    public final void LIZ(C0F22 c0f22, long j, float f) {
        float fCoerceIn;
        if (((c0f22 instanceof C0F4U) && ((C0F4U) c0f22).LIZIZ != C0FBA.LJII) || ((c0f22 instanceof C0F4T) && j != C387000Ezf.LIZJ)) {
            C0FJN c0fjn = this.LIZ;
            if (Float.isNaN(f)) {
                fCoerceIn = this.LIZ.getAlpha();
            } else {
                fCoerceIn = RangesKt___RangesKt.coerceIn(f, 0.0f, 1.0f);
            }
            c0f22.LIZ(fCoerceIn, j, c0fjn);
            return;
        }
        if (c0f22 != null) {
            return;
        }
        this.LIZ.LJIIIZ(null);
    }
}
