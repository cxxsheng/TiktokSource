package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O09, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O09 {
    public final synchronized C0O06 LIZ(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ConcurrentHashMap<LifecycleOwner, C0O06> concurrentHashMap = C0O06.d;
        C0O06 c0o06 = concurrentHashMap.get(lifecycleOwner);
        if (c0o06 != null) {
            return c0o06;
        }
        C0O06 c0o062 = new C0O06(lifecycleOwner);
        concurrentHashMap.put(lifecycleOwner, c0o062);
        lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.0O0B
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_DESTROY) {
                    C0O06.d.remove(source);
                }
            }
        });
        return c0o062;
    }
}
