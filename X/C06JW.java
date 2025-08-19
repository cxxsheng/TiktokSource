package X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.view.LightView;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.ReplayConfigSettingKeys;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.06JW, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06JW extends LiveWidget {
    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d40f9;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        View view = this.contentView;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.06JV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1162304Zu interfaceC1162304Zu;
                    C1704406f9 c1704406f9 = ReplayDataContext.Q;
                    DataCenter dataCenter = this.a.dataCenter;
                    c1704406f9.getClass();
                    ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
                    if (replayDataContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) replayDataContextLIZIZ.N.LIZ(replayDataContextLIZIZ, ReplayDataContext.R[42])) != null) {
                        interfaceC1162304Zu.setValue(Boolean.TRUE);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        LightView lightView;
        super.onCreate();
        View view = this.contentView;
        if ((view instanceof LightView) && (lightView = (LightView) view) != null) {
            Boolean value = ReplayConfigSettingKeys.REPLAY_SHOW_SHADOW_PLAYER_BACKGROUND.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            lightView.setNeedDraw(value.booleanValue());
        }
    }
}
