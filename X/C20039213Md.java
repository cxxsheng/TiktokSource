package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Md, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20039213Md<T, R> {
    public final List<InterfaceC20039113Mc<T, R>> LIZ = new ArrayList();

    public final void LIZ(C13MY handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        ((ArrayList) this.LIZ).add(handler);
    }

    public final Object LIZIZ(C20038913Ma c20038913Ma) {
        Iterator it = ((ArrayList) this.LIZ).iterator();
        C13MZ c13mzLIZ = null;
        while (it.hasNext()) {
            c13mzLIZ = ((InterfaceC20039113Mc) it.next()).LIZ(c20038913Ma, c13mzLIZ);
        }
        Intrinsics.checkNotNull(c13mzLIZ);
        return c13mzLIZ;
    }
}
