package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.LiveRoomMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Xg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1920107Xg implements InterfaceC1920907Xo {
    @Override // X.InterfaceC1920907Xo
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1920907Xo
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJ() {
        return 8;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJFF() {
        return 8;
    }

    @Override // X.InterfaceC1920907Xo
    public final String LJI() {
        return "#00FFFFFF";
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJII() {
        return 0;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIIIIZZ() {
        return 4;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIIIZ() {
        return 0;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIIJ() {
        return 8;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIIJJI() {
        return 0;
    }

    @Override // X.InterfaceC1920907Xo
    public final String LJIIL() {
        return "";
    }

    @Override // X.InterfaceC1920907Xo
    public final Integer LJIILJJIL() {
        return null;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIILL() {
        return 8;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LJIILLIIL() {
        return 0;
    }

    @Override // X.InterfaceC1920907Xo
    public final ImageModel LJIIZILJ() {
        return null;
    }

    @Override // X.InterfaceC1920907Xo
    public final ImageModel LJIJ() {
        return null;
    }

    @Override // X.InterfaceC1920907Xo
    public final String LJIJI() {
        return "#80FFFFFF";
    }

    @Override // X.InterfaceC1920907Xo
    public final String getBgColor() {
        return "#3d000000";
    }

    @Override // X.InterfaceC1920907Xo
    public final int getPriority() {
        return 0;
    }

    @Override // X.InterfaceC1920907Xo
    public final String getTextColor() {
        return "#ffffff";
    }

    @Override // X.InterfaceC1920907Xo
    public final void LIZLLL() {
    }

    public C1920107Xg() {
        C2400541IrR c2400541IrR = C2400541IrR.LIZ;
    }

    @Override // X.InterfaceC1920907Xo
    public final int LIZ() {
        InterfaceC1920907Xo.LIZ.getClass();
        return 1;
    }

    @Override // X.InterfaceC1920907Xo
    public final Map<String, String> getLogParams() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("suggest_key", "live_status"), TuplesKt.to("suggest_type", "default"));
    }

    @Override // X.InterfaceC1920907Xo
    public final String getDescription() {
        InterfaceC1162204Zt<Room> room;
        Room value;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && value.visibilityRange == 11) {
            return "试播彩排中";
        }
        return "直播状态";
    }

    @Override // X.InterfaceC1920907Xo
    public final String getSchema() {
        InterfaceC1162204Zt<Room> room;
        Room value;
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null && (value = room.getValue()) != null && value.visibilityRange == 11 && (roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3)) != null && (room2 = roomContextLIZLLL.getRoom()) != null && (value2 = room2.getValue()) != null && value2.getLiveRoomMode() == LiveRoomMode.Normal.getValue()) {
            return "sslocal://webcast_dispatch/AnchorPerfWidget/open";
        }
        return "";
    }

    @Override // X.InterfaceC1920907Xo
    public final InterfaceC1920907Xo LJIILIIL(C06B8 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof C07XM) {
            return ((C07XM) event).LIZJ(null);
        }
        C2400541IrR c2400541IrR = C2400541IrR.LIZ;
        InterfaceC1920907Xo interfaceC1920907Xo = C2400541IrR.LIZIZ.get(event.getClass());
        if (interfaceC1920907Xo == null) {
            return this;
        }
        return interfaceC1920907Xo;
    }
}
