package androidx.compose.ui.text;

import X.AbstractC390430FCk;
import X.C0F22;
import X.C0F43;
import X.C0FB8;
import X.C0FD6;
import X.C0FEE;
import X.C0FHX;
import X.C0FI8;
import X.C0FIU;
import X.C0FIX;
import X.C0FJ2;
import X.C0FJL;
import X.C1CND;
import X.C2231771CGm;
import X.C370530EXw;
import X.C386410Eyi;
import X.C391920FId;
import X.C392110FIw;
import X.C393840FPn;
import X.C393930FPw;
import X.InterfaceC372460EcD;
import X.InterfaceC391710FHi;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.TextUtils;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Lazy;

/* loaded from: classes54.dex */
public final class AndroidParagraph implements InterfaceC391710FHi {
    public final C0FIU LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final C393840FPn LIZLLL;
    public final CharSequence LJ;
    public final List<C370530EXw> LJFF;
    public final Lazy LJI;

    @Override // X.InterfaceC391710FHi
    public final List<C370530EXw> LJIIJJI() {
        return this.LJFF;
    }

    @Override // X.InterfaceC391710FHi
    public final float LJIIIIZZ() {
        return this.LIZLLL.LIZIZ(0);
    }

    public final float LJIILJJIL() {
        return this.LIZ.LIZJ();
    }

    @Override // X.InterfaceC391710FHi
    public final float getHeight() {
        return this.LIZLLL.LIZ();
    }

    @Override // X.InterfaceC391710FHi
    public final float getWidth() {
        return C0F43.LJII(this.LIZJ);
    }

    @Override // X.InterfaceC391710FHi
    public final float LJFF() {
        return this.LIZLLL.LIZIZ(r1.LJ - 1);
    }

    @Override // X.InterfaceC391710FHi
    public final float LIZIZ(int i) {
        return this.LIZLLL.LJFF(i);
    }

    @Override // X.InterfaceC391710FHi
    public final int LIZJ(int i) {
        return this.LIZLLL.LJ(i);
    }

    @Override // X.InterfaceC391710FHi
    public final int LIZLLL(int i) {
        return this.LIZLLL.LIZLLL.getLineStart(i);
    }

    @Override // X.InterfaceC391710FHi
    public final int LJIIJ(float f) {
        C393840FPn c393840FPn = this.LIZLLL;
        return c393840FPn.LIZLLL.getLineForVertical(((int) f) - c393840FPn.LJFF);
    }

    public final ResolvedTextDirection LJIILIIL(int i) {
        if (this.LIZLLL.LIZLLL.isRtlCharAt(i)) {
            return ResolvedTextDirection.Rtl;
        }
        return ResolvedTextDirection.Ltr;
    }

    @Override // X.InterfaceC391710FHi
    public final ResolvedTextDirection LIZ(int i) {
        if (this.LIZLLL.LIZLLL.getParagraphDirection(this.LIZLLL.LJ(i)) == 1) {
            return ResolvedTextDirection.Ltr;
        }
        return ResolvedTextDirection.Rtl;
    }

    public final void LJIILL(InterfaceC372460EcD interfaceC372460EcD) {
        Canvas canvasLIZ = C0FB8.LIZ(interfaceC372460EcD);
        if (this.LIZLLL.LIZJ) {
            canvasLIZ.save();
            canvasLIZ.clipRect(0.0f, 0.0f, getWidth(), getHeight());
        }
        C393840FPn c393840FPn = this.LIZLLL;
        if (canvasLIZ.getClipBounds(c393840FPn.LJIILIIL)) {
            int i = c393840FPn.LJFF;
            if (i != 0) {
                canvasLIZ.translate(0.0f, i);
            }
            C2231771CGm c2231771CGm = C1CND.LIZ;
            c2231771CGm.LIZ = canvasLIZ;
            c393840FPn.LIZLLL.draw(c2231771CGm);
            int i2 = c393840FPn.LJFF;
            if (i2 != 0) {
                canvasLIZ.translate(0.0f, (-1) * i2);
            }
        }
        if (this.LIZLLL.LIZJ) {
            canvasLIZ.restore();
        }
    }

