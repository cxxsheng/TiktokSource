package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.widget.PreviewCoverPickerWidget;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0nXW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1442790nXW extends PreviewCoverPickerWidget {
    public final int y = 14;
    public final int z = 14;

    @Override // com.bytedance.android.live.broadcast.widget.PreviewCoverPickerWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d388d;
    }

    @Override // com.bytedance.android.live.broadcast.widget.PreviewCoverPickerWidget, com.bytedance.android.live.broadcast.preview.base.AbsRecyclablePreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.widget.PreviewCoverPickerWidget
    public final int uh() {
        return this.y;
    }

    @Override // com.bytedance.android.live.broadcast.widget.PreviewCoverPickerWidget
    public final int vh() {
        return this.z;
    }
}
