package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B0V, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B0V implements LifecycleOwner, LifecycleEventObserver {
    public final Lifecycle a;
    public final LifecycleRegistry b = new LifecycleRegistry(this);
    public final String c;
    public boolean d;

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.b;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.c);
        sb.append('@');
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    public final void LIZIZ() {
        Lifecycle.State state;
        Lifecycle.State currentState;
        if (this.d) {
            state = Lifecycle.State.RESUMED;
        } else {
            state = Lifecycle.State.STARTED;
        }
        Lifecycle lifecycle = this.a;
        if (lifecycle != null) {
            currentState = lifecycle.getCurrentState();
        } else {
            currentState = null;
        }
        LifecycleRegistry lifecycleRegistry = this.b;
        if (currentState != null && (state == null || state.compareTo(currentState) >= 0)) {
            state = currentState;
        }
        lifecycleRegistry.setCurrentState(state);
    }

    public final void LIZ(boolean z) {
        this.d = z;
        LIZIZ();
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        LIZIZ();
    }

    public C0B0V(Lifecycle lifecycle, String str) {
        this.a = lifecycle;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VLO_");
        sb.append(str);
        this.c = StringBuilderCache.release(sb);
        this.d = true;
        LIZIZ();
        if (lifecycle != null) {
            lifecycle.addObserver(this);
        }
    }
}
