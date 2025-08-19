package X;

import com.larus.business.markdown.api.model.OrderedSymbol;
import com.larus.business.markdown.api.model.UnorderedSymbol;

/* renamed from: X.1Eql, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2298201Eql implements InterfaceC2298191Eqk {
    @Override // X.InterfaceC2298191Eqk
    public final OrderedSymbol LIZ() {
        return OrderedSymbol.DECIMAL;
    }

    @Override // X.InterfaceC2298191Eqk
    public final UnorderedSymbol LIZIZ(int i) {
        if (i == 0) {
            return UnorderedSymbol.DISC;
        }
        return UnorderedSymbol.CIRCLE;
    }
}
