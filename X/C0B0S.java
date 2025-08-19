package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.android.live.platformplayer.layout.LivePlayerWidget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B0S, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B0S implements InterfaceC1429805bx, LifecycleEventObserver {
    public final LifecycleRegistry a = new LifecycleRegistry(this);
    public final /* synthetic */ LivePlayerWidget b;

    @Override // X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        return this.a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    public C0B0S(LivePlayerWidget livePlayerWidget) {
        this.b = livePlayerWidget;
        livePlayerWidget.getLifecycle().addObserver(this);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C277290An6.LIZ[event.ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.b.wi("customPlayerLifecycleOwner receive event ON_DESTROY");
                this.a.setCurrentState(Lifecycle.State.DESTROYED);
                source.getLifecycle().removeObserver(this);
                return;
            }
            return;
        }
        this.b.wi("customPlayerLifecycleOwner receive event ON_RESUME");
        this.a.setCurrentState(Lifecycle.State.RESUMED);
    }
}
