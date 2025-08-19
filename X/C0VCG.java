package X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VCG, reason: invalid class name */
/* loaded from: classes13.dex */
public abstract class C0VCG extends ClickableSpan implements C0VCI {
    public final int a;
    public final String b;

    public boolean LIZ() {
        return true;
    }

    @Override // X.C0VCI
    public final String LIZIZ() {
        return this.b;
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint ds) {
        Intrinsics.checkNotNullParameter(ds, "ds");
        super.updateDrawState(ds);
        ds.setColor(this.a);
        ds.setUnderlineText(false);
    }

    public C0VCG(int i, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.a = i;
        this.b = text;
    }
}
