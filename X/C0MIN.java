package X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* renamed from: X.0MIN, reason: invalid class name */
/* loaded from: classes6.dex */
public class C0MIN extends ClickableSpan {
    public final int a;
    public String b;

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
    }

    public C0MIN(int i) {
        this.a = i;
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setColor(this.a);
        textPaint.setUnderlineText(false);
    }
}
