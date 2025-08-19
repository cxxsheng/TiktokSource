package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Au, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1097304Au extends Drawable {
    public final int[] LIZ;
    public final float[] LIZIZ;
    public final Paint LIZJ;
    public Rect LIZLLL;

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
        Rect bounds = getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        if (!Intrinsics.areEqual(bounds, this.LIZLLL)) {
            Paint paint = this.LIZJ;
            float f = bounds.left;
            paint.setShader(new LinearGradient(f, bounds.top, f, bounds.bottom, this.LIZ, this.LIZIZ, Shader.TileMode.CLAMP));
            this.LIZLLL = bounds;
        }
        canvas.drawRect(getBounds(), this.LIZJ);
    }

    public C1097304Au(int[] colors, float[] fArr) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.LIZ = colors;
        this.LIZIZ = fArr;
        this.LIZJ = new Paint(1);
    }
}
