package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B0W, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B0W implements LifecycleOwner, LifecycleEventObserver {
    public final Lifecycle a;
    public Lifecycle b;
    public final LifecycleRegistry c;
    public final String d;

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.c;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.d);
        sb.append('@');
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    public final void LIZ() {
        Lifecycle.State currentState;
        try {
            LifecycleRegistry lifecycleRegistry = this.c;
            Lifecycle.State state1 = this.a.getCurrentState();
            Lifecycle lifecycle = this.b;
            if (lifecycle != null) {
                currentState = lifecycle.getCurrentState();
            } else {
                currentState = null;
            }
            Intrinsics.checkNotNullParameter(state1, "state1");
            if (currentState != null && currentState.compareTo(state1) < 0) {
                state1 = currentState;
            }
            lifecycleRegistry.setCurrentState(state1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.ho.mul129", "ucusta1", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "update_lifecycle_state_failed");
        }
    }

    public C0B0W(LifecycleRegistry base) {
        Intrinsics.checkNotNullParameter(base, "base");
        this.a = base;
        this.b = null;
        this.c = new LifecycleRegistry(this);
        this.d = "MLO_";
        LIZ();
        base.addObserver(this);
        Lifecycle lifecycle = this.b;
        if (lifecycle != null) {
            lifecycle.addObserver(this);
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ();
    }
}
