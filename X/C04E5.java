package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.04E5, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04E5 extends Drawable {
    public final Paint LIZ;
    public final Paint LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public int LJ;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public C04E5() {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-1);
        paint.setAntiAlias(true);
        this.LIZ = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(-1);
        paint2.setStrokeWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        paint2.setAntiAlias(true);
        paint2.setFlags(1);
        this.LIZIZ = paint2;
        this.LJ = -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.LIZ.setAlpha(i);
        this.LIZIZ.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.LIZ.setColorFilter(colorFilter);
        this.LIZIZ.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        int i = this.LJ;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    Intrinsics.checkNotNullExpressionValue(getBounds(), "getBounds(...)");
                    RectF rectF = new RectF(r5.left, r5.top, r5.right, r5.bottom);
                    canvas.drawRect(rectF, this.LIZ);
                    float f = rectF.left;
                    canvas.drawLine(f, rectF.top, f, rectF.bottom, this.LIZIZ);
                    float f2 = rectF.right;
                    canvas.drawLine(f2, rectF.top, f2, rectF.bottom, this.LIZIZ);
                    return;
                }
                return;
            }
            Intrinsics.checkNotNullExpressionValue(getBounds(), "getBounds(...)");
            RectF rectF2 = new RectF(r4.left, r4.top, r4.right, r4.bottom);
            Path path = new Path();
            path.moveTo(rectF2.right, rectF2.top);
            path.lineTo(rectF2.right, rectF2.bottom - this.LIZLLL);
            float f3 = rectF2.right;
            float f4 = 2;
            float f5 = this.LIZLLL * f4;
            float f6 = rectF2.bottom;
            path.arcTo(new RectF(f3 - f5, f6 - f5, f3, f6), 0.0f, 90.0f);
            path.lineTo(rectF2.left + this.LIZLLL, rectF2.bottom);
            float f7 = rectF2.left;
            float f8 = rectF2.bottom;
            float f9 = f4 * this.LIZLLL;
            path.arcTo(new RectF(f7, f8 - f9, f9 + f7, f8), 90.0f, 90.0f);
            path.lineTo(rectF2.left, rectF2.top);
            canvas.drawRect(rectF2, this.LIZ);
            canvas.drawPath(path, this.LIZIZ);
            return;
        }
        Intrinsics.checkNotNullExpressionValue(getBounds(), "getBounds(...)");
        RectF rectF3 = new RectF(r4.left, r4.top, r4.right, r4.bottom);
        Path path2 = new Path();
        path2.moveTo(rectF3.left, rectF3.bottom);
        path2.lineTo(rectF3.left, rectF3.top + this.LIZJ);
        float f10 = rectF3.left;
        float f11 = rectF3.top;
        float f12 = 2;
        float f13 = this.LIZJ * f12;
        path2.arcTo(new RectF(f10, f11, f13 + f10, f13 + f11), -180.0f, 90.0f);
        path2.lineTo(rectF3.right - this.LIZJ, rectF3.top);
        float f14 = rectF3.right;
        float f15 = f12 * this.LIZJ;
        float f16 = rectF3.top;
        path2.arcTo(new RectF(f14 - f15, f16, f14, f15 + f16), -90.0f, 90.0f);
        path2.lineTo(rectF3.right, rectF3.bottom);
        canvas.drawRect(rectF3, this.LIZ);
        canvas.drawPath(path2, this.LIZIZ);
    }
}
