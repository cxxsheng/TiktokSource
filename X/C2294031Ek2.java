package X;

import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* renamed from: X.1Ek2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2294031Ek2 {
    public final CharSequence LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final TextPaint LIZLLL;
    public final int LJ;
    public final TextDirectionHeuristic LJFF;
    public final Layout.Alignment LJI;
    public final int LJII;
    public final TextUtils.TruncateAt LJIIIIZZ;
    public final int LJIIIZ;
    public final float LJIIJ;
    public final float LJIIJJI;
    public final int LJIIL;
    public final boolean LJIILIIL;
    public final boolean LJIILJJIL;
    public final int LJIILL;
    public final int LJIILLIIL;
    public final int LJIIZILJ;
    public final int LJIJ;
    public final int[] LJIJI;
    public final int[] LJIJJ;

    public C2294031Ek2(float f, float f2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, Layout.Alignment alignment, TextDirectionHeuristic textDirectionHeuristic, C0FEE c0fee, TextUtils.TruncateAt truncateAt, CharSequence charSequence, boolean z, boolean z2, int[] iArr, int[] iArr2) {
        this.LIZ = charSequence;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = c0fee;
        this.LJ = i3;
        this.LJFF = textDirectionHeuristic;
        this.LJI = alignment;
        this.LJII = i4;
        this.LJIIIIZZ = truncateAt;
        this.LJIIIZ = i5;
        this.LJIIJ = f;
        this.LJIIJJI = f2;
        this.LJIIL = i6;
        this.LJIILIIL = z;
        this.LJIILJJIL = z2;
        this.LJIILL = i7;
        this.LJIILLIIL = i8;
        this.LJIIZILJ = i9;
        this.LJIJ = i10;
        this.LJIJI = iArr;
        this.LJIJJ = iArr2;
        if (i >= 0 && i <= i2) {
            int length = charSequence.length();
            if (i2 >= 0 && i2 <= length) {
                if (i4 >= 0) {
                    if (i3 >= 0) {
                        if (i5 >= 0) {
                            if (f >= 0.0f) {
                                return;
                            }
                            "invalid lineSpacingMultiplier value".toString();
                            throw new IllegalArgumentException("invalid lineSpacingMultiplier value");
                        }
                        "invalid ellipsizedWidth value".toString();
                        throw new IllegalArgumentException("invalid ellipsizedWidth value");
                    }
                    "invalid width value".toString();
                    throw new IllegalArgumentException("invalid width value");
                }
                "invalid maxLines value".toString();
                throw new IllegalArgumentException("invalid maxLines value");
            }
            "invalid end value".toString();
            throw new IllegalArgumentException("invalid end value");
        }
        "invalid start value".toString();
        throw new IllegalArgumentException("invalid start value");
    }
}
