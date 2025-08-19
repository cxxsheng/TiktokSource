package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.lang.ref.WeakReference;

/* renamed from: X.0Weo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C832710Weo implements ByteXGenericLifecycleObserver {
    public final /* synthetic */ Fragment a;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        C832690Wem c832690Wem = C832690Wem.LIZ;
        C832690Wem.LIZLLL = new WeakReference<>(this.a);
        C832690Wem c832690Wem2 = C832690Wem.LIZ;
        Fragment fragment = this.a;
        c832690Wem2.getClass();
        C832690Wem.LIZIZ.post(new RunnableC832680Wel(fragment));
    }

    public C832710Weo(Fragment fragment) {
        this.a = fragment;
    }
}
