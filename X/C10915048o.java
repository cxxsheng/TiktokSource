package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.style.ReplacementSpan;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.048o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10915048o extends ReplacementSpan {
    public final Context a;
    public final float b;
    public final int c;
    public final int d;
    public final int e;
    public final float f;
    public final Paint g;

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence text, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(text, "text");
        this.g.setTextSize(this.b);
        return ((int) this.g.measureText(text, i, i2)) + (((int) this.f) * 2);
    }

    public C10915048o(Context context, float f, int i, int i2, int i3, float f2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = f;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = f2;
        this.g = new Paint(1);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence text, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(paint, "paint");
        this.g.setTextSize(this.b);
        if (Build.VERSION.SDK_INT >= 28) {
            this.g.setTypeface(Typeface.create(Typeface.DEFAULT, this.e, false));
        }
        Paint.FontMetrics fontMetrics = this.g.getFontMetrics();
        float f2 = fontMetrics.bottom - fontMetrics.top;
        this.g.setColor(this.d);
        float fMeasureText = this.g.measureText(text, i, i2);
        float f3 = i5 - i3;
        float f4 = 2;
        float f5 = this.f;
        float f6 = i3;
        float fLIZ = C1878450ysC.LIZ(this.a, 6.0f);
        RectF rectF = new RectF(f + fLIZ, (((f3 - f2) / f4) - f5) + f6, f + fMeasureText + (this.f * f4) + fLIZ, ((f3 + f2) / f4) + f5 + f6);
        float f7 = this.f;
        canvas.drawRoundRect(rectF, f7, f7, this.g);
        this.g.setColor(this.c);
        this.g.setTextSize(this.b);
        this.g.setTextAlign(Paint.Align.CENTER);
        canvas.drawText(text, i, i2, f + this.f + (fMeasureText / f4) + ((int) fLIZ), ((f6 + (f3 / 2.0f)) + (f2 / 2.0f)) - fontMetrics.bottom, this.g);
    }
}
