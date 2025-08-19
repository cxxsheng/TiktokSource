package X;

import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.RenderProps;
import io.noties.markwon.SpanFactory;
import io.noties.markwon.core.CoreProps;
import io.noties.markwon.core.spans.LinkSpan;

/* renamed from: X.1Eqx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2298321Eqx implements SpanFactory {
    @Override // io.noties.markwon.SpanFactory
    public Object getSpans(MarkwonConfiguration markwonConfiguration, RenderProps renderProps) {
        return new LinkSpan(markwonConfiguration.theme(), CoreProps.LJI.require(renderProps), CoreProps.LJII.get(renderProps), markwonConfiguration.LIZJ);
    }
}
