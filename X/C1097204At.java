package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04At, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1097204At extends Drawable {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZLLL;
    public final int LIZJ = 0;
    public final Paint LJ = new Paint();

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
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
        Rect bounds = getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        int i = this.LIZLLL;
        int i2 = bounds.top;
        float f = (i - i2) / (r1 - i2);
        if (bounds.bottom == i2) {
            return;
        }
        if (f < 0.0f || f > 1.0f) {
            f = 0.01f;
        }
        int i3 = bounds.left;
        this.LJ.setShader(new LinearGradient(i3, bounds.top, i3, bounds.bottom, new int[]{this.LIZ, this.LIZIZ, this.LIZJ}, new float[]{0.0f, f, 1.0f}, Shader.TileMode.MIRROR));
        canvas.drawRect(bounds, this.LJ);
    }

    public C1097204At(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZLLL = i3;
    }
}
