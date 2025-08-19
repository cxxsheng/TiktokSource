package X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gTK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1171110gTK extends ClickableSpan {
    public abstract boolean LIZ();

    @Override // android.text.style.ClickableSpan
    @Deprecated(message = "use onSpanClick")
    public final void onClick(View p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        ds.setColor(0);
        ds.setUnderlineText(false);
        ds.setFakeBoldText(false);
    }
}
