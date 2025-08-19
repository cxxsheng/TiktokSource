package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.LinkedHashMap;

/* renamed from: X.1Cx0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2251111Cx0 implements ByteXGenericLifecycleObserver {
    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        C2251071Cww.LJ = null;
        ((LinkedHashMap) C2251071Cww.LIZJ).clear();
    }
}
