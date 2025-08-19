package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17yb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC21247017yb {
    public abstract AbstractC21246917ya LIZ();

    public final void LIZIZ() {
        C21247317ye c21247317ye = C21247417yf.LIZ;
        AbstractC21246917ya holder = LIZ();
        synchronized (c21247317ye) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            if (holder.LIZ.compareAndSet(false, true)) {
                ((ConcurrentHashMap) c21247317ye.LIZLLL).put(holder.getClass(), holder);
                C21247117yc c21247117yc = c21247317ye.LJFF;
                c21247117yc.getClass();
                c21247117yc.LIZJ.addAll(holder.LIZJ());
                c21247117yc.LIZLLL.addAll(holder.LIZIZ());
            }
        }
    }
}
