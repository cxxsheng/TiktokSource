package X;

import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.vscore_api.tab.MultiTabType;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.06KD, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06KD extends C06KC {
    @Override // X.C06KC
    public final void Jg(boolean z) {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3f35;
    }

    @Override // X.C06KC, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C06A0
    public final MultiTabType Ta() {
        return MultiTabType.PUBLIC_INTERACT_TAB;
    }

    @Override // X.C06KC, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        if (!(this.contentView instanceof FrameLayout)) {
            return;
        }
        super.onLoad(objArr);
    }
}
