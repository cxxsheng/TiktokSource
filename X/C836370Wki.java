package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C836370Wki extends Drawable {
    public final List<String> LIZ;
    public final float LIZIZ;
    public final Paint LIZJ;
    public final RectF LIZLLL;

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
        this.LIZLLL.set(getBounds());
        RectF rectF = this.LIZLLL;
        float f = this.LIZIZ;
        float f2 = 2;
        rectF.inset(f / f2, f / f2);
        if (this.LIZ != null) {
            RectF rectF2 = this.LIZLLL;
            float f3 = rectF2.right - rectF2.left;
            this.LIZJ.setShader(new LinearGradient(0.0f, 1.0f, f3, 1.0f, C1593990rTO.LIZJ(this.LIZ.get(0)), C1593990rTO.LIZJ(this.LIZ.get(r1.size() - 1)), Shader.TileMode.CLAMP));
        }
        RectF rectF3 = this.LIZLLL;
        canvas.drawRoundRect(rectF3, rectF3.height() / f2, this.LIZLLL.height() / f2, this.LIZJ);
    }

    public C836370Wki(int i, List list, int i2) {
        i = (i2 & 1) != 0 ? -1 : i;
        this.LIZ = (i2 & 2) != 0 ? null : list;
        float fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(1);
        this.LIZIZ = fLJIIIZ;
        Paint paint = new Paint(1);
        paint.setColor(i);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(fLJIIIZ);
        this.LIZJ = paint;
        this.LIZLLL = new RectF();
    }
}
