package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.style.ReplacementSpan;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.04C1, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04C1 extends ReplacementSpan {
    public final float a;
    public final Rect b = new Rect();

    public C04C1(float f) {
        this.a = f;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        return MathKt__MathJVMKt.roundToInt(this.a);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        this.b.set((int) f, i3, (int) (f + this.a), i5);
        paint.setColor(0);
        canvas.drawRect(this.b, paint);
    }
}
