package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zLc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1896690zLc {
    public final synchronized C1896680zLb LIZ(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        ConcurrentHashMap<LifecycleOwner, C1896680zLb> concurrentHashMap = C1896680zLb.d;
        C1896680zLb c1896680zLb = concurrentHashMap.get(lifecycleOwner);
        if (c1896680zLb != null) {
            return c1896680zLb;
        }
        C1896680zLb c1896680zLb2 = new C1896680zLb(lifecycleOwner);
        concurrentHashMap.put(lifecycleOwner, c1896680zLb2);
        lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.0zLd
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_DESTROY) {
                    C1896680zLb.d.remove(source);
                }
            }
        });
        return c1896680zLb2;
    }
}
