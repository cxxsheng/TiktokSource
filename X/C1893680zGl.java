package X;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* renamed from: X.0zGl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1893680zGl extends MetricAffectingSpan {
    public final int a;

    public C1893680zGl(int i) {
        this.a = i;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.baselineShift += this.a;
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.baselineShift += this.a;
    }
}
