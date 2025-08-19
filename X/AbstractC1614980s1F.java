package X;

import X.AbstractC1614720s0p;
import X.InterfaceC1615110s1S;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;

/* renamed from: X.0s1F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1614980s1F<STATE extends AbstractC1614720s0p, INTENT, M extends InterfaceC1615110s1S<INTENT, STATE>> extends AbstractC1614910s18<STATE, INTENT, M, C1627510sLS> {
    @Override // X.AbstractC1614910s18, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1614910s18
    /* renamed from: Ig */
    public final void onChanged(STATE state) {
        super.onChanged(state);
    }

    @Override // X.AbstractC1614910s18, androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        super.onChanged((AbstractC1614720s0p) obj);
    }
}
