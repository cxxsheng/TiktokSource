package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.ss.android.ugc.aweme.xtab.newtab.fragment.LiveTabFeedChannelFragment;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AxZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C283780AxZ implements LifecycleOwner, LifecycleEventObserver {
    public final LifecycleOwner a;
    public final LifecycleRegistry b;

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.b;
    }

    public C283780AxZ(LiveTabFeedChannelFragment parentOwner) {
        Intrinsics.checkNotNullParameter(parentOwner, "parentOwner");
        this.a = parentOwner;
        this.b = new LifecycleRegistry(this);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        switch (C277710Anm.LIZ[event.ordinal()]) {
            case 1:
                this.b.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
                return;
            case 2:
                this.b.handleLifecycleEvent(Lifecycle.Event.ON_START);
                return;
            case 3:
                this.b.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
                return;
            case 4:
                this.b.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
                return;
            case 5:
                this.b.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
                return;
            case 6:
                this.b.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
                return;
            case 7:
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
