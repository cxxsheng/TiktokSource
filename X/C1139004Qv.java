package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.04Qv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1139004Qv implements InterfaceC1903307Qu {
    public final DataCenter LIZ;
    public final RoomContext LIZIZ;

    @Override // X.InterfaceC1903307Qu
    public final RoomContext LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1903307Qu
    public final DataCenter LIZIZ() {
        return this.LIZ;
    }

    public C1139004Qv(DataCenter dataCenter, RoomContext roomContext) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        this.LIZ = dataCenter;
        this.LIZIZ = roomContext;
        if (roomContext != null && (room = roomContext.getRoom()) != null && (value = room.getValue()) != null) {
            value.getRoomId();
        }
    }
}
