package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.livesdk.popup.manager.LivePopupInfo;
import com.bytedance.android.livesdk.popup.manager.LivePopupWindowManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E2P, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E2P implements C1FXW, ByteXGenericLifecycleObserver {
    public LivePopupWindowManager a;
    public final Lifecycle b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onStart();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    private final void onStart() {
        LivePopupWindowManager livePopupWindowManager = this.a;
        if (livePopupWindowManager != null) {
            livePopupWindowManager.LIZLLL();
        }
    }

    @Override // X.C1FXW
    public final void LIZIZ(LivePopupWindowManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.a = manager;
        Lifecycle lifecycle = this.b;
        if (lifecycle != null) {
            lifecycle.addObserver(this);
        }
    }

    @Override // X.C1FXW
    public final void LIZJ(LivePopupWindowManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.a = null;
        Lifecycle lifecycle = this.b;
        if (lifecycle != null) {
            lifecycle.removeObserver(this);
        }
    }

    @Override // X.C1FXW
    public final boolean LIZ(LivePopupInfo info) {
        Lifecycle.State currentState;
        Intrinsics.checkNotNullParameter(info, "info");
        Lifecycle lifecycle = this.b;
        if (lifecycle == null || (currentState = lifecycle.getCurrentState()) == null) {
            currentState = Lifecycle.State.RESUMED;
        }
        return currentState.isAtLeast(Lifecycle.State.STARTED);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1E2P(Context context) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(context, "context");
        Lifecycle lifecycle2 = null;
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle2 = lifecycle;
        } else {
            FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(context);
            if (fragmentActivityLIZIZ != null) {
                lifecycle2 = fragmentActivityLIZIZ.getLifecycle();
            }
        }
        this.b = lifecycle2;
    }
}
