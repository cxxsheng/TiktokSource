package X;

import android.app.Activity;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import java.lang.ref.WeakReference;

/* renamed from: X.0msD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1417180msD extends ClickableSpan {
    public final WeakReference<Activity> a;

    public abstract void LIZ(Activity activity);

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }

    public AbstractC1417180msD(Activity activity) {
        this.a = new WeakReference<>(activity);
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Activity activity = this.a.get();
        if (activity == null) {
            return;
        }
        LIZ(activity);
    }
}
