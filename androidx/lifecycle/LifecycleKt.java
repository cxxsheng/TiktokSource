package androidx.lifecycle;

import X.C23627097m;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes45.dex */
public final class LifecycleKt {
    public static final LifecycleCoroutineScope getCoroutineScope(Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(lifecycle, "<this>");
        while (true) {
            LifecycleCoroutineScope lifecycleCoroutineScope = (LifecycleCoroutineScope) lifecycle.getInternalScopeRef().get();
            if (lifecycleCoroutineScope != null) {
                return lifecycleCoroutineScope;
            }
            C23627097m c23627097m = new C23627097m(lifecycle, SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
            AtomicReference<Object> internalScopeRef = lifecycle.getInternalScopeRef();
            while (!internalScopeRef.compareAndSet(null, c23627097m)) {
                if (internalScopeRef.get() != null) {
                    break;
                }
            }
            BuildersKt__Builders_commonKt.launch$default(c23627097m, Dispatchers.getMain().getImmediate(), null, new LifecycleCoroutineScopeImpl$register$1(c23627097m, null), 2, null);
            return c23627097m;
        }
    }
}
