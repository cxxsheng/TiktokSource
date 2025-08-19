package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1711, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1711 {
    public static final AnonymousClass1713 LIZIZ = new AnonymousClass1713();
    public static AnonymousClass1711 LIZJ;
    public final List<AnonymousClass1714> LIZ = new ArrayList();

    public final void LIZ() {
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            ((AnonymousClass1714) it.next()).onEnd();
        }
    }
}
