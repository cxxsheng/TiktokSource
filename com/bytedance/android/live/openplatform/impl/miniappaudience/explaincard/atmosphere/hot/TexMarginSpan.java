package com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.atmosphere.hot;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class TexMarginSpan extends ReplacementSpan {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(13));

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        return (int) paint.measureText(charSequence, i, i2);
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        String string;
        CharSequence charSequenceSubSequence;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(paint, "paint");
        paint.getFontMetrics((Paint.FontMetrics) this.a.getValue());
        if (charSequence == null || (charSequenceSubSequence = charSequence.subSequence(i, i2)) == null || (string = charSequenceSubSequence.toString()) == null) {
            string = "";
        }
        canvas.drawText(string, f, i4 - (((Paint.FontMetrics) this.a.getValue()).descent / 2), paint);
    }
}
