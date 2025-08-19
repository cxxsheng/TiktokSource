package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HhA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2368691HhA {
    public final C2368701HhB LIZ;

    public C2368691HhA(InterfaceC2368711HhC view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = new C2368701HhB(view);
    }

    public final void LIZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        C2368701HhB c2368701HhB = this.LIZ;
        c2368701HhB.getClass();
        if (c2368701HhB.LIZIZ == 0 && c2368701HhB.LIZLLL == 0 && c2368701HhB.LIZJ == 0 && c2368701HhB.LJ == 0) {
            c2368701HhB.LIZ.LIZLLL(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(c2368701HhB.LJFF, c2368701HhB.LJIIIIZZ);
        c2368701HhB.LJII.reset();
        c2368701HhB.LJII.addRoundRect(c2368701HhB.LJFF, c2368701HhB.LJI, Path.Direction.CW);
        canvas.drawPath(c2368701HhB.LJII, c2368701HhB.LJIIIIZZ);
        c2368701HhB.LJIIIIZZ.setXfermode(c2368701HhB.LJIIIZ);
        canvas.saveLayer(c2368701HhB.LJFF, c2368701HhB.LJIIIIZZ);
        c2368701HhB.LIZ.LIZLLL(canvas);
        c2368701HhB.LJIIIIZZ.setXfermode(null);
        c2368701HhB.LJIIIIZZ.setColorFilter(null);
        canvas.restoreToCount(iSaveLayer);
    }

    public final void LIZJ(int i, int i2) {
        C2368701HhB c2368701HhB = this.LIZ;
        if ((c2368701HhB.LIZIZ != 0 || c2368701HhB.LIZLLL != 0 || c2368701HhB.LJ != 0 || c2368701HhB.LIZJ != 0) && i != 0 && i2 != 0) {
            c2368701HhB.LJFF.set(0.0f, 0.0f, i, i2);
        }
    }

    public final void LIZIZ(Context context, AttributeSet attributeSet, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        C2368701HhB c2368701HhB = this.LIZ;
        c2368701HhB.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0400bc, R.attr.__res_0x7f0400bd, R.attr.__res_0x7f0400c3, R.attr.__res_0x7f0400c4, R.attr.__res_0x7f0400c5}, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        c2368701HhB.LIZ(typedArrayObtainStyledAttributes.getDimensionPixelSize(2, dimensionPixelSize), typedArrayObtainStyledAttributes.getDimensionPixelSize(1, dimensionPixelSize), typedArrayObtainStyledAttributes.getDimensionPixelSize(4, dimensionPixelSize), typedArrayObtainStyledAttributes.getDimensionPixelSize(3, dimensionPixelSize));
        typedArrayObtainStyledAttributes.recycle();
    }
}
