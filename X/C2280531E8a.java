package X;

import Y.ARunnableS385S0100000_49;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.1E8a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2280531E8a {
    public final Runnable LIZ;
    public final CopyOnWriteArrayList<InterfaceC2280681E8p> LIZIZ = new CopyOnWriteArrayList<>();
    public final Map<InterfaceC2280681E8p, C2280621E8j> LIZJ = new HashMap();

    public C2280531E8a(ARunnableS385S0100000_49 aRunnableS385S0100000_49) {
        this.LIZ = aRunnableS385S0100000_49;
    }

    public final void LIZ(InterfaceC2280681E8p interfaceC2280681E8p) {
        this.LIZIZ.remove(interfaceC2280681E8p);
        C2280621E8j c2280621E8j = (C2280621E8j) ((HashMap) this.LIZJ).remove(interfaceC2280681E8p);
        if (c2280621E8j != null) {
            c2280621E8j.LIZ.removeObserver(c2280621E8j.LIZIZ);
            c2280621E8j.LIZIZ = null;
        }
        this.LIZ.run();
    }
}
