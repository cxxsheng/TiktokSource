package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04DV, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04DV extends Drawable implements InterfaceC1578010r3c {
    public final Paint a;
    public final RectF b;
    public int c;

    @Override // X.InterfaceC1578010r3c
    public final Drawable getDrawable() {
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // X.InterfaceC1578010r3c
    public final void LIZ() {
        this.c = -1;
        invalidateSelf();
    }

    @Override // X.InterfaceC1578010r3c
    public final void LIZIZ(int i) {
        this.c = i;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, X.InterfaceC1578010r3c
    public final void setAlpha(int i) {
        this.a.setAlpha(i);
        invalidateSelf();
    }

    public C04DV(int i) {
        Paint paint = new Paint(1);
        paint.setColor(i);
        paint.setStyle(Paint.Style.FILL);
        this.a = paint;
        this.b = new RectF();
        this.c = -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.b.set(getBounds());
        int i = this.c;
        if (i >= 0) {
            RectF rectF = this.b;
            rectF.right = rectF.left + i;
        }
        RectF rectF2 = this.b;
        float f = 2;
        canvas.drawRoundRect(rectF2, rectF2.height() / f, this.b.height() / f, this.a);
    }
}
