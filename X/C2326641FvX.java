package X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FvX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2326641FvX extends ClickableSpan {
    public final InterfaceC2326681Fvb a;
    public final String b;

    @Override // android.text.style.ClickableSpan
    public final void onClick(View widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.a.LIZ(widget, this.b);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        ds.setUnderlineText(false);
        ds.setColor(-16496243);
    }

    public C2326641FvX(InterfaceC2326681Fvb handler, String word) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(word, "word");
        this.a = handler;
        this.b = word;
    }
}
