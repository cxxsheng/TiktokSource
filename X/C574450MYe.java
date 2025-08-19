package X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;

/* renamed from: X.0MYe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C574450MYe extends ClickableSpan {
    public final int a;

    public C574450MYe(int i) {
        this.a = i;
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.a);
        textPaint.setUnderlineText(false);
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        C1754270vdu.LIZ().getProxy().updateApk(view.getContext());
        C1866710yZG.LJI("click_update_message", null);
    }
}
