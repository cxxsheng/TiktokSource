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

/* renamed from: X.049I, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C049I extends Drawable {
    public RectF LIZ = new RectF();
    public int LIZIZ;
    public final float LIZJ;
    public final Paint LIZLLL;
    public final Paint LJ;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    public C049I() {
        float fApplyDimension = TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.LIZJ = fApplyDimension;
        Paint paint = new Paint(1);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(fApplyDimension);
        paint.setColor(-65536);
        paint.setStyle(Paint.Style.STROKE);
        this.LIZLLL = paint;
        Paint paint2 = new Paint(1);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint2.setStrokeWidth(fApplyDimension);
        paint2.setColor(756422691);
        paint2.setStyle(Paint.Style.STROKE);
        this.LJ = paint2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect bounds) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        super.onBoundsChange(bounds);
        this.LIZ = new RectF(bounds);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.LIZLLL.setAlpha(i);
        this.LJ.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float f = this.LIZJ / 2;
        RectF rectF = this.LIZ;
        canvas.drawArc(rectF.left + f, rectF.top + f, rectF.right - f, rectF.bottom - f, -90.0f, 360.0f, false, this.LJ);
        RectF rectF2 = this.LIZ;
        canvas.drawArc(rectF2.left + f, rectF2.top + f, rectF2.right - f, rectF2.bottom - f, -90.0f, (this.LIZIZ / 100.0f) * 360, false, this.LIZLLL);
    }
}
