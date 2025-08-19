package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04B3, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04B3 extends Drawable {
    public final int[] LIZ;
    public final Paint LIZIZ;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.LIZIZ.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.LIZIZ.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.drawRect(getBounds(), this.LIZIZ);
    }

    public C04B3(int[] colorArray) {
        Intrinsics.checkNotNullParameter(colorArray, "colorArray");
        this.LIZ = colorArray;
        this.LIZIZ = new Paint();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        this.LIZIZ.setShader(new LinearGradient(0.0f, 0.0f, bounds.right - bounds.left, 0.0f, this.LIZ, (float[]) null, Shader.TileMode.CLAMP));
    }
}
