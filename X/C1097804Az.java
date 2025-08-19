package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Az, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1097804Az extends Drawable {
    public final Paint LIZ;
    public float LIZIZ;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    public C1097804Az() {
        Paint paint = new Paint(1);
        this.LIZ = paint;
        this.LIZIZ = TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.LIZ.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.LIZ.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Rect bounds = getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        RectF rectF = new RectF(bounds);
        float f = this.LIZIZ;
        canvas.drawRoundRect(rectF, f, f, this.LIZ);
    }
}
