package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wgz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C834060Wgz {
    public final InterfaceC834090Wh2 LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public final RectF LJFF;
    public final float[] LJI;
    public final Path LJII;
    public final Paint LJIIIIZZ;
    public final PorterDuffXfermode LJIIIZ;

    public C834060Wgz(InterfaceC834090Wh2 view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LJFF = new RectF();
        this.LJI = new float[8];
        this.LJII = new Path();
        this.LJIIIIZZ = new Paint(1);
        this.LJIIIZ = new PorterDuffXfermode(PorterDuff.Mode.SRC_IN);
    }

    public final void LIZ(Canvas canvas) {
        if (canvas == null) {
            return;
        }
        if (this.LIZIZ == 0 && this.LIZLLL == 0 && this.LIZJ == 0 && this.LJ == 0) {
            this.LIZ.LIZLLL(canvas);
            return;
        }
        int iSaveLayer = canvas.saveLayer(this.LJFF, this.LJIIIIZZ);
        this.LJII.reset();
        this.LJII.addRoundRect(this.LJFF, this.LJI, Path.Direction.CW);
        canvas.drawPath(this.LJII, this.LJIIIIZZ);
        this.LJIIIIZZ.setXfermode(this.LJIIIZ);
        canvas.saveLayer(this.LJFF, this.LJIIIIZZ);
        this.LIZ.LIZLLL(canvas);
        this.LJIIIIZZ.setXfermode(null);
        this.LJIIIIZZ.setColorFilter(null);
        canvas.restoreToCount(iSaveLayer);
    }

    public final void LIZJ(int i, int i2) {
        if ((this.LIZIZ != 0 || this.LIZLLL != 0 || this.LJ != 0 || this.LIZJ != 0) && i != 0 && i2 != 0) {
            this.LJFF.set(0.0f, 0.0f, i, i2);
        }
    }

    public final void LIZIZ(Context context, AttributeSet attributeSet, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0406d9, R.attr.__res_0x7f040832, R.attr.__res_0x7f04093b, R.attr.__res_0x7f040978, R.attr.__res_0x7f040b13}, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
        LIZLLL(typedArrayObtainStyledAttributes.getDimensionPixelSize(0, dimensionPixelSize), typedArrayObtainStyledAttributes.getDimensionPixelSize(1, dimensionPixelSize), typedArrayObtainStyledAttributes.getDimensionPixelSize(3, dimensionPixelSize), typedArrayObtainStyledAttributes.getDimensionPixelSize(4, dimensionPixelSize));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void LIZLLL(int i, int i2, int i3, int i4) {
        View view;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        float[] fArr = this.LJI;
        float f = i;
        fArr[0] = f;
        fArr[1] = f;
        float f2 = i3;
        fArr[2] = f2;
        fArr[3] = f2;
        float f3 = i4;
        fArr[4] = f3;
        fArr[5] = f3;
        float f4 = i2;
        fArr[6] = f4;
        fArr[7] = f4;
        if (i2 > 0 || i > 0 || i3 > 0 || i4 > 0) {
            Object obj = this.LIZ;
            if ((obj instanceof ViewGroup) && (view = (View) obj) != null) {
                view.setWillNotDraw(false);
            }
        }
        this.LIZ.LJFF();
    }
}
