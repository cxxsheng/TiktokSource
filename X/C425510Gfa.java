package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;

/* renamed from: X.0Gfa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C425510Gfa implements ByteXGenericLifecycleObserver {
    public static final C425510Gfa a = new C425510Gfa();
    public static C425560Gff b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            hideGuide();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void hideGuide() {
        C425560Gff c425560Gff = b;
        if (c425560Gff != null) {
            c425560Gff.LIZ();
        }
    }
}
