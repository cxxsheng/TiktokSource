package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07HR, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07HR extends Drawable {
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

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.LIZ.setAlpha(i);
        invalidateSelf();
    }

    public C07HR(int i) {
        Paint paint = new Paint(1);
        paint.setColor(i);
        paint.setStyle(Paint.Style.FILL);
        this.LIZ = paint;
        this.LIZIZ = new RectF();
        this.LIZJ = -1;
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
