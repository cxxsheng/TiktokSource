package X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0eUm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1095130eUm {
    public static final List<InterfaceC1095140eUn> LIZ = new ArrayList();

    public static synchronized void LIZ(HashMap map) {
        Iterator it = ((ArrayList) LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1095140eUn) it.next()).LIZ(map);
        }
    }
}
