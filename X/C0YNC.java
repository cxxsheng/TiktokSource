package X;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.style.LineBackgroundSpan;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YNC, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YNC implements LineBackgroundSpan {
    public final C871580Y0z a;

    public C0YNC(C871580Y0z c871580Y0z) {
        this.a = c871580Y0z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.text.style.LineBackgroundSpan
    public final void drawBackground(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence text, int i6, int i7, int i8) {
        float fLIZIZ;
        int spanStart;
        int spanEnd;
        int i9;
        Number numberValueOf;
        Number numberValueOf2;
        RectF rectF;
        Spanned spanned;
        Spanned spanned2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(text, "text");
        if (this.a == null) {
            return;
        }
        int color = paint.getColor();
        Shader shader = paint.getShader();
        C871580Y0z c871580Y0z = this.a;
        if (c871580Y0z.LJII) {
            fLIZIZ = i4 + paint.getFontMetricsInt().descent + C850710XIs.LIZIZ(1) + this.a.LJI;
        } else {
            fLIZIZ = c871580Y0z.LJI + i5;
        }
        C871580Y0z c871580Y0z2 = this.a;
        paint.setShader(new LinearGradient(0.0f, fLIZIZ - c871580Y0z2.LJFF, 0.0f, fLIZIZ, c871580Y0z2.LIZJ, c871580Y0z2.LIZLLL, Shader.TileMode.CLAMP));
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        if (this.a.LIZIZ) {
            rectF = new RectF(i, fLIZIZ - this.a.LJFF, i2, fLIZIZ);
        } else {
            boolean z = text instanceof Spanned;
            if (z && (spanned2 = (Spanned) text) != null) {
                spanStart = spanned2.getSpanStart(this);
            } else {
                spanStart = i;
            }
            if (z && (spanned = (Spanned) text) != null) {
                spanEnd = spanned.getSpanEnd(this);
            } else {
                spanEnd = i2;
            }
            if (spanStart <= i6) {
                numberValueOf = Integer.valueOf(i);
                i9 = 0;
            } else {
                i9 = 0;
                numberValueOf = Float.valueOf(new StaticLayout(text, i6, spanStart, this.a.LIZ, i2 * 2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false).getLineWidth(0));
            }
            if (spanEnd >= i7) {
                numberValueOf2 = Integer.valueOf(i2);
            } else {
                numberValueOf2 = Float.valueOf(new StaticLayout(text, i6, spanEnd, this.a.LIZ, i2 * 2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, i9).getLineWidth(i9));
            }
            rectF = new RectF(numberValueOf.floatValue(), fLIZIZ - this.a.LJFF, numberValueOf2.floatValue(), fLIZIZ);
        }
        float f = this.a.LJ;
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setShader(shader);
        paint.setColor(color);
    }
}
