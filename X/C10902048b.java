package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.048b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10902048b extends ReplacementSpan {
    public final int a;

    public C10902048b(int i) {
        this.a = i;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        String str;
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (charSequence != null && charSequence.length() > this.a) {
            str = "...";
        } else {
            str = "";
        }
        return (int) paint.measureText(str);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        String str;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (charSequence != null && charSequence.length() > this.a) {
            str = "...";
        } else {
            str = "";
        }
        canvas.drawText(str, f, i4, paint);
    }
}
