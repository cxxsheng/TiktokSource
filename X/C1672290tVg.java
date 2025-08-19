package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;

/* renamed from: X.0tVg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1672290tVg implements ByteXGenericLifecycleObserver {
    public final /* synthetic */ LifecycleOwner a;
    public final /* synthetic */ AbstractC1672280tVf b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.b.LIZ = null;
    }

    public C1672290tVg(FragmentActivity fragmentActivity, AbstractC1672280tVf abstractC1672280tVf) {
        this.a = fragmentActivity;
        this.b = abstractC1672280tVf;
    }
}
