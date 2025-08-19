package X;

import io.noties.markwon.MarkwonSpansFactory;
import io.noties.markwon.SpanFactory;
import java.util.HashMap;
import java.util.Map;
import org.commonmark.node.Node;

/* renamed from: X.1EtH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2299761EtH implements MarkwonSpansFactory.Builder {
    public final Map<Class<? extends Node>, SpanFactory> LIZ = new HashMap(3);

    @Override // io.noties.markwon.MarkwonSpansFactory.Builder
    public final <N extends Node> MarkwonSpansFactory.Builder setFactory(Class<N> cls, SpanFactory spanFactory) {
        if (spanFactory == null) {
            ((HashMap) this.LIZ).remove(cls);
            return this;
        }
        ((HashMap) this.LIZ).put(cls, spanFactory);
        return this;
    }
}
