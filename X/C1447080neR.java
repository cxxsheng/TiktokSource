package X;

import android.text.TextUtils;
import com.bytedance.android.live.broadcast.minigame.MiniGameStartLiveViewModel;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0neR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1447080neR extends AbstractC1446310ndC {
    public MiniGameStartLiveViewModel LIZ;

    @Override // X.InterfaceC1446410ndM
    public final void LIZIZ(C1446400ndL chain) {
        LiveMode value;
        InterfaceC1162204Zt<Room> room;
        Room value2;
        InterfaceC1162204Zt<Room> room2;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtHl1;
        Intrinsics.checkNotNullParameter(chain, "chain");
        MiniGameStartLiveViewModel miniGameStartLiveViewModel = this.LIZ;
        if (miniGameStartLiveViewModel == null || (interfaceC1162204ZtHl1 = miniGameStartLiveViewModel.hl1()) == null || (value = interfaceC1162204ZtHl1.getValue()) == null) {
            value = LiveMode.SCREEN_RECORD;
        }
        if (value == LiveMode.SCREEN_RECORD && value.isStreamingBackground) {
            String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
            MiniGameStartLiveViewModel miniGameStartLiveViewModel2 = this.LIZ;
            if (miniGameStartLiveViewModel2 != null && (room = miniGameStartLiveViewModel2.getRoom()) != null && (value2 = room.getValue()) != null && value2.getLiveRoomMode() == 4 && TextUtils.equals(value2.livePlatformSource, "timor_game") && Room.isValid(value2) && Intrinsics.areEqual(value2.getOwnerUserIdString(), currentUserIdStr)) {
                MiniGameStartLiveViewModel miniGameStartLiveViewModel3 = this.LIZ;
                if (miniGameStartLiveViewModel3 != null && (room2 = miniGameStartLiveViewModel3.getRoom()) != null) {
                    room2.setValue(value2);
                    return;
                }
                return;
            }
        }
        chain.process();
    }
}
