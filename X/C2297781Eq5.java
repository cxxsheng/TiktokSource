package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.TextPaint;
import io.noties.markwon.core.MarkwonTheme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Eq5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2297781Eq5 extends C2297611Epo {
    @Override // X.C2297611Epo, android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
    }

    @Override // X.C2297611Epo, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint tp) {
        Intrinsics.checkNotNullParameter(tp, "tp");
        LIZIZ(tp);
    }

    @Override // X.C2297611Epo, android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint p) {
        Intrinsics.checkNotNullParameter(p, "p");
        LIZIZ(p);
    }

    public final void LIZIZ(TextPaint textPaint) {
        Float fValueOf;
        switch (this.d) {
            case 1:
                fValueOf = Float.valueOf(C2297891EqG.LIZIZ);
                break;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                fValueOf = Float.valueOf(C2297891EqG.LIZ);
                break;
            default:
                return;
        }
        if (fValueOf == null) {
            return;
        }
        float fFloatValue = fValueOf.floatValue();
        textPaint.setFakeBoldText(true);
        textPaint.setTextSize(fFloatValue);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2297781Eq5(MarkwonTheme theme, int i) {
        super(theme, i);
        Intrinsics.checkNotNullParameter(theme, "theme");
    }
}
