package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;

/* renamed from: X.0WmT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C837460WmT extends GradientDrawable {
    public Rect LIZ;
    public final Paint LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public float LJ;
    public float LJFF;
    public final Path LJI;

    @Override // android.graphics.drawable.GradientDrawable
    public final void setCornerRadius(float f) {
        this.LJFF = f;
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        canvas.drawPath(this.LJI, this.LIZIZ);
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.LIZ;
        if (rect2 != null) {
            rect.set(rect2);
            return true;
        }
        return super.getPadding(rect);
    }

    @Override // android.graphics.drawable.GradientDrawable
    public final void setColor(int i) {
        Paint paint = this.LIZIZ;
        if (paint != null) {
            paint.setColor(i);
        }
        invalidateSelf();
    }

    public C837460WmT(float f) {
        this.LIZLLL = f;
        Paint paint = new Paint();
        this.LIZIZ = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeWidth(1.0f);
        paint.setAntiAlias(true);
        paint.setColor(-65536);
        this.LJI = new Path();
    }

    @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        int iWidth = rect.width();
        int iHeight = rect.height();
        float f = this.LJ;
        if (f <= 0.0f) {
            f = this.LIZLLL * 2.0f;
        }
        float f2 = f / 2.0f;
        float fWidth = (rect.width() - this.LJ) / 2.0f;
        float f3 = rect.top;
        float f4 = this.LIZLLL;
        float f5 = f3 + f4;
        float f6 = f + fWidth;
        float f7 = fWidth + f2;
        float f8 = f5 - f4;
        float f9 = rect.left;
        float f10 = iWidth;
        float f11 = iHeight - f4;
        this.LJI.reset();
        Path path = this.LJI;
        float f12 = this.LIZJ;
        path.moveTo(fWidth, f5);
        path.lineTo(f6, f5);
        double dLIZ = LIZ(f6, f5, f7, f8);
        double d = f12;
        double d2 = f7;
        double d3 = f8;
        float fCos = (float) (d2 - (Math.cos(Math.toRadians(dLIZ)) * d));
        float fSin = (float) (d3 - (Math.sin(Math.toRadians(dLIZ)) * d));
        float[] fArr = {fCos, fSin};
        path.lineTo(fCos, fSin);
        double dLIZ2 = LIZ(f7, f8, fWidth, f5);
        path.cubicTo(fArr[0], fArr[1], f7, f8, (float) (d2 + (Math.cos(Math.toRadians(dLIZ2)) * d)), (float) (d3 + (d * Math.sin(Math.toRadians(dLIZ2)))));
        path.close();
        RectF rectF = new RectF(f9, f5, f9 + f10, f5 + f11);
        Path path2 = this.LJI;
        float f13 = this.LJFF;
        path2.addRoundRect(rectF, f13, f13, Path.Direction.CW);
    }

    @Override // android.graphics.drawable.GradientDrawable
    public final void setPadding(int i, int i2, int i3, int i4) {
        if (this.LIZ == null) {
            this.LIZ = new Rect();
        }
        this.LIZ.set(i, (int) (i2 + this.LIZLLL), i3, i4);
        invalidateSelf();
    }

    public static double LIZ(float f, float f2, float f3, float f4) {
        double dAtan;
        float f5 = f3 - f;
        float f6 = f4 - f2;
        if (Float.compare(f5, 0.0f) != 0) {
            dAtan = Math.atan(Math.abs(f6 / f5));
            if (Float.compare(f5, 0.0f) == 1) {
                if (Float.compare(f6, 0.0f) != 1 && Float.compare(f6, 0.0f) != 0) {
                    dAtan = 6.283185307179586d - dAtan;
                }
            } else {
                dAtan = (Float.compare(f6, 0.0f) == 1 || Float.compare(f6, 0.0f) == 0) ? 3.141592653589793d - dAtan : dAtan + 3.141592653589793d;
            }
        } else {
            dAtan = Float.compare(f6, 0.0f) == 1 ? 1.5707963267948966d : -1.5707963267948966d;
        }
        return Math.toDegrees(dAtan);
    }
}
