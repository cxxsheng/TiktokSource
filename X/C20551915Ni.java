package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;

/* renamed from: X.15Ni, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20551915Ni implements ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;

    public void onDestroy() {
        throw null;
    }

    public C20551915Ni(LifecycleOwner lifecycleOwner) {
        Lifecycle lifecycle;
        this.a = lifecycleOwner;
        ByteXGenericLifecycleObserver byteXGenericLifecycleObserver = new ByteXGenericLifecycleObserver() { // from class: X.15No
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    destroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void destroy() {
                this.a.onDestroy();
            }
        };
        if (!C01G3.LIZ(3) && lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(byteXGenericLifecycleObserver);
        }
    }
}
