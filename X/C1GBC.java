package X;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.1GBC, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1GBC {
    public static final C1GBC LIZIZ = new C1GBC();
    public static final Set<C1GBI> LIZJ = new HashSet();
    public C1GBC LIZ;

    public void LIZ(C2332391GBm c2332391GBm) {
        Iterator it = ((HashSet) LIZJ).iterator();
        while (it.hasNext()) {
            if (((C1GBI) it.next()).LIZ()) {
                return;
            }
        }
        C1GBC c1gbc = this.LIZ;
        if (c1gbc != null) {
            c1gbc.LIZ(c2332391GBm);
        }
    }
}
