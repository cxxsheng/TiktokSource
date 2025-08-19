package X;

import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import kotlin.Lazy;

/* renamed from: X.0FPn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C393840FPn {
    public final boolean LIZ;
    public final boolean LIZJ;
    public final Layout LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final float LJII;
    public final float LJIIIIZZ;
    public final boolean LJIIIZ;
    public final Paint.FontMetricsInt LJIIJ;
    public final int LJIIJJI;
    public final C393850FPo[] LJIIL;
    public final Lazy LJIILJJIL;
    public final boolean LIZIZ = true;
    public final Rect LJIILIIL = new Rect();

    public final CharSequence LJIIIIZZ() {
        return this.LIZLLL.getText();
    }

    public final int LIZ() {
        int height;
        if (this.LIZJ) {
            height = this.LIZLLL.getLineBottom(this.LJ - 1);
        } else {
            height = this.LIZLLL.getHeight();
        }
        return height + this.LJFF + this.LJI + this.LJIIJJI;
    }

    public final int LJ(int i) {
        return this.LIZLLL.getLineForOffset(i);
    }

    public final float LJFF(int i) {
        int i2;
        float lineTop = this.LIZLLL.getLineTop(i);
        if (i == 0) {
            i2 = 0;
        } else {
            i2 = this.LJFF;
        }
        return lineTop + i2;
    }

    public final int LIZLLL(int i) {
        if (this.LIZLLL.getEllipsisStart(i) == 0) {
            return this.LIZLLL.getLineEnd(i);
        }
        return this.LIZLLL.getText().length();
    }

    public final float LIZIZ(int i) {
        float lineBaseline;
        float f = this.LJFF;
        if (i == this.LJ - 1 && this.LJIIJ != null) {
            lineBaseline = LJFF(i) - this.LJIIJ.ascent;
        } else {
            lineBaseline = this.LIZLLL.getLineBaseline(i);
        }
        return f + lineBaseline;
    }

    public final float LIZJ(int i) {
        int i2;
        if (i == this.LJ - 1 && this.LJIIJ != null) {
            return this.LIZLLL.getLineBottom(i - 1) + this.LJIIJ.bottom;
        }
        float lineBottom = this.LJFF + this.LIZLLL.getLineBottom(i);
        if (i == this.LJ - 1) {
            i2 = this.LJI;
        } else {
            i2 = 0;
        }
        return lineBottom + i2;
    }

    public final float LJI(int i, boolean z) {
        float f;
        float fLIZIZ = ((C393930FPw) this.LJIILJJIL.getValue()).LIZIZ(i, true, z);
        if (LJ(i) == this.LJ - 1) {
            f = this.LJII + this.LJIIIIZZ;
        } else {
            f = 0.0f;
        }
        return fLIZIZ + f;
    }

    public final float LJII(int i, boolean z) {
        float f;
        float fLIZIZ = ((C393930FPw) this.LJIILJJIL.getValue()).LIZIZ(i, false, z);
        if (LJ(i) == this.LJ - 1) {
            f = this.LJII + this.LJIIIIZZ;
        } else {
            f = 0.0f;
        }
        return fLIZIZ + f;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x019c A[PHI: r8
      0x019c: PHI (r8v6 int) = (r8v5 int), (r8v7 int), (r8v8 int) binds: [B:75:0x0199, B:54:0x012e, B:52:0x0128] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C393840FPn(java.lang.CharSequence r42, float r43, X.C0FEE r44, int r45, android.text.TextUtils.TruncateAt r46, int r47, boolean r48, int r49, int r50, int r51, int r52, int r53, int r54, X.C0FJL r55) {
        /*
            Method dump skipped, instructions count: 748
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C393840FPn.<init>(java.lang.CharSequence, float, X.0FEE, int, android.text.TextUtils$TruncateAt, int, boolean, int, int, int, int, int, int, X.0FJL):void");
    }
}
