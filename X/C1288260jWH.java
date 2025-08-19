package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0jWH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1288260jWH {
    public static final List<InterfaceC1287850jVc> LIZ = new ArrayList();
    public static final List<InterfaceC1288270jWI> LIZIZ = new ArrayList();

    public static void LIZ(boolean z) {
        Iterator it = ((ArrayList) LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1288270jWI) it.next()).LIZ(z);
        }
    }
}
