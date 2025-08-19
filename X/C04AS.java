package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.04AS, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04AS extends Drawable {
    public static final /* synthetic */ int LJIILIIL = 0;
    public final int[] LIZIZ;
    public final int[] LIZJ;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final Paint LJII;
    public final Paint LJIIIIZZ;
    public final Paint LJIIIZ;
    public final Paint LJIIJ;
    public RectF LJIIJJI;
    public RectF LJIIL;
    public final int LIZ = 1;
    public final int LIZLLL = 0;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.LJII.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.LJII.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        RectF rectF;
        float f;
        float f2;
        float f3;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int[] iArr = this.LIZIZ;
        if (iArr != null) {
            if (iArr.length == 1) {
                this.LJIIIIZZ.setColor(iArr[0]);
            } else {
                RectF rectF2 = this.LJIIJJI;
                if (rectF2 != null) {
                    Paint paint = this.LJIIIIZZ;
                    float f4 = rectF2.left;
                    RectF rectF3 = this.LJIIL;
                    float f5 = 0.0f;
                    if (rectF3 != null) {
                        f = rectF3.left;
                    } else {
                        f = 0.0f;
                    }
                    float fWidth = f4 + (f * rectF2.width());
                    float f6 = rectF2.top;
                    RectF rectF4 = this.LJIIL;
                    if (rectF4 != null) {
                        f2 = rectF4.top;
                    } else {
                        f2 = 0.0f;
                    }
                    float fHeight = f6 + (f2 * rectF2.height());
                    float f7 = rectF2.left;
                    RectF rectF5 = this.LJIIL;
                    if (rectF5 != null) {
                        f3 = rectF5.right;
                    } else {
                        f3 = 0.0f;
                    }
                    float fWidth2 = f7 + (f3 * rectF2.width());
                    float f8 = rectF2.top;
                    RectF rectF6 = this.LJIIL;
                    if (rectF6 != null) {
                        f5 = rectF6.bottom;
                    }
                    paint.setShader(new LinearGradient(fWidth, fHeight, fWidth2, f8 + (f5 * rectF2.height()), iArr, (float[]) null, Shader.TileMode.CLAMP));
                }
            }
        }
        int[] iArr2 = this.LIZJ;
        if (iArr2 != null && (rectF = this.LJIIJJI) != null) {
            float f9 = 2;
            this.LJIIIZ.setShader(new LinearGradient(rectF.left, rectF.height() / f9, rectF.right, rectF.height() / f9, iArr2, (float[]) null, Shader.TileMode.CLAMP));
        }
        RectF rectF7 = this.LJIIJJI;
        if (rectF7 != null) {
            if (this.LIZ == 1) {
                int i = this.LJ;
                canvas.drawRoundRect(rectF7, i, i, this.LJII);
                int i2 = this.LJ;
                canvas.drawRoundRect(rectF7, i2, i2, this.LJIIIIZZ);
                int i3 = this.LJ;
                canvas.drawRoundRect(rectF7, i3, i3, this.LJIIIIZZ);
                if (this.LIZJ != null) {
                    int i4 = this.LJ;
                    canvas.drawRoundRect(rectF7, i4, i4, this.LJIIIZ);
                }
                if (this.LIZLLL > 0) {
                    int i5 = this.LJ;
                    canvas.drawRoundRect(rectF7, i5, i5, this.LJIIJ);
                    return;
                }
                return;
            }
            float f10 = 2;
            canvas.drawCircle(rectF7.centerX(), rectF7.centerY(), RangesKt___RangesKt.coerceAtMost(rectF7.width(), rectF7.height()) / f10, this.LJII);
            canvas.drawCircle(rectF7.centerX(), rectF7.centerY(), RangesKt___RangesKt.coerceAtMost(rectF7.width(), rectF7.height()) / f10, this.LJIIIIZZ);
            if (this.LIZJ != null) {
                canvas.drawCircle(rectF7.centerX(), rectF7.centerY(), RangesKt___RangesKt.coerceAtMost(rectF7.width(), rectF7.height()) / f10, this.LJIIIZ);
            }
            if (this.LIZLLL <= 0) {
                return;
            }
            canvas.drawCircle(rectF7.centerX(), rectF7.centerY(), RangesKt___RangesKt.coerceAtMost(rectF7.width(), rectF7.height()) / f10, this.LJIIJ);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setBounds(int i, int i2, int i3, int i4) {
        super.setBounds(i, i2, i3, i4);
        int i5 = this.LJFF;
        int i6 = this.LJI;
        this.LJIIJJI = new RectF((i + i5) - i6, (i2 + i5) - i6, (i3 - i5) + i6, (i4 - i5) + i6);
    }

    public C04AS(int[] iArr, int[] iArr2, int i, int i2, int i3, int i4, int i5, int i6) {
        this.LIZIZ = iArr;
        this.LIZJ = iArr2;
        this.LJ = i;
        this.LJFF = i3;
        this.LJI = i6;
        Paint paint = new Paint();
        this.LJII = paint;
        Paint paint2 = new Paint();
        this.LJIIIIZZ = paint2;
        Paint paint3 = new Paint();
        this.LJIIIZ = paint3;
        Paint paint4 = new Paint();
        this.LJIIJ = paint4;
        paint.setColor(0);
        paint.setAntiAlias(true);
        paint.setShadowLayer(i3, i4, i5, i2);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_ATOP));
        paint2.setAntiAlias(true);
        paint3.setAntiAlias(true);
        paint4.setAntiAlias(true);
        paint4.setStyle(Paint.Style.STROKE);
        paint4.setStrokeWidth(0);
        paint4.setColor(0);
    }
}
