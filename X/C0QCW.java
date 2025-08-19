package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0QCW, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QCW extends AbsPreviewWidget {
    public final String p = "PreviewInitSchemeHandleWidget";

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
        StartLiveScene startLiveScene;
        C1444870nas c1444870nasLJ;
        PreviewSourceParam previewSourceParam;
        String activitySchema;
        super.onCreate();
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if ((interfaceC1445080nbD instanceof StartLiveScene) && (startLiveScene = (StartLiveScene) interfaceC1445080nbD) != null && (c1444870nasLJ = startLiveScene.LJ()) != null && (previewSourceParam = c1444870nasLJ.LJIIL) != null && (activitySchema = previewSourceParam.getActivitySchema()) != null) {
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(this.context, activitySchema);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handle activity schema, schema: ");
            sb.append(activitySchema);
            ALogger.i("NewStartLiveFragmentTag", StringBuilderCache.release(sb));
        }
    }
}
