package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* renamed from: X.0FOf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C393500FOf extends Drawable {
    public final RectF LIZ = new RectF();
    public final RectF LIZIZ = new RectF();
    public final Paint LIZJ = new Paint();
    public final Paint LIZLLL = new Paint();
    public final int[] LJ = {-1, -1};
    public final float LJFF;
    public final float LJI;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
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
        this.LIZ.set(getBounds().left, getBounds().top, getBounds().right, getBounds().bottom);
        RectF rectF = this.LIZ;
        float f = this.LJFF + this.LJI;
        Paint paint = this.LIZLLL;
        float f2 = rectF.left;
        float f3 = this.LJFF;
        float f4 = f2 + f3;
        float f5 = rectF.top;
        paint.setShader(new LinearGradient(f4, f5 + f3, f4, f5 - this.LJI, this.LJ, (float[]) null, Shader.TileMode.CLAMP));
        float f6 = rectF.left;
        float f7 = this.LJFF;
        float f8 = 1;
        float f9 = rectF.top;
        canvas.drawRect((f6 + f7) - f8, f9 - this.LJI, (rectF.right - f7) + f8, f9 + f7, this.LIZLLL);
        Paint paint2 = this.LIZLLL;
        float f10 = rectF.right;
        float f11 = this.LJFF;
        paint2.setShader(new RadialGradient(f10 - f11, rectF.top + f11, f, this.LJ, (float[]) null, Shader.TileMode.CLAMP));
        RectF rectF2 = this.LIZIZ;
        float f12 = rectF.right;
        float f13 = this.LJFF;
        float f14 = f12 - f13;
        float f15 = rectF.top + f13;
        rectF2.set(f14 - f, f15 - f, f14 + f, f15 + f);
        canvas.drawArc(this.LIZIZ, -90.0f, 90.0f, true, this.LIZLLL);
        Paint paint3 = this.LIZLLL;
        float f16 = rectF.right;
        float f17 = this.LJFF;
        float f18 = f16 - f17;
        float f19 = rectF.top + f17;
        paint3.setShader(new LinearGradient(f18, f19, f18 + f, f19, this.LJ, (float[]) null, Shader.TileMode.CLAMP));
        float f20 = rectF.right;
        float f21 = this.LJFF;
        float f22 = f20 - f21;
        canvas.drawRect(f22, (rectF.top + f21) - f8, f22 + f, (rectF.bottom - f21) + f8, this.LIZLLL);
        Paint paint4 = this.LIZLLL;
        float f23 = rectF.right;
        float f24 = this.LJFF;
        paint4.setShader(new RadialGradient(f23 - f24, rectF.bottom - f24, f, this.LJ, (float[]) null, Shader.TileMode.CLAMP));
        RectF rectF3 = this.LIZIZ;
        float f25 = rectF.right;
        float f26 = this.LJFF;
        float f27 = f25 - f26;
        float f28 = rectF.bottom - f26;
        rectF3.set(f27 - f, f28 - f, f27 + f, f28 + f);
        canvas.drawArc(this.LIZIZ, 0.0f, 90.0f, true, this.LIZLLL);
        Paint paint5 = this.LIZLLL;
        float f29 = rectF.left;
        float f30 = this.LJFF;
        float f31 = f29 + f30;
        float f32 = rectF.bottom;
        paint5.setShader(new LinearGradient(f31, f32 - f30, f31, f32 + this.LJI, this.LJ, (float[]) null, Shader.TileMode.CLAMP));
        float f33 = rectF.left;
        float f34 = this.LJFF;
        float f35 = rectF.bottom;
        canvas.drawRect((f33 + f34) - f8, f35 - f34, (rectF.right - f34) + f8, f35 + this.LJI, this.LIZLLL);
        Paint paint6 = this.LIZLLL;
        float f36 = rectF.left;
        float f37 = this.LJFF;
        paint6.setShader(new RadialGradient(f36 + f37, rectF.bottom - f37, f, this.LJ, (float[]) null, Shader.TileMode.CLAMP));
        RectF rectF4 = this.LIZIZ;
        float f38 = rectF.left;
        float f39 = this.LJFF;
        float f40 = f38 + f39;
        float f41 = rectF.bottom - f39;
        rectF4.set(f40 - f, f41 - f, f40 + f, f41 + f);
        canvas.drawArc(this.LIZIZ, 90.0f, 90.0f, true, this.LIZLLL);
        Paint paint7 = this.LIZLLL;
        float f42 = rectF.left;
        float f43 = this.LJFF;
        float f44 = f42 + f43;
        float f45 = rectF.top + f43;
        paint7.setShader(new LinearGradient(f44, f45, f44 - f, f45, this.LJ, (float[]) null, Shader.TileMode.CLAMP));
        float f46 = rectF.left;
        float f47 = this.LJFF;
        float f48 = f46 + f47;
        canvas.drawRect(f48, (rectF.top + f47) - f8, f48 - f, (rectF.bottom - f47) + f8, this.LIZLLL);
        Paint paint8 = this.LIZLLL;
        float f49 = rectF.left;
        float f50 = this.LJFF;
        paint8.setShader(new RadialGradient(f49 + f50, rectF.top + f50, f, this.LJ, (float[]) null, Shader.TileMode.CLAMP));
        RectF rectF5 = this.LIZIZ;
        float f51 = rectF.left;
        float f52 = this.LJFF;
        float f53 = f51 + f52;
        float f54 = rectF.top + f52;
        rectF5.set(f53 - f, f54 - f, f53 + f, f54 + f);
        canvas.drawArc(this.LIZIZ, 180.0f, 90.0f, true, this.LIZLLL);
        RectF rectF6 = this.LIZ;
        float f55 = this.LJFF;
        canvas.drawRoundRect(rectF6, f55, f55, this.LIZJ);
    }

    public C393500FOf(float f, float f2) {
        this.LJFF = f;
        this.LJI = f2;
    }
}
