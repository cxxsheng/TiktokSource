package X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Gn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1367005Gn extends ClickableSpan {
    public final float a;
    public final int b;
    public final Function0<Unit> c;

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        ds.setTextSize(this.a);
        ds.setColor(this.b);
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View widget) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (!NoDoubleClickUtils.isDoubleClick(widget) && (function0 = this.c) != null) {
            function0.invoke();
        }
    }

    public C1367005Gn(float f, int i, Function0<Unit> function0) {
        this.a = f;
        this.b = i;
        this.c = function0;
    }
}
