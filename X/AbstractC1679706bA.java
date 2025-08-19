package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.danmaku.LiveByteCastDanmakuHelper;
import com.bytedance.android.livesdk.castscreen.leboController.bytecast.ui.LiveByteCastUIManager;

/* renamed from: X.06bA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public abstract class AbstractC1679706bA extends AbstractC1679606b9 {
    public final LiveByteCastDanmakuHelper a = new LiveByteCastDanmakuHelper();

    @Override // X.AbstractC1679606b9, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean Kg() {
        if (C1648306Qs.LIZ(this.dataCenter) && LiveByteCastUIManager.LJIILJJIL()) {
            return true;
        }
        return false;
    }
}
