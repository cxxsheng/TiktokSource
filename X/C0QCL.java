package X;

import android.content.res.Configuration;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.ies.sdk.widgets.WidgetManager;

/* renamed from: X.0QCL, reason: invalid class name */
/* loaded from: classes8.dex */
public abstract class C0QCL extends LiveWidget {
    public abstract C0QFA Ig(Object obj);

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void enableSubWidgetManager() {
        RecyclableWidgetManager recyclableWidgetManager;
        super.enableSubWidgetManager();
        WidgetManager widgetManager = this.subWidgetManager;
        if ((widgetManager instanceof RecyclableWidgetManager) && (recyclableWidgetManager = (RecyclableWidgetManager) widgetManager) != null) {
            recyclableWidgetManager.f = true;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        super.onDestroy();
        C0QCJ c0qcj = C0QCJ.LIZ;
        c0qcj.getClass();
        if (((Boolean) C0QCJ.LIZLLL.getValue(c0qcj, C0QCJ.LIZIZ[1])).booleanValue()) {
            this.widgetCallback = null;
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Ig(configuration);
    }
}
