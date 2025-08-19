package X;

import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.06JS, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06JS extends LiveRecyclableWidget {
    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d410f;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a247";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Object obj;
        InterfaceC1162304Zu interfaceC1162304Zu;
        if (isViewValid()) {
            String str = null;
            if (objArr != null) {
                obj = objArr[0];
            } else {
                obj = null;
            }
            if (obj instanceof String) {
                str = (String) obj;
            }
            if (TextUtils.equals(str, "cmd_replay_widget_refreshed")) {
                DataCenter dataCenter = this.dataCenter;
                Boolean bool = Boolean.TRUE;
                dataCenter.lambda$put$1("cmd_replay_widget_refreshed", bool);
                C1704406f9 c1704406f9 = ReplayDataContext.Q;
                DataCenter dataCenter2 = this.dataCenter;
                c1704406f9.getClass();
                ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter2);
                if (replayDataContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) replayDataContextLIZIZ.M.LIZ(replayDataContextLIZIZ, ReplayDataContext.R[41])) != null) {
                    interfaceC1162304Zu.setValue(bool);
                    return;
                }
                return;
            }
            AnonymousClass0701.LJJIII().LIZIZ(this.dataCenter);
        }
    }
}
