package X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hhU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1218330hhU extends ClickableSpan {
    public final Object a;
    public InterfaceC1218320hhT b;

    @Override // android.text.style.ClickableSpan
    public final void onClick(View widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
    }

    public C1218330hhU(Object obj) {
        this.a = obj;
    }
}
