package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04DL, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04DL extends Drawable {
    public final Paint LIZ = new Paint(1);
    public final RectF LIZIZ = new RectF();
    public final float LIZJ = 1.0f;
    public final int LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4D000000");
    public final int LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4DFFFFFF");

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

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.LIZIZ.set(getBounds());
        this.LIZIZ.right -= this.LIZJ;
        this.LIZ.setColor(this.LIZLLL);
        this.LIZ.setStyle(Paint.Style.FILL);
        RectF rectF = this.LIZIZ;
        float f = 2;
        canvas.drawRoundRect(rectF, rectF.height() / f, this.LIZIZ.height() / f, this.LIZ);
        this.LIZ.setColor(this.LJ);
        this.LIZ.setStyle(Paint.Style.STROKE);
        this.LIZ.setStrokeWidth(this.LIZJ);
        RectF rectF2 = this.LIZIZ;
        float f2 = this.LIZJ;
        rectF2.inset(f2 / f, f2 / f);
        RectF rectF3 = this.LIZIZ;
        canvas.drawRoundRect(rectF3, rectF3.height() / f, this.LIZIZ.height() / f, this.LIZ);
    }
}
