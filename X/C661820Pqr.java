package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pqr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C661820Pqr extends AbstractC661840Pqt {
    public boolean LJIIJJI;
    public Bitmap LJIILIIL;
    public String LJIILJJIL;
    public final Paint LJIILL;
    public final Rect LJIIJ = new Rect();
    public final RectF LJIIL = new RectF();

    public final void LIZJ() {
        Bitmap bitmap = this.LJIILIIL;
        if (bitmap != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
    }

    public C661820Pqr() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.LJIILL = paint;
    }

    public final void LIZLLL(Bitmap bitmap) {
        this.LJIILIIL = bitmap;
        if (bitmap != null) {
            this.LJIIJ.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
        }
    }

    public final void LIZIZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Bitmap bitmap = this.LJIILIIL;
        if (this.LJI && this.LIZ > 0.0f && bitmap != null && !bitmap.isRecycled()) {
            this.LJIILL.setAlpha((int) (this.LIZ * 255));
            this.LJIIL.set(this.LJII);
            int iSave = 0;
            if (this.LJIIJJI) {
                float fWidth = this.LJII.width();
                float fHeight = this.LJII.height();
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                if (fWidth != 0.0f && width != 0) {
                    float f = fHeight / fWidth;
                    float f2 = height / width;
                    if (f != f2) {
                        if (f > f2) {
                            float f3 = fWidth * f2;
                            RectF rectF = this.LJII;
                            float fHeight2 = rectF.top + ((rectF.height() - f3) / 2.0f);
                            RectF rectF2 = this.LJII;
                            float fHeight3 = rectF2.bottom - ((rectF2.height() - f3) / 2.0f);
                            RectF rectF3 = this.LJIIL;
                            rectF3.top = fHeight2;
                            rectF3.bottom = fHeight3;
                        } else {
                            float f4 = fHeight / f2;
                            RectF rectF4 = this.LJII;
                            float fWidth2 = rectF4.left + ((rectF4.width() - f4) / 2.0f);
                            RectF rectF5 = this.LJII;
                            float fWidth3 = rectF5.right - ((rectF5.width() - f4) / 2.0f);
                            RectF rectF6 = this.LJIIL;
                            rectF6.left = fWidth2;
                            rectF6.right = fWidth3;
                        }
                    }
                }
            }
            this.LJIIIZ.reset();
            if (this.LIZLLL != 0.0f || this.LJ != 0.0f) {
                this.LJIIIZ.setTranslate(this.LIZLLL, this.LJ);
            }
            this.LJIIIZ.mapRect(this.LJIIIIZZ, this.LJIIL);
            if (this.LIZIZ != 1.0f || this.LIZJ != 1.0f) {
                this.LJIIIZ.reset();
                this.LJIIIZ.setScale(this.LIZIZ, this.LIZJ, this.LJIIIIZZ.centerX(), this.LJIIIIZZ.centerY());
                Matrix matrix = this.LJIIIZ;
                RectF rectF7 = this.LJIIIIZZ;
                matrix.mapRect(rectF7, rectF7);
            }
            if (this.LJFF != 0.0f) {
                iSave = canvas.save();
                canvas.rotate(this.LJFF, this.LJIIIIZZ.centerX(), this.LJIIIIZZ.centerY());
            }
            canvas.drawBitmap(bitmap, this.LJIIJ, this.LJIIIIZZ, this.LJIILL);
            if (iSave > 0) {
                canvas.restoreToCount(iSave);
            }
        }
    }
}
