package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.BlankEvent;
import com.bytedance.android.livesdk.widget.schedule.DelegateWidgetLoadTaskScheduler;
import com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.05tb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1539205tb extends LiveWidget {
    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4388;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        DataCenter dataCenter;
        super.onResume();
        if (isViewValid() && (dataCenter = this.dataCenter) != null) {
            dataCenter.lambda$put$1("cmd_p2_widget_loaded_v2", new BlankEvent());
            RoomContext roomContextLIZIZ = RoomContext.R9.LIZIZ(this.dataCenter);
            if (roomContextLIZIZ != null) {
                C1563105xS.LIZ(roomContextLIZIZ.to1().getValue()).onP2WidgetLoaded();
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        Room room;
        DelegateWidgetLoadTaskScheduler value;
        super.onCreate();
        C1GQ6 c1gq6 = new C1GQ6() { // from class: X.05th
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LIZIZ(true);
            }
        };
        if (!isViewValid() || (room = (Room) this.dataCenter.get("data_room")) == null) {
            return;
        }
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = this.dataCenter;
        long id = room.getId();
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(id, dataCenter);
        if (roomContextLIZ != null && (value = roomContextLIZ.qn1().getValue()) != null) {
            value.scheduleP2WidgetLoadTask(c1gq6, new IWidgetVisibilityControl() { // from class: X.05tB
                @Override // com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl
                public final void setWidgetInVisible() {
                }

                @Override // com.bytedance.android.livesdk.widget.schedule.api.IWidgetVisibilityControl
                public final void setWidgetVisible() {
                    this.LIZ.dataCenter.lambda$put$1("cmd_send_priority_widget_load_track", 2);
                }
            });
        }
        this.dataCenter.lambda$put$1("cmd_p2_widget_loaded", new BlankEvent());
    }
}
