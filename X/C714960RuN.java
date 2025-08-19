package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0RuN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714960RuN {
    public final List<AbstractC714940RuL> LIZ = new ArrayList();

    public final void LIZ(AbstractC714940RuL abstractC714940RuL) {
        if (!((ArrayList) this.LIZ).contains(abstractC714940RuL)) {
            ((ArrayList) this.LIZ).add(abstractC714940RuL);
        }
    }

    public final void LIZIZ(C714970RuO c714970RuO) {
        C714970RuO c714970RuOLJIIIZ;
        for (AbstractC714940RuL abstractC714940RuL : this.LIZ) {
            if (c714970RuO == null) {
                abstractC714940RuL.getClass();
                c714970RuOLJIIIZ = C714970RuO.LJIIIZ();
            } else {
                c714970RuOLJIIIZ = c714970RuO;
            }
            abstractC714940RuL.LIZIZ(c714970RuOLJIIIZ);
        }
    }

    public final void LIZJ(C714970RuO c714970RuO) {
        C714970RuO c714970RuOLJIIIZ;
        for (AbstractC714940RuL abstractC714940RuL : this.LIZ) {
            if (c714970RuO == null) {
                abstractC714940RuL.getClass();
                c714970RuOLJIIIZ = C714970RuO.LJIIIZ();
            } else {
                c714970RuOLJIIIZ = c714970RuO;
            }
            abstractC714940RuL.LIZJ(c714970RuOLJIIIZ);
        }
    }
}
