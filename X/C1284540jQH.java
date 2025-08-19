package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0jQH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1284540jQH {
    public static final List<InterfaceC1284550jQI> LIZ = new ArrayList(2);

    public static synchronized void LIZ(long j, boolean z, boolean z2) {
        Iterator it = ((ArrayList) LIZ).iterator();
        while (it.hasNext()) {
            InterfaceC1284550jQI interfaceC1284550jQI = (InterfaceC1284550jQI) it.next();
            if (interfaceC1284550jQI != null) {
                interfaceC1284550jQI.onRefresh(z, j, z2, false);
            }
        }
    }
}
