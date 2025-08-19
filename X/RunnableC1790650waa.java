package X;

import com.ss.android.ugc.aweme.pizza_impl.engine.PzEngine;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0waa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class RunnableC1790650waa implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ PzEngine a;
    public final /* synthetic */ InterfaceC853130XSa b;

    public RunnableC1790650waa(PzEngine pzEngine, InterfaceC853130XSa interfaceC853130XSa) {
        this.a = pzEngine;
        this.b = interfaceC853130XSa;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List list = (List) this.a.LJFF.getValue();
        InterfaceC853130XSa interfaceC853130XSa = this.b;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC1790660wab) it.next()).LIZ(interfaceC853130XSa);
        }
    }
}
