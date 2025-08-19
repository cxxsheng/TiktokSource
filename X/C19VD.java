package X;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* renamed from: X.19VD, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19VD implements LineHeightSpan {
    public final int a;

    public C19VD(int i) {
        this.a = i;
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        if (fontMetricsInt == null) {
            return;
        }
        fontMetricsInt.descent = this.a;
        fontMetricsInt.ascent = 0;
    }
}
