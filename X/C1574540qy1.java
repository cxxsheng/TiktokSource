package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0qy1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574540qy1 {
    public final List<AbstractC1574610qy8> LIZ = new ArrayList();
    public C1574520qxz LIZIZ;

    public final byte[] LIZ() {
        byte[] bArrLIZIZ;
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            AbstractC1574610qy8 abstractC1574610qy8 = (AbstractC1574610qy8) it.next();
            abstractC1574610qy8.LIZ = this.LIZIZ;
            if (abstractC1574610qy8.LIZ() && (bArrLIZIZ = abstractC1574610qy8.LIZIZ()) != null) {
                abstractC1574610qy8.LIZJ(bArrLIZIZ);
                return bArrLIZIZ;
            }
        }
        return null;
    }
}
