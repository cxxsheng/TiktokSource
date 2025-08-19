package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;

/* renamed from: X.044H, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C044H implements ByteXGenericLifecycleObserver {
    public final /* synthetic */ LifecycleOwner a;
    public final /* synthetic */ Runnable b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.a.getLifecycle().removeObserver(this);
        this.b.run();
    }

    public C044H(LifecycleOwner lifecycleOwner, Runnable runnable) {
        this.a = lifecycleOwner;
        this.b = runnable;
    }
}
