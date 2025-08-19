package X;

import android.graphics.Paint;
import android.text.TextPaint;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Emv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2295821Emv extends TextPaint {
    public Paint.FontMetricsInt LIZ;

    public C2295821Emv() {
        super(1);
    }

    @Override // android.graphics.Paint
    public final Paint.FontMetricsInt getFontMetricsInt() {
        Paint.FontMetricsInt fontMetricsInt = this.LIZ;
        if (fontMetricsInt == null) {
            Paint.FontMetricsInt fontMetricsInt2 = super.getFontMetricsInt();
            Intrinsics.checkNotNullExpressionValue(fontMetricsInt2, "getFontMetricsInt(...)");
            return fontMetricsInt2;
        }
        return fontMetricsInt;
    }
}
