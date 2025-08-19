package com.bytedance.android.live.broadcast.preview.v2.component.comp.noview;

import X.C06GQ;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.subbroadcast.SubBroadcastConnectCheckTask;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.jvm.internal.ALambdaS914S0100000_30;

/* loaded from: classes25.dex */
public final class PreviewMultiCameraWidget extends AbsPreviewWidget {
    public final String p = "PreviewMultiCameraWidget";
    public SubBroadcastConnectCheckTask q;

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        SubBroadcastConnectCheckTask subBroadcastConnectCheckTask = this.q;
        if (subBroadcastConnectCheckTask != null) {
            subBroadcastConnectCheckTask.LJFF.dispose();
            subBroadcastConnectCheckTask.LJ.dispose();
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        if (C06GQ.LIZ.getValue().LJ()) {
            SubBroadcastConnectCheckTask subBroadcastConnectCheckTask = new SubBroadcastConnectCheckTask(this.f, Jg(), this.context, new ALambdaS914S0100000_30(this, ReportExperiment.MASK_REPORT));
            this.q = subBroadcastConnectCheckTask;
            subBroadcastConnectCheckTask.LIZ();
        }
    }
}
