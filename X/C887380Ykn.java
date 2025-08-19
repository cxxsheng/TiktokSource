package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ykn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C887380Ykn extends Drawable {
    public final Paint LIZ;
    public final C1803850wvs LIZIZ;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.LIZ.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.LIZ.getColorFilter();
    }

    public C887380Ykn(int i) {
        Paint paint = new Paint();
        this.LIZ = paint;
        float f = i;
        this.LIZIZ = new C1803850wvs(f, f, i, i, true);
        paint.setAntiAlias(true);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.drawPath(this.LIZIZ.LIZ(), this.LIZ);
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
}
