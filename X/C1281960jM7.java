package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0jM7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281960jM7 implements InterfaceC967510bAw {
    public final List<LinkedHashMap<Long, Long>> LIZ = new ArrayList();
    public final List<LinkedHashMap<Long, Long>> LIZIZ = new ArrayList();
    public long LIZJ = 0;
    public long LIZLLL = 0;
    public long LJ = 0;
    public double LJFF = 0.0d;

    public final String toString() {
        return "cputime:{deltaTime:" + this.LIZLLL + " usage:" + this.LJFF + " totaltime:" + LIZ() + "}";
    }

    public final long LIZ() {
        if (this.LIZJ == 0 && !((ArrayList) this.LIZ).isEmpty()) {
            Iterator it = ((ArrayList) this.LIZ).iterator();
            while (it.hasNext()) {
                Iterator it2 = ((LinkedHashMap) it.next()).entrySet().iterator();
                while (it2.hasNext()) {
                    this.LIZJ += ((Long) ((Map.Entry) it2.next()).getValue()).longValue();
                }
            }
        }
        return this.LIZJ;
    }
}
