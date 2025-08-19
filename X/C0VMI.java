package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;

/* renamed from: X.0VMI, reason: invalid class name */
/* loaded from: classes13.dex */
public class C0VMI implements ByteXGenericLifecycleObserver {
    public final /* synthetic */ C0VMG a;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        LifecycleOwner lifecycleOwner = this.a.LIZIZ;
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().removeObserver(this);
        }
        C0VMG c0vmg = this.a;
        c0vmg.LIZIZ = null;
        c0vmg.LIZJ = null;
    }

    public C0VMI(C0VMG c0vmg) {
        this.a = c0vmg;
    }
}
