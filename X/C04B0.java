package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04B0, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04B0 extends Drawable {
    public final Paint LIZ;
    public int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final int LJI;
    public final int LJII;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return getBounds().height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return getBounds().width();
    }

    public C04B0() {
        Paint paint = new Paint();
        this.LIZ = paint;
        this.LIZJ = 1000;
        this.LIZLLL = 270;
        this.LJ = DuxUnitExtensionKt.LIZ(3.0f);
        this.LJFF = DuxUnitExtensionKt.LIZ(20.0f);
        this.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(C1740710vI2.LIZJ(), R.color.ConstTextInverse);
        this.LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(C1740710vI2.LIZJ(), R.color.__res_0x7f06009d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(C1740710vI2.LIZJ(), R.color.ConstTextInverse);
        paint.setAntiAlias(true);
        paint.setStrokeCap(Paint.Cap.ROUND);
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
    public final boolean onLevelChange(int i) {
        int i2 = this.LIZJ;
        if (i > i2) {
            i = i2;
        }
        this.LIZIZ = i;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.drawColor(0);
        Rect bounds = getBounds();
        Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
        int iWidth = bounds.width() / 2;
        int iHeight = bounds.height() / 2;
        float f = 2;
        float fWidth = (bounds.width() - (this.LJFF * f)) / f;
        float fHeight = (bounds.height() - (this.LJFF * f)) / f;
        float f2 = this.LJFF;
        RectF rectF = new RectF(fWidth, fHeight, (f2 * f) + fWidth, (f2 * f) + fHeight);
        this.LIZ.setStyle(Paint.Style.STROKE);
        this.LIZ.setColor(this.LJII);
        this.LIZ.setStrokeWidth(this.LJ);
        float f3 = iWidth;
        float f4 = iHeight;
        canvas.drawCircle(f3, f4, this.LJFF, this.LIZ);
        this.LIZ.setStrokeWidth(this.LJ);
        this.LIZ.setColor(this.LJI);
        canvas.drawArc(rectF, this.LIZLLL, (int) (((this.LIZIZ * 1.0d) / this.LIZJ) * 360), false, this.LIZ);
        this.LIZ.setTextSize(DuxUnitExtensionKt.LIZ(12.0f));
        this.LIZ.setTextAlign(Paint.Align.CENTER);
        this.LIZ.setStyle(Paint.Style.FILL);
        this.LIZ.setColor(-1);
        this.LIZ.setStrokeWidth(1.0f);
        StringBuilder sb = StringBuilderCache.get();
        sb.append((this.LIZIZ * 100) / this.LIZJ);
        sb.append('%');
        canvas.drawText(StringBuilderCache.release(sb), f3, f4 + (this.LIZ.getTextSize() / f), this.LIZ);
    }
}
