package X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rWW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1595930rWW extends ClickableSpan {
    public final InterfaceC1586960rI3 a;

    @Override // android.text.style.ClickableSpan
    public final void onClick(View widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
    }

    public C1595930rWW(InterfaceC1586960rI3 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.a = action;
    }
}
