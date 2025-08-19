package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wh0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C834070Wh0 {
    public final C834080Wh1 LIZ;

    public C834070Wh0(InterfaceC834100Wh3 view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = new C834080Wh1(view);
    }

    public final void LIZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        C834080Wh1 c834080Wh1 = this.LIZ;
        c834080Wh1.getClass();
        if (c834080Wh1.LIZIZ == 0 && c834080Wh1.LIZLLL == 0 && c834080Wh1.LIZJ == 0 && c834080Wh1.LJ == 0) {
            c834080Wh1.LIZ.LIZLLL(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(c834080Wh1.LJFF, c834080Wh1.LJIIIIZZ);
        c834080Wh1.LJII.reset();
        c834080Wh1.LJII.addRoundRect(c834080Wh1.LJFF, c834080Wh1.LJI, Path.Direction.CW);
        canvas.drawPath(c834080Wh1.LJII, c834080Wh1.LJIIIIZZ);
        c834080Wh1.LJIIIIZZ.setXfermode(c834080Wh1.LJIIIZ);
        canvas.saveLayer(c834080Wh1.LJFF, c834080Wh1.LJIIIIZZ);
        c834080Wh1.LIZ.LIZLLL(canvas);
        c834080Wh1.LJIIIIZZ.setXfermode(null);
        c834080Wh1.LJIIIIZZ.setColorFilter(null);
        canvas.restoreToCount(iSaveLayer);
    }

    public final void LIZJ(int i, int i2) {
        C834080Wh1 c834080Wh1 = this.LIZ;
        if ((c834080Wh1.LIZIZ != 0 || c834080Wh1.LIZLLL != 0 || c834080Wh1.LJ != 0 || c834080Wh1.LIZJ != 0) && i != 0 && i2 != 0) {
            c834080Wh1.LJFF.set(0.0f, 0.0f, i, i2);
        }
    }

    public final void LIZIZ(Context context, AttributeSet attributeSet, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        C834080Wh1 c834080Wh1 = this.LIZ;
        c834080Wh1.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0406cc, R.attr.__res_0x7f0406e3, R.attr.__res_0x7f0406e4, R.attr.__res_0x7f0406e9, R.attr.__res_0x7f0406ea}, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        c834080Wh1.LIZ(typedArrayObtainStyledAttributes.getDimensionPixelSize(2, dimensionPixelSize), typedArrayObtainStyledAttributes.getDimensionPixelSize(1, dimensionPixelSize), typedArrayObtainStyledAttributes.getDimensionPixelSize(4, dimensionPixelSize), typedArrayObtainStyledAttributes.getDimensionPixelSize(3, dimensionPixelSize));
        typedArrayObtainStyledAttributes.recycle();
    }
}
