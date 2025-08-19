package X;

import io.noties.markwon.MarkwonSpansFactory;
import io.noties.markwon.SpanFactory;
import java.util.Map;
import org.commonmark.node.Node;

/* renamed from: X.1EtO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2299831EtO implements MarkwonSpansFactory {
    public final Map<Class<? extends Node>, SpanFactory> LIZ;

    public C2299831EtO(Map<Class<? extends Node>, SpanFactory> map) {
        this.LIZ = map;
    }

    public final <N extends Node> SpanFactory LIZ(Class<N> cls) {
        return this.LIZ.get(cls);
    }
}
