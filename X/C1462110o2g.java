package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o2g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462110o2g {
    public final List<AbstractC1462130o2i> LIZ = new ArrayList();

    public final C1462120o2h LIZIZ() {
        C1462120o2h c1462120o2h = new C1462120o2h();
        Iterator<AbstractC1462130o2i> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((ArrayList) c1462120o2h.LIZ).add(it.next());
        }
        return c1462120o2h;
    }

    public final void LIZ(AbstractC1462130o2i node) {
        Intrinsics.checkNotNullParameter(node, "node");
        ((ArrayList) this.LIZ).add(node);
    }
}
