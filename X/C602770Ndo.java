package X;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ndo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C602770Ndo {
    public final View LIZ;
    public final View LIZIZ;
    public int[] LIZJ;
    public int[] LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public float LJIIL;
    public float LJIILIIL;

    public final void LIZ() {
        this.LIZJ = C0DU9.LIZJ(this.LIZ);
        this.LIZLLL = C0DU9.LIZJ(this.LIZIZ);
        this.LJ = this.LIZ.getWidth();
        this.LJFF = this.LIZ.getHeight();
        this.LJI = this.LIZIZ.getWidth();
        this.LJII = this.LIZIZ.getHeight();
        int[] iArr = this.LIZJ;
        int[] iArr2 = null;
        if (iArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("originLocationInScreen");
            iArr = null;
        }
        this.LJIIIIZZ = iArr[0] + (this.LJ / 2);
        int[] iArr3 = this.LIZJ;
        if (iArr3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("originLocationInScreen");
            iArr3 = null;
        }
        this.LJIIIZ = iArr3[1] - (this.LJFF / 2);
        int[] iArr4 = this.LIZLLL;
        if (iArr4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("targetLocationInScreen");
            iArr4 = null;
        }
        this.LJIIJ = iArr4[0] + (this.LJI / 2);
        int[] iArr5 = this.LIZLLL;
        if (iArr5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("targetLocationInScreen");
        } else {
            iArr2 = iArr5;
        }
        this.LJIIJJI = iArr2[1] - (this.LJII / 2);
        View view = this.LIZ;
        if (view instanceof AppCompatTextView) {
            this.LJIIL = ((TextView) view).getTextSize();
        }
        View view2 = this.LIZIZ;
        if (view2 instanceof AppCompatTextView) {
            this.LJIILIIL = ((TextView) view2).getTextSize();
        }
    }

    public C602770Ndo(View originView, View targetView) {
        Intrinsics.checkNotNullParameter(originView, "originView");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        this.LIZ = originView;
        this.LIZIZ = targetView;
        LIZ();
    }
}
