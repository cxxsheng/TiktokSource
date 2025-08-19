package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;

/* renamed from: X.1E8j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2280621E8j {
    public final Lifecycle LIZ;
    public LifecycleEventObserver LIZIZ;

    public C2280621E8j(Lifecycle lifecycle, LifecycleEventObserver lifecycleEventObserver) {
        this.LIZ = lifecycle;
        this.LIZIZ = lifecycleEventObserver;
        lifecycle.addObserver(lifecycleEventObserver);
    }
}
