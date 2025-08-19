package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C887390Yko extends Drawable {
    public final Paint LIZ;
    public final Path LIZIZ;
    public boolean LIZJ;
    public float LIZLLL;
    public float LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public final Path LJIIJ;
    public final Paint LJIIJJI;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.LIZ.getAlpha();
    }

    public C887390Yko() {
        Paint paint = new Paint();
        this.LIZ = paint;
        this.LIZIZ = new Path();
        this.LJFF = true;
        this.LJI = true;
        this.LJII = true;
        this.LJIIIIZZ = true;
        this.LJIIJ = new Path();
        this.LJIIJJI = new Paint();
        paint.setAntiAlias(true);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect r) {
        Intrinsics.checkNotNullParameter(r, "r");
        super.onBoundsChange(r);
        this.LIZJ = true;
    }

    public final void LIZ(int i) {
        if (i != this.LIZ.getColor()) {
            this.LIZ.setColor(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (i != this.LIZ.getAlpha()) {
            this.LIZ.setAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter != this.LIZ.getColorFilter()) {
            this.LIZ.setColorFilter(colorFilter);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.LIZJ) {
            Rect bounds = getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
            this.LIZIZ.reset();
            Path path = this.LIZIZ;
            float f = bounds.left;
            float f2 = bounds.top;
            float f3 = bounds.right;
            float f4 = bounds.bottom;
            float f5 = this.LIZLLL;
            float f6 = this.LJ;
            float f7 = 2;
            float f8 = f7 * f5;
            float f9 = f7 * f6;
            if (this.LJII) {
                path.moveTo(f3, f4);
                path.lineTo(f3, f4 - f6);
                path.arcTo(f3 - f8, f4 - f9, f3, f4, 0.0f, 90.0f, false);
                path.lineTo(f3, f4);
            }
            if (this.LJIIIIZZ) {
                path.moveTo(f, f4);
                path.lineTo(f + f5, f4);
                path.arcTo(f, f4 - f9, f + f8, f4, 90.0f, 90.0f, false);
                path.lineTo(f, f4);
            }
            if (this.LJFF) {
                path.moveTo(f, f2);
                path.lineTo(f, f6 + f2);
                path.arcTo(f, f2, f + f8, f2 + f9, 180.0f, 90.0f, false);
                path.lineTo(f, f2);
            }
            if (this.LJI) {
                path.moveTo(f3, f2);
                path.lineTo(f3 - f5, f2);
                path.arcTo(f3 - f8, f2, f3, f2 + f9, 270.0f, 90.0f, false);
                path.lineTo(f3, f2);
            }
            this.LJIIJ.reset();
            Path path2 = this.LJIIJ;
            float f10 = bounds.left;
            float f11 = bounds.top;
            float f12 = bounds.right;
            float f13 = bounds.bottom;
            float f14 = this.LIZLLL;
            float f15 = this.LJ;
            if (this.LJIIIZ && this.LJII && this.LJIIIIZZ && this.LJFF && this.LJI) {
                float f16 = f7 * f14;
                float f17 = f7 * f15;
                float f18 = f13 - f15;
                path2.moveTo(f12, f18);
                float f19 = f12 - f16;
                float f20 = f13 - f17;
                path2.arcTo(f19, f20, f12, f13, 0.0f, 90.0f, false);
                path2.lineTo(f10 + f14, f13);
                float f21 = f16 + f10;
                path2.arcTo(f10, f20, f21, f13, 90.0f, 90.0f, false);
                path2.lineTo(f10, f15 + f11);
                float f22 = f11 + f17;
                path2.arcTo(f10, f11, f21, f22, 180.0f, 90.0f, false);
                path2.lineTo(f12 - f14, f11);
                path2.arcTo(f19, f11, f12, f22, 270.0f, 90.0f, false);
                path2.lineTo(f12, f18);
            }
            this.LIZJ = false;
        }
        canvas.drawPath(this.LIZIZ, this.LIZ);
        if (this.LJIIIZ) {
            canvas.drawPath(this.LJIIJ, this.LJIIJJI);
        }
    }

    public final void LIZIZ(float f, float f2) {
        if (Math.abs(f - this.LIZLLL) > 9.999999974752427E-7d || Math.abs(f2 - this.LJ) > 9.999999974752427E-7d) {
            this.LIZLLL = f;
            this.LJ = f2;
            this.LIZJ = true;
            invalidateSelf();
        }
    }
}
