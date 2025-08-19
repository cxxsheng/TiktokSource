package X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;

/* renamed from: X.0Vs6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC815470Vs6 extends ClickableSpan {
    public boolean a;
    public final int b;
    public final int c;

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        int i;
        super.updateDrawState(textPaint);
        if (this.a) {
            i = this.c;
        } else {
            i = this.b;
        }
        textPaint.setColor(i);
        textPaint.setUnderlineText(false);
    }

    public AbstractC815470Vs6(int i, int i2) {
        this.b = i;
        this.c = i2;
    }
}
