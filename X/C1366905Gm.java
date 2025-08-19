package X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Gm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1366905Gm extends ClickableSpan {
    public final float a;
    public final int b;
    public final Function1<View, Unit> c;

    @Override // android.text.style.ClickableSpan
    public final void onClick(View widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.c.invoke(widget);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        ds.setTextSize(this.a);
        ds.setColor(this.b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1366905Gm(float f, int i, Function1<? super View, Unit> onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.a = f;
        this.b = i;
        this.c = onClickListener;
    }
}
