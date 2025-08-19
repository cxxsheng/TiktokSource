package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wkj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C836380Wkj extends Drawable {
    public final int[] LIZ;
    public final float[] LIZIZ;
    public final Paint LIZJ;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.LIZJ.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.LIZJ.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.drawRect(getBounds(), this.LIZJ);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        this.LIZJ.setShader(new LinearGradient(bounds.centerX(), 0.0f, bounds.centerX(), bounds.bottom, this.LIZ, this.LIZIZ, Shader.TileMode.CLAMP));
    }

    public C836380Wkj(int[] colors, float[] offsets) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(offsets, "offsets");
        this.LIZ = colors;
        this.LIZIZ = offsets;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        this.LIZJ = paint;
    }
}
