package androidx.appcompat.graphics.drawable;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.DrawableCompat;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes14.dex */
public class DrawerArrowDrawable extends Drawable {
    public static final float LJIIJJI = (float) Math.toRadians(45.0d);
    public final Paint LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public float LJ;
    public boolean LJFF;
    public final Path LJI;
    public final int LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public final int LJIIJ;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.LJII;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.LJII;
    }

    public float getProgress() {
        return this.LJIIIIZZ;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.LIZ.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setProgress(float f) {
        if (this.LJIIIIZZ != f) {
            this.LJIIIIZZ = f;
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

    public DrawerArrowDrawable(Context context) {
        Paint paint = new Paint();
        this.LIZ = paint;
        this.LJI = new Path();
        this.LJIIJ = 2;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.__res_0x7f04013f, R.attr.__res_0x7f040140, R.attr.__res_0x7f0401a0, R.attr.__res_0x7f0403c9, R.attr.__res_0x7f040523, R.attr.__res_0x7f040616, R.attr.__res_0x7f040c7d, R.attr.__res_0x7f040db9}, R.attr.__res_0x7f040526, R.style.__res_0x7f120070);
        int color = typedArrayObtainStyledAttributes.getColor(3, 0);
        if (color != paint.getColor()) {
            paint.setColor(color);
            invalidateSelf();
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(7, 0.0f);
        if (paint.getStrokeWidth() != dimension) {
            paint.setStrokeWidth(dimension);
            this.LJIIIZ = (float) ((dimension / 2.0f) * Math.cos(LJIIJJI));
            invalidateSelf();
        }
        boolean z = typedArrayObtainStyledAttributes.getBoolean(6, true);
        if (this.LJFF != z) {
            this.LJFF = z;
            invalidateSelf();
        }
        float fRound = Math.round(typedArrayObtainStyledAttributes.getDimension(5, 0.0f));
        if (fRound != this.LJ) {
            this.LJ = fRound;
            invalidateSelf();
        }
        this.LJII = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.LIZJ = Math.round(typedArrayObtainStyledAttributes.getDimension(2, 0.0f));
        this.LIZIZ = Math.round(typedArrayObtainStyledAttributes.getDimension(0, 0.0f));
        this.LIZLLL = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z;
        float f;
        float f2;
        int i;
        Rect bounds = getBounds();
        int i2 = this.LJIIJ;
        if (i2 != 0 && (i2 == 1 || (i2 == 3 ? DrawableCompat.getLayoutDirection(this) == 0 : DrawableCompat.getLayoutDirection(this) == 1))) {
            z = true;
        } else {
            z = false;
        }
        float f3 = this.LIZIZ;
        float fSqrt = (float) Math.sqrt(f3 * f3 * 2.0f);
        float f4 = this.LIZJ;
        float f5 = this.LJIIIIZZ;
        float f6 = ((fSqrt - f4) * f5) + f4;
        float f7 = f4 + ((this.LIZLLL - f4) * f5);
        float fRound = Math.round(((this.LJIIIZ - 0.0f) * f5) + 0.0f);
        float f8 = LJIIJJI;
        float f9 = this.LJIIIIZZ;
        float f10 = ((f8 - 0.0f) * f9) + 0.0f;
        if (z) {
            f = 0.0f;
            f2 = 180.0f;
        } else {
            f = -180.0f;
            f2 = 0.0f;
        }
        float f11 = f + ((f2 - f) * f9);
        double d = f6;
        double d2 = f10;
        float fRound2 = Math.round(Math.cos(d2) * d);
        float fRound3 = Math.round(d * Math.sin(d2));
        this.LJI.rewind();
        float strokeWidth = this.LJ + this.LIZ.getStrokeWidth();
        float f12 = strokeWidth + (((-this.LJIIIZ) - strokeWidth) * this.LJIIIIZZ);
        float f13 = (-f7) / 2.0f;
        this.LJI.moveTo(f13 + fRound, 0.0f);
        this.LJI.rLineTo(f7 - (fRound * 2.0f), 0.0f);
        this.LJI.moveTo(f13, f12);
        this.LJI.rLineTo(fRound2, fRound3);
        this.LJI.moveTo(f13, -f12);
        this.LJI.rLineTo(fRound2, -fRound3);
        this.LJI.close();
        canvas.save();
        float strokeWidth2 = this.LIZ.getStrokeWidth();
        float fHeight = bounds.height() - (3.0f * strokeWidth2);
        canvas.translate(bounds.centerX(), ((((int) (fHeight - (2.0f * r2))) / 4) * 2) + (strokeWidth2 * 1.5f) + this.LJ);
        if (this.LJFF) {
            if (z) {
                i = -1;
            } else {
                i = 1;
            }
            canvas.rotate(f11 * i);
        } else if (z) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.LJI, this.LIZ);
        canvas.restore();
    }
}
