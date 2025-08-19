package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import java.util.Map;

/* renamed from: X.16fX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20874016fX extends C20874116fY {
    public final InterfaceC1487320ohL b;
    public final InterfaceC20901816k1 c;

    public final void LIZ(Map<String, Object> map) {
        long jLIZJ;
        String strLJ;
        IRoomBase iRoomBaseSF0;
        String string;
        IRoomBase iRoomBaseSF02;
        IBaseUser owner;
        C17G4 roomContext;
        C17G4 roomContext2;
        C20880916ge c20880916geLLLLZLL;
        C20903816kL c20903816kLN;
        InterfaceC20901816k1 interfaceC20901816k1 = this.c;
        String idString = null;
        if (interfaceC20901816k1 != null && (c20903816kLN = interfaceC20901816k1.N()) != null) {
            jLIZJ = c20903816kLN.LIZJ();
        } else {
            jLIZJ = 0;
        }
        map.put("channel_id", Long.valueOf(jLIZJ));
        InterfaceC20901816k1 interfaceC20901816k12 = this.c;
        if (interfaceC20901816k12 != null && (c20880916geLLLLZLL = interfaceC20901816k12.LLLLZLL()) != null) {
            strLJ = c20880916geLLLLZLL.LJ();
        } else {
            strLJ = null;
        }
        map.put("user_id", String.valueOf(strLJ));
        InterfaceC1487320ohL interfaceC1487320ohL = this.b;
        if (interfaceC1487320ohL != null && (roomContext2 = interfaceC1487320ohL.getRoomContext()) != null) {
            iRoomBaseSF0 = roomContext2.sF0();
        } else {
            iRoomBaseSF0 = null;
        }
        IRoom iRoom = (IRoom) iRoomBaseSF0;
        if (iRoom == null || (string = Long.valueOf(iRoom.getId()).toString()) == null) {
            string = "";
        }
        map.put("room_id", string);
        InterfaceC1487320ohL interfaceC1487320ohL2 = this.b;
        if (interfaceC1487320ohL2 != null && (roomContext = interfaceC1487320ohL2.getRoomContext()) != null) {
            iRoomBaseSF02 = roomContext.sF0();
        } else {
            iRoomBaseSF02 = null;
        }
        IRoom iRoom2 = (IRoom) iRoomBaseSF02;
        if (iRoom2 != null && (owner = iRoom2.getOwner()) != null) {
            idString = owner.getIdString();
        }
        map.put("anchor_id", String.valueOf(idString));
    }

    public C20874016fX(C20900616jp c20900616jp, InterfaceC1487320ohL interfaceC1487320ohL) {
        this.b = interfaceC1487320ohL;
        this.c = c20900616jp;
    }
}
