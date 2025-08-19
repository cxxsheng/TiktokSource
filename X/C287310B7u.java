package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.Window;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;

/* renamed from: X.0B7u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C287310B7u extends AbsPreviewWidget {
    public final String p = "DebugEnvPreviewWidget";

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        Window window;
        super.onCreate();
        if (C442650HHg.LIZIZ()) {
            for (Context baseContext = this.context; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
                if (baseContext instanceof Activity) {
                    Activity activity = (Activity) baseContext;
                    if (activity != null && (window = activity.getWindow()) != null) {
                        window.setSoftInputMode(48);
                        return;
                    }
                    return;
                }
                if (!(baseContext instanceof ContextWrapper)) {
                    return;
                }
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        Window window;
        super.onResume();
        if (C442650HHg.LIZIZ()) {
            for (Context baseContext = this.context; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
                if (baseContext instanceof Activity) {
                    Activity activity = (Activity) baseContext;
                    if (activity != null && (window = activity.getWindow()) != null) {
                        window.setSoftInputMode(48);
                        return;
                    }
                    return;
                }
                if (!(baseContext instanceof ContextWrapper)) {
                    return;
                }
            }
        }
    }
}
