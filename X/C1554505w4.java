package X;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.media.api.IMediaReplayService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.05w4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1554505w4 extends MiddlewareRoomWidget {
    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        Bundle bundleD70;
        long id;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtPm1;
        IMediaReplayService iMediaReplayService;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(getComponentContext());
        Room room = null;
        if (interfaceC1540405tnLIZIZ != null) {
            bundleD70 = interfaceC1540405tnLIZIZ.D70();
        } else {
            bundleD70 = null;
        }
        InterfaceC1540405tn interfaceC1540405tnLIZIZ2 = C1572805z1.LIZIZ(getComponentContext());
        if (interfaceC1540405tnLIZIZ2 != null) {
            room = interfaceC1540405tnLIZIZ2.getRoom();
        }
        if (bundleD70 != null && !bundleD70.getBoolean("live.intent.extra.EXTRA_NO_FULL_VIDEO_BTN", false) && !PadConfigUtils.LIZJ()) {
            if (ServiceManager.getService(IMediaReplayService.class) != null && (iMediaReplayService = (IMediaReplayService) ServiceManager.getService(IMediaReplayService.class)) != null && iMediaReplayService.isShowGenerating()) {
                return;
            }
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.dataCenter;
            long id2 = 0;
            if (room != null) {
                id = room.getId();
            } else {
                id = 0;
            }
            c04yg.getClass();
            if (C04YG.LIZ(id, dataCenter) == null) {
                return;
            }
            DataCenter dataCenter2 = this.dataCenter;
            if (room != null) {
                id2 = room.getId();
            }
            RoomContext roomContextLIZ = C04YG.LIZ(id2, dataCenter2);
            if (roomContextLIZ == null || (interfaceC1162204ZtPm1 = roomContextLIZ.Pm1()) == null) {
                return;
            }
            interfaceC1162204ZtPm1.setValue(Boolean.TRUE);
        }
    }
}
