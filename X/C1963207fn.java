package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.core.view.ViewCompat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07fn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1963207fn extends Drawable {
    public final Paint LIZ;
    public final RectF LIZIZ;
    public int LIZJ;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    public C1963207fn() {
        Paint paint = new Paint(1);
        paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint.setStyle(Paint.Style.FILL);
        this.LIZ = paint;
        this.LIZIZ = new RectF();
        this.LIZJ = -1;
    }

    public final void LIZ(int i) {
        this.LIZJ = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.LIZ.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.LIZIZ.set(getBounds());
        int i = this.LIZJ;
        if (i >= 0) {
            RectF rectF = this.LIZIZ;
            rectF.right = rectF.left + i;
        }
        RectF rectF2 = this.LIZIZ;
        float f = 2;
        canvas.drawRoundRect(rectF2, rectF2.height() / f, this.LIZIZ.height() / f, this.LIZ);
    }
}
