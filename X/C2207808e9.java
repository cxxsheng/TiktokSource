package X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08e9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2207808e9<T> extends ClickableSpan {
    public final int a;
    public final T b;
    public final Function1<T, Unit> c;

    @Override // android.text.style.ClickableSpan
    public final void onClick(View widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (C1373505Ja.LIZIZ(widget, 1200)) {
            return;
        }
        this.c.invoke(this.b);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        super.updateDrawState(ds);
        ds.setColor(this.a);
        ds.setUnderlineText(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2207808e9(Object obj, int i, Function1 clickBlock) {
        Intrinsics.checkNotNullParameter(clickBlock, "clickBlock");
        this.a = i;
        this.b = obj;
        this.c = clickBlock;
    }
}
