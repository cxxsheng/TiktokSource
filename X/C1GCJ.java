package X;

import com.bytedance.pia.core.tracing.EventName;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.1GCJ, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GCJ {
    public final List<C1GC4> LIZ = new CopyOnWriteArrayList();
    public final Set<C1GDP> LIZIZ = new HashSet();
    public final AtomicLong LIZJ = new AtomicLong(0);

    public final C1GC4 LIZ(EventName eventName) {
        return new C1GC4(this, eventName, System.currentTimeMillis());
    }
}
