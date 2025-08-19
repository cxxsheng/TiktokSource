package X;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import java.util.Objects;

/* renamed from: X.0XD2, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XD2 extends MetricAffectingSpan {
    public final int a;

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a));
    }

    public C0XD2(int i) {
        this.a = i;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setTypeface(Typeface.create(textPaint.getTypeface(), this.a, false));
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setTypeface(Typeface.create(textPaint.getTypeface(), this.a, false));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C0XD2.class == obj.getClass() && this.a == ((C0XD2) obj).a) {
            return true;
        }
        return false;
    }
}
