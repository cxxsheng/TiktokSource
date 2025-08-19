package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.ColorUtils;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;

/* renamed from: X.0Wkm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C836410Wkm extends Drawable {
    public static final float LJIIIZ = PandaViewUtils.LJIIL(200.0f);
    public static final float LJIIJ;
    public static final float LJIIJJI;
    public static final RectF LJIIL;
    public final Paint LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public final Path LJI;
    public float[] LJII;
    public final PorterDuffXfermode LJIIIIZZ = new PorterDuffXfermode(PorterDuff.Mode.DST_IN);

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    static {
        float fLJIIL = PandaViewUtils.LJIIL(200.0f);
        LJIIJ = fLJIIL;
        float fLJIIL2 = PandaViewUtils.LJIIL(16.0f);
        LJIIJJI = fLJIIL2;
        LJIIL = new RectF((-fLJIIL) + fLJIIL2, -fLJIIL, fLJIIL2 + fLJIIL, fLJIIL);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.LIZ.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.LJ != i) {
            this.LJ = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int iCompositeColors;
        int iCompositeColors2;
        Rect bounds = getBounds();
        RectF rectF = new RectF(bounds);
        this.LJI.reset();
        float[] fArr = this.LJII;
        if (fArr != null) {
            this.LJI.addRoundRect(rectF, fArr, Path.Direction.CW);
        } else {
            this.LJI.addRect(rectF, Path.Direction.CW);
        }
        canvas.clipPath(this.LJI);
        canvas.save();
        this.LIZ.setColor(this.LJFF);
        int i = this.LIZIZ;
        if (i != 0) {
            iCompositeColors = ColorUtils.compositeColors(ColorUtils.setAlphaComponent(i, this.LJ), this.LJFF);
        } else {
            iCompositeColors = this.LJFF;
        }
        int i2 = this.LIZJ;
        if (i2 != 0) {
            iCompositeColors2 = ColorUtils.compositeColors(ColorUtils.setAlphaComponent(i2, this.LJ), this.LJFF);
        } else {
            iCompositeColors2 = this.LJFF;
        }
        if (iCompositeColors == iCompositeColors2) {
            this.LIZ.setColor(iCompositeColors);
        } else {
            this.LIZ.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, LJIIIZ, iCompositeColors, iCompositeColors2, Shader.TileMode.CLAMP));
        }
        canvas.drawRect(bounds, this.LIZ);
        this.LIZ.setShader(null);
        int i3 = this.LIZLLL;
        if (i3 != 0) {
            this.LIZ.setShader(new RadialGradient(LJIIJJI, 0.0f, LJIIJ, ColorUtils.setAlphaComponent(i3, this.LJ), ColorUtils.setAlphaComponent(this.LIZLLL, 0), Shader.TileMode.CLAMP));
            canvas.drawArc(LJIIL, 0.0f, 180.0f, true, this.LIZ);
            this.LIZ.setShader(null);
        }
        this.LIZ.setXfermode(this.LJIIIIZZ);
        this.LIZ.setColor(this.LJFF);
        canvas.drawPath(this.LJI, this.LIZ);
        this.LIZ.setXfermode(null);
        canvas.restore();
    }

    public C836410Wkm(int i, int i2, int i3) {
        Paint paint = new Paint();
        this.LIZ = paint;
        paint.setStyle(Paint.Style.FILL);
        this.LJI = new Path();
        paint.setAntiAlias(true);
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = 0;
        this.LJFF = i3;
    }
}
