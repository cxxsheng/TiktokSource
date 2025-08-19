package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.context.InteractToolsBaseContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nz4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1459870nz4 implements LifecycleEventObserver {
    public final InteractToolsBaseContext a;

    public AbstractC1459870nz4(InteractToolsBaseContext interactToolsContext) {
        Intrinsics.checkNotNullParameter(interactToolsContext, "interactToolsContext");
        this.a = interactToolsContext;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_DESTROY) {
            ((C1459830nz0) this).LIZ();
            source.getLifecycle().removeObserver(this);
        }
    }
}
