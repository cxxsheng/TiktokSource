package X;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0q8U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1542590q8U {
    public static final void LIZIZ(ContextProviderFactory contextProviderFactory) {
        C1543000q99 c1543000q99 = (C1543000q99) contextProviderFactory.provideInstance(C1543000q99.class);
        if (c1543000q99 != null) {
            c1543000q99.LJIILIIL++;
        }
        InterfaceC1542580q8T interfaceC1542580q8T = (InterfaceC1542580q8T) contextProviderFactory.provideInstance(InterfaceC1542580q8T.class);
        if (interfaceC1542580q8T != null) {
            interfaceC1542580q8T.LIZIZ(contextProviderFactory);
        }
    }

    public static final void LIZ(ContextProviderFactory contextProviderFactory, int i, String str) {
        C1543000q99 c1543000q99 = (C1543000q99) contextProviderFactory.provideInstance(C1543000q99.class);
        if (c1543000q99 != null) {
            ((ArrayList) c1543000q99.LJIIIIZZ).add(Integer.valueOf(i));
            List<String> list = c1543000q99.LJIIIZ;
            if (str == null) {
                str = "";
            }
            ((ArrayList) list).add(str);
        }
        InterfaceC1542580q8T interfaceC1542580q8T = (InterfaceC1542580q8T) contextProviderFactory.provideInstance(InterfaceC1542580q8T.class);
        if (interfaceC1542580q8T != null) {
            interfaceC1542580q8T.LJIIIIZZ(contextProviderFactory);
        }
    }
}
