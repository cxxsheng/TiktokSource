package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.chatroom.progressbar.IProgressCastService;
import com.bytedance.android.livesdk.widget.LiveThumbProcessWidget;

/* renamed from: X.06Z6, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06Z6 extends LiveThumbProcessWidget {
    @Override // com.bytedance.android.livesdk.widget.LiveThumbProcessWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.widget.LiveThumbProcessWidget
    public final IProgressCastService Ig() {
        return new C1715106gs();
    }
}
