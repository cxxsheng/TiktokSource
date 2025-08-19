package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QJM, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class C0QJM extends LiveWidget implements C0QKN {
    public C0QK6 a;
    public C0QJN b;

    public abstract void Ig();

    @Override // X.C0QKN
    public final void LJJLIIIJJIZ(C0PH9 roomDelegate) {
        Intrinsics.checkNotNullParameter(roomDelegate, "roomDelegate");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onCreate() {
        super.onCreate();
        Ig();
        C0QJN c0qjn = this.b;
        if (c0qjn != null) {
            c0qjn.LIZ(this);
        }
    }
}
