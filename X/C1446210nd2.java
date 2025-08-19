package X;

import android.text.TextUtils;
import com.bytedance.android.live.broadcast.api.monitor.game.CoreLinkTrace;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nd2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1446210nd2 extends AbstractC1446310ndC {
    public StartLiveViewModel LIZ;
    public LiveMode LIZIZ = LiveMode.VIDEO;

    @Override // X.InterfaceC1446410ndM
    public final void LIZIZ(C1446400ndL chain) {
        LiveMode value;
        Room currentRoom;
        InterfaceC1162204Zt<Room> room;
        InterfaceC1162204Zt<Room> room2;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
        Intrinsics.checkNotNullParameter(chain, "chain");
        StartLiveViewModel startLiveViewModel = this.LIZ;
        if (startLiveViewModel == null || (interfaceC1162204ZtVl1 = startLiveViewModel.vl1()) == null || (value = interfaceC1162204ZtVl1.getValue()) == null) {
            value = LiveMode.VIDEO;
        }
        this.LIZIZ = value;
        if (value.isStreamingBackground && (currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom()) != null) {
            if (currentRoom.isScreenshot && this.LIZIZ == LiveMode.SCREEN_RECORD && !TextUtils.equals(currentRoom.livePlatformSource, "timor_game")) {
                StartLiveViewModel startLiveViewModel2 = this.LIZ;
                if (startLiveViewModel2 != null && (room2 = startLiveViewModel2.getRoom()) != null) {
                    room2.setValue(currentRoom);
                }
                C639100OvJ.LIZIZ(this.LIZIZ.name(), "是录屏直播而不是小游戏直播", "IsStreamingInterceptorV2是录屏直播而不是小游戏直播");
                CoreLinkTrace.LJIIJ("game_broadcast_core_trace_check_params_click_start", "stream room is not timor_game", this.LIZIZ);
                return;
            }
            if (currentRoom.isThirdParty && this.LIZIZ == LiveMode.THIRD_PARTY) {
                StartLiveViewModel startLiveViewModel3 = this.LIZ;
                if (startLiveViewModel3 != null && (room = startLiveViewModel3.getRoom()) != null) {
                    room.setValue(currentRoom);
                }
                C639100OvJ.LIZIZ(this.LIZIZ.name(), "小游戏直播复用LiveMode.THIRD_PARTY的房间", "IsStreamingInterceptorV2小游戏直播复用LiveMode.THIRD_PARTY的房间");
                return;
            }
        }
        chain.process();
    }
}