    @Override // X.InterfaceC391710FHi
    public final C370530EXw LJI(int i) {
        boolean z;
        float fLJII;
        float fLJII2;
        if (i >= 0 && i < this.LJ.length()) {
            C393840FPn c393840FPn = this.LIZLLL;
            int iLJ = c393840FPn.LJ(i);
            float fLJFF = c393840FPn.LJFF(iLJ);
            float fLIZJ = c393840FPn.LIZJ(iLJ);
            if (c393840FPn.LIZLLL.getParagraphDirection(iLJ) == 1) {
                z = true;
            } else {
                z = false;
            }
            boolean zIsRtlCharAt = c393840FPn.LIZLLL.isRtlCharAt(i);
            if (z) {
                if (!zIsRtlCharAt) {
                    fLJII = c393840FPn.LJI(i, false);
                    fLJII2 = c393840FPn.LJI(i + 1, true);
                } else {
                    fLJII2 = c393840FPn.LJII(i, false);
                    fLJII = c393840FPn.LJII(i + 1, true);
                }
            } else if (zIsRtlCharAt) {
                fLJII2 = c393840FPn.LJI(i, false);
                fLJII = c393840FPn.LJI(i + 1, true);
            } else {
                fLJII = c393840FPn.LJII(i, false);
                fLJII2 = c393840FPn.LJII(i + 1, true);
            }
            RectF rectF = new RectF(fLJII, fLJFF, fLJII2, fLIZJ);
            return new C370530EXw(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("offset(");
        sb.append(i);
        sb.append(") is out of bounds [0,");
        sb.append(this.LJ.length());
        sb.append(')');
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    @Override // X.InterfaceC391710FHi
    public final int LJIIIZ(int i, boolean z) {
        if (z) {
            C393840FPn c393840FPn = this.LIZLLL;
            if (c393840FPn.LIZLLL.getEllipsisStart(i) == 0) {
                C393930FPw c393930FPw = (C393930FPw) c393840FPn.LJIILJJIL.getValue();
                return c393930FPw.LIZJ(c393930FPw.LIZ.getLineEnd(i), c393930FPw.LIZ.getLineStart(i));
            }
            return c393840FPn.LIZLLL.getEllipsisStart(i) + c393840FPn.LIZLLL.getLineStart(i);
        }
        return this.LIZLLL.LIZLLL(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f2  */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.List<X.0EXw>] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v9, types: [android.text.Spannable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AndroidParagraph(X.C0FIU r25, int r26, boolean r27, long r28) {
        /*
            Method dump skipped, instructions count: 646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.AndroidParagraph.<init>(X.0FIU, int, boolean, long):void");
    }

    @Override // X.InterfaceC391710FHi
    public final void LJII(InterfaceC372460EcD interfaceC372460EcD, long j, C0FD6 c0fd6, C0FIX c0fix, AbstractC390430FCk abstractC390430FCk, int i) {
        C0FEE c0fee = this.LIZ.LJI;
        int i2 = c0fee.LIZ.LIZIZ;
        c0fee.LIZIZ(j);
        c0fee.LIZLLL(c0fd6);
        c0fee.LJ(c0fix);
        c0fee.LIZJ(abstractC390430FCk);
        c0fee.LIZ.LIZJ(i);
        LJIILL(interfaceC372460EcD);
        this.LIZ.LJI.LIZ.LIZJ(i2);
    }

    @Override // X.InterfaceC391710FHi
    public final void LJ(InterfaceC372460EcD interfaceC372460EcD, C0F22 c0f22, float f, C0FD6 c0fd6, C0FIX c0fix, AbstractC390430FCk abstractC390430FCk, int i) {
        C0FEE c0fee = this.LIZ.LJI;
        int i2 = c0fee.LIZ.LIZIZ;
        c0fee.LIZ(c0f22, C386410Eyi.LIZ(getWidth(), getHeight()), f);
        c0fee.LIZLLL(c0fd6);
        c0fee.LJ(c0fix);
        c0fee.LIZJ(abstractC390430FCk);
        c0fee.LIZ.LIZJ(i);
        LJIILL(interfaceC372460EcD);
        this.LIZ.LJI.LIZ.LIZJ(i2);
    }

    public final C393840FPn LJIIL(int i, int i2, TextUtils.TruncateAt truncateAt, int i3, int i4, int i5, int i6, int i7) {
        boolean z;
        C391920FId c391920FId;
        CharSequence charSequence = this.LJ;
        float width = getWidth();
        C0FIU c0fiu = this.LIZ;
        C0FEE c0fee = c0fiu.LJI;
        int i8 = c0fiu.LJIIJJI;
        C0FJL c0fjl = c0fiu.LJIIIIZZ;
        C0FI8 c0fi8 = c0fiu.LIZIZ;
        C392110FIw c392110FIw = C0FJ2.LIZ;
        C0FHX c0fhx = c0fi8.LIZJ;
        if (c0fhx != null && (c391920FId = c0fhx.LIZ) != null) {
            z = c391920FId.LIZ;
        } else {
            z = false;
        }
        return new C393840FPn(charSequence, width, c0fee, i, truncateAt, i8, z, i3, i5, i6, i7, i4, i2, c0fjl);
    }
}
