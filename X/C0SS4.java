package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.property.ToolOptToolBarGuideHide;

/* renamed from: X.0SS4, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SS4 implements ByteXGenericLifecycleObserver {
    public static final C0SS4 a = new C0SS4();
    public static C425560Gff b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            pause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            hide();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void hide() {
        C425560Gff c425560Gff = b;
        if (c425560Gff != null) {
            c425560Gff.LIZ();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void pause() {
        C425560Gff c425560Gff;
        if (((Boolean) ToolOptToolBarGuideHide.LIZ.getValue()).booleanValue() && (c425560Gff = b) != null) {
            c425560Gff.LIZ();
        }
    }
}
