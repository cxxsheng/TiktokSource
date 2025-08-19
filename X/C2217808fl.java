package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08fl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public class C2217808fl extends ReplacementSpan {
    public final float a;
    public final Integer b;
    public final boolean c;
    public final float d;

    public C2217808fl(float f, Integer num, boolean z, float f2) {
        this.a = f;
        this.b = num;
        this.c = z;
        this.d = f2;
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        return (int) (paint.measureText(charSequence, i, i2) + (2 * this.a));
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        float f2 = f + this.a;
        float f3 = i4 + this.d;
        Integer num = this.b;
        if (num != null) {
            paint.setColor(num.intValue());
        }
        paint.setUnderlineText(this.c);
        if (charSequence != null) {
            canvas.drawText(charSequence, i, i2, f2, f3, paint);
        }
    }
}
