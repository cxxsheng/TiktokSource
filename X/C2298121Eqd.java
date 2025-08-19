package X;

import android.text.style.ClickableSpan;
import android.view.View;
import com.larus.business.markdown.api.model.CitationSpanClickListener;
import io.noties.markwon.core.spans.CustomCitationSpan;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Eqd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2298121Eqd extends ClickableSpan {
    public final CustomCitationSpan a;
    public final CitationSpanClickListener b;

    @Override // android.text.style.ClickableSpan
    public final void onClick(View widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        CustomCitationSpan customCitationSpan = this.a;
        customCitationSpan.getClass();
        customCitationSpan.b.LIZIZ(widget, customCitationSpan.e);
        CitationSpanClickListener citationSpanClickListener = this.b;
        if (citationSpanClickListener != null) {
            citationSpanClickListener.onClick(this.a);
        }
    }

    public C2298121Eqd(CustomCitationSpan span, CitationSpanClickListener citationSpanClickListener) {
        Intrinsics.checkNotNullParameter(span, "span");
        this.a = span;
        this.b = citationSpanClickListener;
    }
}
