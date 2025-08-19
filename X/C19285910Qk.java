package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.ColorUtils;

/* renamed from: X.10Qk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19285910Qk extends Drawable {
    public int LIZIZ;
    public int LIZJ;
    public float LJ;
    public final Paint LIZ = new Paint();
    public boolean LIZLLL = true;
    public float LJFF = 1.0f;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.LIZ.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.LIZ.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        float f;
        int alphaComponent;
        int alphaComponent2;
        float f2;
        float f3;
        Rect bounds = getBounds();
        float f4 = this.LJ;
        float f5 = this.LJFF;
        int i2 = 0;
        if (f4 > f5) {
            i = 255;
            f = f5;
        } else {
            i = 0;
            i2 = 255;
            f = f4;
            f4 = f5;
        }
        if (this.LIZLLL) {
            alphaComponent = ColorUtils.setAlphaComponent(this.LIZIZ, i);
        } else {
            alphaComponent = this.LIZIZ;
        }
        if (this.LIZLLL) {
            alphaComponent2 = ColorUtils.setAlphaComponent(this.LIZJ, i2);
        } else {
            alphaComponent2 = this.LIZJ;
        }
        if (this.LIZLLL) {
            f2 = bounds.bottom - ((r2 - bounds.top) * (1.0f - f));
            f3 = bounds.top + ((bounds.bottom - r2) * f4);
        } else {
            f2 = bounds.top;
            f3 = bounds.bottom;
        }
        int i3 = bounds.left;
        this.LIZ.setShader(new LinearGradient(i3, f2, i3, f3, alphaComponent, alphaComponent2, Shader.TileMode.CLAMP));
        canvas.drawRect(bounds, this.LIZ);
    }

    public C19285910Qk(int i, float f) {
        this.LIZIZ = i;
        this.LIZJ = i;
        this.LJ = f;
    }
}
