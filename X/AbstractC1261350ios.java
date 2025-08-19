package X;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0ios, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1261350ios {
    public final List<AbstractC1261460ip3<?, ?>> LIZ = new CopyOnWriteArrayList();

    public abstract String LIZ();

    public boolean LIZIZ() {
        return this instanceof C1261370iou;
    }

    public final void LIZJ() {
        if (LIZIZ()) {
            Iterator it = ((CopyOnWriteArrayList) this.LIZ).iterator();
            while (it.hasNext()) {
                AbstractC1261460ip3 abstractC1261460ip3 = (AbstractC1261460ip3) it.next();
                if (abstractC1261460ip3 != null) {
                    abstractC1261460ip3.LIZJ(false);
                }
            }
        }
    }
}
