package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0IPm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470270IPm {
    public final List<Long> LIZ = new ArrayList();
    public final int LIZIZ = 5000;

    public final void finalize() {
        synchronized (this) {
        }
    }

    public final void LIZ() {
        synchronized (this.LIZ) {
            LIZIZ();
            ((ArrayList) this.LIZ).add(Long.valueOf(System.currentTimeMillis()));
        }
    }

    public final void LIZIZ() {
        if (!((ArrayList) this.LIZ).isEmpty()) {
            Long lValueOf = Long.valueOf(System.currentTimeMillis() - this.LIZIZ);
            while (!((ArrayList) this.LIZ).isEmpty()) {
                Long l = (Long) ((ArrayList) this.LIZ).get(0);
                if (l.longValue() < lValueOf.longValue()) {
                    ((ArrayList) this.LIZ).remove(l);
                } else {
                    return;
                }
            }
        }
    }
}
