package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wkg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C836350Wkg extends Drawable {
    public int LIZ;
    public final GradientDrawable LIZIZ = new GradientDrawable();
    public final Paint LIZJ;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    public C836350Wkg() {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.LIZJ = paint;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Rect bounds = getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        int iMax = Math.max(0, bounds.height() - this.LIZ);
        canvas.drawRect(0.0f, 0.0f, bounds.width(), iMax, this.LIZJ);
        this.LIZIZ.setBounds(0, iMax, bounds.width(), bounds.height());
        this.LIZIZ.draw(canvas);
    }
}
