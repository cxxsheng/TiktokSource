package X;

import com.bytedance.iesgurd.core.ReqType;
import com.bytedance.iesgurd.exception.ExceptionWithCode;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0qaM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1559870qaM {
    public C1559920qaR LIZ;
    public C1559930qaS LIZIZ;
    public C1559900qaP LIZJ;

    public final void LIZ() {
        C1559920qaR c1559920qaR = this.LIZ;
        if (c1559920qaR != null && c1559920qaR.LIZ) {
            ConcurrentHashMap<String, Long> concurrentHashMap = C1559920qaR.LIZJ;
            Long l = concurrentHashMap.get(c1559920qaR.LIZIZ);
            if (l == null || System.currentTimeMillis() - l.longValue() > 600000) {
                concurrentHashMap.put(c1559920qaR.LIZIZ, Long.valueOf(System.currentTimeMillis()));
            } else {
                throw new ExceptionWithCode(600, "repeat gecko update request in 600s");
            }
        }
        C1559900qaP c1559900qaP = this.LIZJ;
        if (c1559900qaP != null) {
            C1559900qaP.LJ.remove(c1559900qaP.LIZJ);
        }
        C1559930qaS c1559930qaS = this.LIZIZ;
        if (c1559930qaS != null) {
            synchronized (c1559930qaS) {
                long j = 60000;
                if (System.currentTimeMillis() - C1559930qaS.LIZLLL > j) {
                    C1559930qaS.LIZJ = 0;
                }
                if (C1559930qaS.LIZJ == 3 && c1559930qaS.LIZIZ == ReqType.NORMAL) {
                    c1559930qaS.LIZ = true;
                    C1559930qaS.LJ = System.currentTimeMillis();
                } else {
                    c1559930qaS.LIZ = false;
                }
                if (c1559930qaS.LIZ && System.currentTimeMillis() - C1559930qaS.LJ <= j) {
                    throw new ExceptionWithCode(601, "gecko update request failed more than 3 times");
                }
                c1559930qaS.LIZ = false;
            }
        }
    }
}
