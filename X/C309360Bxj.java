package X;

import com.bytedance.android.live.broadcastgame.api.interactgame.IGameDataService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bxj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C309360Bxj {
    public static final IGameDataService LIZ() {
        return (IGameDataService) ServiceManager.getService(IGameDataService.class);
    }

    public static final C0CIP LIZIZ() {
        return ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomInteractivityService(null, 0L);
    }

    public static final C0C62 LJFF() {
        return ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomMultiLinkService(null, 0L);
    }

    public static final InterfaceC1591810rPs LJIIJ() {
        return ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(null, 0L);
    }

    public static final boolean LIZJ() {
        String anchorAbValue;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        IRoom value2;
        InterfaceC1162204Zt<IRoom> room2 = LJIIJ().getRoom();
        if (room2 == null || (value2 = room2.getValue()) == null || (anchorAbValue = value2.getAnchorAbValue("audio_radio_v2")) == null) {
            anchorAbValue = "0";
        }
        if (!Intrinsics.areEqual(anchorAbValue, ProfileManager.VERSION) || (room = LJIIJ().getRoom()) == null || (value = room.getValue()) == null || !value.isLiveTypeAudio()) {
            return false;
        }
        return true;
    }

    public static final boolean LJ() {
        String anchorAbValue;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        IRoom value2;
        InterfaceC1162204Zt<IRoom> room2 = LJIIJ().getRoom();
        if (room2 == null || (value2 = room2.getValue()) == null || (anchorAbValue = value2.getAnchorAbValue("room_battle_mode_switch_audio")) == null) {
            anchorAbValue = "0";
        }
        if (!Intrinsics.areEqual(anchorAbValue, "3") || (room = LJIIJ().getRoom()) == null || (value = room.getValue()) == null || !value.isLiveTypeAudio()) {
            return false;
        }
        return true;
    }

    public static final boolean LIZLLL() {
        String anchorAbValue;
        String anchorAbValue2;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        IRoom value2;
        String anchorAbValue3;
        IRoom value3;
        IRoom value4;
        InterfaceC1162204Zt<IRoom> room2 = LJIIJ().getRoom();
        String str = "0";
        if (room2 == null || (value4 = room2.getValue()) == null || (anchorAbValue = value4.getAnchorAbValue("room_battle_mode_switch")) == null) {
            anchorAbValue = "0";
        }
        InterfaceC1162204Zt<IRoom> room3 = LJIIJ().getRoom();
        if (room3 == null || (value3 = room3.getValue()) == null || (anchorAbValue2 = value3.getAnchorAbValue("room_battle_none_mode_switch")) == null) {
            anchorAbValue2 = "0";
        }
        InterfaceC1162204Zt<IRoom> room4 = LJIIJ().getRoom();
        if (room4 != null && (value2 = room4.getValue()) != null && (anchorAbValue3 = value2.getAnchorAbValue("room_battle_mode_switch_audio")) != null) {
            str = anchorAbValue3;
        }
        if (((Boolean) C0Q6W.l3.getValue(null, C0Q6W.LIZ[450])).booleanValue() || Intrinsics.areEqual(anchorAbValue, "2") || Intrinsics.areEqual(anchorAbValue2, "2") || ((Intrinsics.areEqual(str, "2") || Intrinsics.areEqual(str, "3")) && (room = LJIIJ().getRoom()) != null && (value = room.getValue()) != null && value.isLiveTypeAudio())) {
            return true;
        }
        return false;
    }

    public static final C0C62 LJII(C1627510sLS c1627510sLS) {
        return ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomMultiLinkService(c1627510sLS);
    }

    public static final InterfaceC1591810rPs LJIILIIL(C1627510sLS c1627510sLS) {
        return ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(c1627510sLS);
    }

    public static final C0C62 LJI(MiddlewareRoomWidget middlewareRoomWidget) {
        Intrinsics.checkNotNullParameter(middlewareRoomWidget, "<this>");
        return ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomMultiLinkService(middlewareRoomWidget.getRoomContext());
    }

    public static final InterfaceC1591810rPs LJIIJJI(MiddlewareRoomWidget middlewareRoomWidget) {
        Intrinsics.checkNotNullParameter(middlewareRoomWidget, "<this>");
        return ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(middlewareRoomWidget.getRoomContext());
    }

    public static InterfaceC1622890sE0 LJIILLIIL(DataCenter dataCenter) {
        long jLongValue = 0;
        Long l = 0L;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class);
        if (l != null) {
            jLongValue = l.longValue();
        }
        return iRoomContextService.getBottomToolbarService(dataCenter, jLongValue);
    }

    public static final C0C62 LJIIIIZZ(Long l, DataCenter dataCenter) {
        long jLongValue;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        return iRoomContextService.getRoomMultiLinkService(dataCenter, jLongValue);
    }

    public static final InterfaceC1591810rPs LJIIL(MiddlewareRoomWidget middlewareRoomWidget, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(middlewareRoomWidget, "<this>");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(dataCenter, 0L);
    }

    public static final InterfaceC1591810rPs LJIILJJIL(Long l, DataCenter dataCenter) {
        long jLongValue;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        return iRoomContextService.getRoomDataContext(dataCenter, jLongValue);
    }
}
