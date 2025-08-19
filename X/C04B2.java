package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04B2, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04B2 extends Drawable {
    public final float LIZ = UtilityKotlinExtentionsKt.LJIIIZ(8);
    public final Paint LIZIZ;
    public final RectF LIZJ;
    public float LIZLLL;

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

    public C04B2(int i) {
        Paint paint = new Paint(1);
        paint.setColor(i);
        paint.setStyle(Paint.Style.FILL);
        this.LIZIZ = paint;
        this.LIZJ = new RectF();
        this.LIZLLL = UtilityKotlinExtentionsKt.LJIIIZ(72);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.LIZJ.set(getBounds());
        float f = this.LIZLLL;
        if (f > 0.0f) {
            RectF rectF = this.LIZJ;
            rectF.bottom = rectF.top + f;
        }
        RectF rectF2 = this.LIZJ;
        float f2 = this.LIZ;
        canvas.drawRoundRect(rectF2, f2, f2, this.LIZIZ);
    }
}
