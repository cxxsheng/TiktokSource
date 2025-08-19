package X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O06, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O06 implements LifecycleEventObserver {
    public static final C0O09 c = new C0O09();
    public static final ConcurrentHashMap<LifecycleOwner, C0O06> d = new ConcurrentHashMap<>();
    public final LifecycleOwner a;
    public final ConcurrentHashMap<String, LinkedList<View>> b;

    public C0O06(LifecycleOwner lifecycleOwner) {
        this.a = lifecycleOwner;
        lifecycleOwner.getLifecycle().addObserver(this);
        this.b = new ConcurrentHashMap<>();
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (source.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            this.b.clear();
        }
    }
}
