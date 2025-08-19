package X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VUx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C802920VUx extends ClickableSpan implements InterfaceC802930VUy {
    public final CharSequence a;
    public final int b;
    public final Function1<View, Unit> c;

    @Override // X.InterfaceC802930VUy
    public final CharSequence getText() {
        return this.a;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Function1<View, Unit> function1 = this.c;
        if (function1 != null) {
            function1.invoke(view);
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        super.updateDrawState(ds);
        ds.setColor(Integer.valueOf(this.b).intValue());
        ds.setUnderlineText(false);
    }

    public C802920VUx(CharSequence content, int i, String url, Function1 function1) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(url, "url");
        this.a = content;
        this.b = i;
        this.c = function1;
    }
}
