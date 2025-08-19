package X;

import Y.AObserverS237S0100000_3;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.room.discovery.drawer.NewLiveDrawerEntranceWidget;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;

@PlayerViewControl(key = PlayerViewControl.KEY.LandscapeDrawer, needDynamicControl = true, type = PlayerViewControl.Type.TOP)
/* renamed from: X.06Hw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1625306Hw extends NewLiveDrawerEntranceWidget {
    @Override // com.bytedance.android.live.room.discovery.drawer.NewLiveDrawerEntranceWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.room.discovery.drawer.NewLiveDrawerEntranceWidget
    public final boolean wh() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && true == roomContextLIZLLL.LLFZ()) {
            return OrientationUtils.LJIIL();
        }
        return super.wh();
    }

    @Override // com.bytedance.android.live.room.discovery.drawer.NewLiveDrawerEntranceWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        super.onInit(objArr);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cmd_top_right_banner_load_url", new AObserverS237S0100000_3(this, 0));
        }
    }
}
