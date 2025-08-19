package X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;

/* renamed from: X.0gRL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1169880gRL implements InterfaceC1168960gPr {
    public final Map<Callable<?>, Future<?>> LIZ = new LinkedHashMap();

    public AbstractC1169880gRL() {
        new LinkedHashSet();
    }

    public final void LIZ() {
        Iterator it = ((LinkedHashMap) this.LIZ).entrySet().iterator();
        while (it.hasNext()) {
            Future future = (Future) ((Map.Entry) it.next()).getValue();
            if (!future.isDone() && !future.isCancelled()) {
                future.cancel(true);
            }
            it.remove();
        }
    }
}
