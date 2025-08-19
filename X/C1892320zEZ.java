package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.common.internal.Preconditions;
import com.facebook.drawee.drawable.DrawableUtils;
import com.facebook.drawee.drawable.Rounded;
import java.util.Arrays;

/* renamed from: X.0zEZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1892320zEZ extends Drawable implements Rounded {
    public final float[] a;
    public final float[] b;
    public float[] c;
    public final Paint d;
    public boolean e;
    public float f;
    public float g;
    public int h;
    public boolean i;
    public final Path j;
    public final Path k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final RectF f3854m;
    public int n;

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.n;
    }

    @Override // com.facebook.drawee.drawable.Rounded
    public final int getBorderColor() {
        return this.h;
    }

    @Override // com.facebook.drawee.drawable.Rounded
    public final float getBorderWidth() {
        return this.f;
    }

    @Override // com.facebook.drawee.drawable.Rounded
    public final float getPadding() {
        return this.g;
    }

    @Override // com.facebook.drawee.drawable.Rounded
    public final float[] getRadii() {
        return this.a;
    }

    @Override // com.facebook.drawee.drawable.Rounded
    public final boolean getScaleDownInsideBorders() {
        return this.i;
    }

    @Override // com.facebook.drawee.drawable.Rounded
    public final boolean isCircle() {
        return this.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return DrawableUtils.getOpacityFromColor(DrawableUtils.multiplyColorAlpha(this.l, this.n));
    }

    public final void LIZ() {
        float[] fArr;
        float f;
        float[] fArr2;
        this.j.reset();
        this.k.reset();
        this.f3854m.set(getBounds());
        RectF rectF = this.f3854m;
        float f2 = this.f;
        rectF.inset(f2 / 2.0f, f2 / 2.0f);
        int i = 0;
        if (this.e) {
            this.k.addCircle(this.f3854m.centerX(), this.f3854m.centerY(), Math.min(this.f3854m.width(), this.f3854m.height()) / 2.0f, Path.Direction.CW);
        } else {
            int i2 = 0;
            while (true) {
                fArr = this.b;
                if (i2 >= fArr.length) {
                    break;
                }
                fArr[i2] = (this.a[i2] + this.g) - (this.f / 2.0f);
                i2++;
            }
            this.k.addRoundRect(this.f3854m, fArr, Path.Direction.CW);
        }
        RectF rectF2 = this.f3854m;
        float f3 = this.f;
        rectF2.inset((-f3) / 2.0f, (-f3) / 2.0f);
        float f4 = this.g;
        if (this.i) {
            f = this.f;
        } else {
            f = 0.0f;
        }
        float f5 = f4 + f;
        this.f3854m.inset(f5, f5);
        if (this.e) {
            this.j.addCircle(this.f3854m.centerX(), this.f3854m.centerY(), Math.min(this.f3854m.width(), this.f3854m.height()) / 2.0f, Path.Direction.CW);
        } else if (this.i) {
            if (this.c == null) {
                this.c = new float[8];
            }
            while (true) {
                fArr2 = this.c;
                if (i >= fArr2.length) {
                    break;
                }
                fArr2[i] = this.a[i] - this.f;
                i++;
            }
            this.j.addRoundRect(this.f3854m, fArr2, Path.Direction.CW);
        } else {
            this.j.addRoundRect(this.f3854m, this.a, Path.Direction.CW);
        }
        float f6 = -f5;
        this.f3854m.inset(f6, f6);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        LIZ();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (i != this.n) {
            this.n = i;
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.Rounded
    public final void setCircle(boolean z) {
        this.e = z;
        LIZ();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.Rounded
    public final void setPadding(float f) {
        if (this.g != f) {
            this.g = f;
            LIZ();
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.Rounded
    public final void setScaleDownInsideBorders(boolean z) {
        if (this.i != z) {
            this.i = z;
            LIZ();
            invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.drawable.Rounded
    public final void setRadius(float f) {
        boolean z;
        if (f >= 0.0f) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z, "radius should be non negative");
        Arrays.fill(this.a, f);
        LIZ();
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.Rounded
    public final void setRadii(float[] fArr) {
        boolean z;
        if (fArr == null) {
            Arrays.fill(this.a, 0.0f);
        } else {
            if (fArr.length == 8) {
                z = true;
            } else {
                z = false;
            }
            Preconditions.checkArgument(z, "radii should have exactly 8 values");
            System.arraycopy(fArr, 0, this.a, 0, 8);
        }
        LIZ();
        invalidateSelf();
    }

    public C1892320zEZ(int i) {
        this.a = new float[8];
        this.b = new float[8];
        this.d = new Paint(1);
        this.e = false;
        this.f = 0.0f;
        this.g = 0.0f;
        this.h = 0;
        this.i = false;
        this.j = new Path();
        this.k = new Path();
        this.l = 0;
        this.f3854m = new RectF();
        this.n = 255;
        if (this.l != i) {
            this.l = i;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        this.d.setColor(DrawableUtils.multiplyColorAlpha(this.l, this.n));
        this.d.setStyle(Paint.Style.FILL);
        canvas.drawPath(this.j, this.d);
        if (this.f != 0.0f) {
            this.d.setColor(DrawableUtils.multiplyColorAlpha(this.h, this.n));
            this.d.setStyle(Paint.Style.STROKE);
            this.d.setStrokeWidth(this.f);
            canvas.drawPath(this.k, this.d);
        }
    }

    public C1892320zEZ(float f, int i) {
        this(i);
        setRadius(f);
    }

    @Override // com.facebook.drawee.drawable.Rounded
    public final void setBorder(int i, float f) {
        if (this.h != i) {
            this.h = i;
            invalidateSelf();
        }
        if (this.f != f) {
            this.f = f;
            LIZ();
            invalidateSelf();
        }
    }
}
