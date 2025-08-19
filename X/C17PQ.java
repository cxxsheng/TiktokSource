package X;

import com.bytedance.android.live.core.log.ALogger;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.17PQ, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17PQ {
    public static final C17PQ LIZ = new C17PQ();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public final void LIZ() {
        if (!LIZIZ.compareAndSet(false, true)) {
            return;
        }
        C17PP c17pp = C17PS.LIZ;
        C17PM c17pm = new C17PM(this);
        c17pp.getClass();
        synchronized (c17pp.LIZ) {
            List<? extends C17PN> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) c17pp.LIZIZ);
            mutableList.add(c17pm);
            c17pp.LIZIZ = mutableList;
        }
        ALogger.i("ScopeErrorHandler", "global error handler is installed");
    }
}
