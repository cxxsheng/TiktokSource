package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0Oeb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C628740Oeb {
    public final Object LIZJ = new Object();
    public final List<Long> LIZ = new ArrayList();
    public final int LIZIZ = 5000;

    public final void LIZ() {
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
