package X;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0zFf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1893000zFf extends MetricAffectingSpan {
    public final float a;

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        Intrinsics.checkNotNullParameter(textPaint, "textPaint");
    }

    public C1893000zFf(float f) {
        this.a = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        if (textPaint != null) {
            textPaint.setAlpha(MathKt__MathJVMKt.roundToInt(this.a * 255.0f));
        }
    }
}
