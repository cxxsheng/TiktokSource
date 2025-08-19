package X;

import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VCF, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VCF extends C0VCG {
    public final String c;
    public final boolean d;
    public final boolean e;
    public final String f;

    @Override // X.C0VCG, X.C0VCI
    public final boolean LIZ() {
        return this.e;
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Context context = widget.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C799350VHe.LIZ(context, this.c, this.f, this.d);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0VCF(String text, int i, String url, boolean z, String title, boolean z2, int i2) {
        super(i, text);
        z = (i2 & 8) != 0 ? true : z;
        z2 = (i2 & 16) != 0 ? true : z2;
        title = (i2 & 32) != 0 ? "" : title;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        this.c = url;
        this.d = z;
        this.e = z2;
        this.f = title;
    }
}
