package X;

import android.view.Surface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;

/* renamed from: X.0o6o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1464670o6o extends LiveRecyclableWidget {
    public abstract String Ig();

    public abstract void Jg();

    public abstract void Kg(boolean z, Surface surface, int i);

    public abstract void Lg(boolean z);

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public abstract void th();

    public abstract void uh(int i, String str, String str2, boolean z);

    public abstract void vh();

    public abstract void wh(String str);

    public abstract void xh();
}
