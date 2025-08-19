package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Fg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1108904Fg extends Drawable {
    public int LIZJ;
    public final Paint LJ;
    public final RectF LIZ = new RectF();
    public final RectF LIZIZ = new RectF();
    public final float LIZLLL = UnitUtils.dp2px(32.0d);

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public C1108904Fg() {
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        this.LJ = paint;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.LJ.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.LJ.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        RectF rectF = this.LIZ;
        float f = this.LIZLLL;
        canvas.drawRoundRect(rectF, f, f, this.LJ);
    }

    public final void LIZ(int i) {
        this.LIZJ = i;
        float f = i;
        if (this.LIZIZ.width() > f && i != 0) {
            float fWidth = (this.LIZIZ.width() - f) / 2.0f;
            RectF rectF = this.LIZ;
            RectF rectF2 = this.LIZIZ;
            rectF.set(rectF2.left + fWidth, rectF2.top, rectF2.right - fWidth, rectF2.bottom);
        } else if (this.LIZIZ.width() < f && i != 0) {
            float fWidth2 = (f - this.LIZIZ.width()) / 2.0f;
            RectF rectF3 = this.LIZ;
            RectF rectF4 = this.LIZIZ;
            rectF3.set(rectF4.left - fWidth2, rectF4.top, rectF4.right + fWidth2, rectF4.bottom);
        } else if (this.LIZIZ.width() == f && i != 0) {
            this.LIZ.set(this.LIZIZ);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        this.LIZIZ.set(bounds);
        int iWidth = bounds.width();
        int i = this.LIZJ;
        if (iWidth > i && i != 0) {
            float fWidth = (bounds.width() - this.LIZJ) / 2.0f;
            this.LIZ.set(bounds.left + fWidth, bounds.top, bounds.right - fWidth, bounds.bottom);
            return;
        }
        int iWidth2 = bounds.width();
        int i2 = this.LIZJ;
        if (iWidth2 < i2 && i2 != 0) {
            float fWidth2 = (i2 - bounds.width()) / 2.0f;
            this.LIZ.set(bounds.left - fWidth2, bounds.top, bounds.right + fWidth2, bounds.bottom);
        } else {
            this.LIZ.set(bounds);
        }
    }
}
