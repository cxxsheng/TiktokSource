package androidx.compose.ui.text.android.style;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class PlaceholderSpan extends ReplacementSpan {
    public Paint.FontMetricsInt a;
    public int b;
    public int c;
    public boolean d;

    public static final class Companion {
    }

    public PlaceholderSpan() {
        throw null;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
    }

    public final Paint.FontMetricsInt LIZ() {
        Paint.FontMetricsInt fontMetricsInt = this.a;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fontMetrics");
        return null;
    }

    public final int LIZIZ() {
        if (this.d) {
            return this.c;
        }
        "PlaceholderSpan is not laid out yet.".toString();
        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
    }

    public final int LIZJ() {
        if (this.d) {
            return this.b;
        }
        "PlaceholderSpan is not laid out yet.".toString();
        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        this.d = true;
        paint.getTextSize();
        this.a = paint.getFontMetricsInt();
        if (LIZ().descent > LIZ().ascent) {
            this.b = (int) Math.ceil(0.0f);
            this.c = (int) Math.ceil(0.0f);
            if (fontMetricsInt != null) {
                fontMetricsInt.ascent = LIZ().ascent;
                fontMetricsInt.descent = LIZ().descent;
                fontMetricsInt.leading = LIZ().leading;
                if (fontMetricsInt.ascent > (-LIZIZ())) {
                    fontMetricsInt.ascent = -LIZIZ();
                }
                fontMetricsInt.top = Math.min(LIZ().top, fontMetricsInt.ascent);
                fontMetricsInt.bottom = Math.max(LIZ().bottom, fontMetricsInt.descent);
            }
            return LIZJ();
        }
        "Invalid fontMetrics: line height can not be negative.".toString();
        throw new IllegalArgumentException("Invalid fontMetrics: line height can not be negative.");
    }
}
