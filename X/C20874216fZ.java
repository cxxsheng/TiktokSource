package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomBase;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16fZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20874216fZ extends C20874116fY {
    public final InterfaceC1487320ohL b;
    public final InterfaceC20901816k1 c;

    public C20874216fZ(InterfaceC20901816k1 interfaceC20901816k1, InterfaceC1487320ohL interfaceC1487320ohL) {
        this.b = interfaceC1487320ohL;
        this.c = interfaceC20901816k1;
    }

    public final void LIZ(String str, JSONObject extra) {
        Long lValueOf;
        IRoomBase iRoomBaseSF0;
        InterfaceC20945216r1 interfaceC20945216r1LLFII;
        C20903316kG c20903316kGLLLIIII;
        IRoom iRoomLJIILJJIL;
        String secUid;
        String idStr;
        String idString;
        IBaseUser owner;
        C17G4 roomContext;
        C20903816kL c20903816kLN;
        C20924616nh c20924616nhA;
        Intrinsics.checkNotNullParameter(extra, "extra");
        LiveTracingMonitorKt.EventModule eventModule = LiveTracingMonitorKt.EventModule.PK;
        InterfaceC20901816k1 interfaceC20901816k1 = this.c;
        IRoom iRoom = null;
        if (interfaceC20901816k1 != null && (c20924616nhA = interfaceC20901816k1.A()) != null) {
            c20924616nhA.LIZLLL(extra);
        }
        InterfaceC20901816k1 interfaceC20901816k12 = this.c;
        if (interfaceC20901816k12 != null && (c20903816kLN = interfaceC20901816k12.N()) != null) {
            lValueOf = Long.valueOf(c20903816kLN.LIZJ());
        } else {
            lValueOf = null;
        }
        C20881316gi.LIZLLL(extra, "channel_id", String.valueOf(lValueOf));
        InterfaceC1487320ohL interfaceC1487320ohL = this.b;
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            iRoomBaseSF0 = roomContext.sF0();
        } else {
            iRoomBaseSF0 = null;
        }
        IRoom iRoom2 = (IRoom) iRoomBaseSF0;
        if (iRoom2 != null && C20874316fa.LIZ(iRoom2)) {
            iRoom = iRoom2;
        }
        String str2 = "";
        if (iRoom != null) {
            if (iRoom2 == null || !C20874316fa.LIZ(iRoom2)) {
                idStr = "";
            } else {
                idStr = iRoom.getIdStr();
            }
            C20881316gi.LIZLLL(extra, "room_id", idStr);
            if (iRoom2 == null || !C20874316fa.LIZ(iRoom2) || (owner = iRoom.getOwner()) == null || (idString = owner.getIdString()) == null) {
                idString = "";
            }
            C20881316gi.LIZLLL(extra, "anchor_id", idString);
        }
        InterfaceC20901816k1 interfaceC20901816k13 = this.c;
        if (interfaceC20901816k13 != null && (c20903316kGLLLIIII = interfaceC20901816k13.LLLIIII()) != null && (iRoomLJIILJJIL = c20903316kGLLLIIII.LJIILJJIL()) != null) {
            C20881316gi.LIZLLL(extra, "to_room_id", String.valueOf(iRoomLJIILJJIL.getId()));
            if (iRoomLJIILJJIL.getOwner() != null) {
                IBaseUser owner2 = iRoomLJIILJJIL.getOwner();
                if (owner2 != null && (secUid = owner2.getSecUid()) != null) {
                    str2 = secUid;
                }
                C20881316gi.LIZLLL(extra, "set_to_user_id", str2);
            }
        }
        C20881316gi.LIZLLL(extra, "business_api_name", str);
        HashMap map = new HashMap();
        map.put("android_event_key", "ttlive_link_business_api_call");
        map.put("business_api_name", str);
        InterfaceC20901816k1 interfaceC20901816k14 = this.c;
        if (interfaceC20901816k14 != null && (interfaceC20945216r1LLFII = interfaceC20901816k14.LLFII()) != null) {
            interfaceC20945216r1LLFII.LIZLLL("ttlive_link_business_api_call", eventModule, map, extra, 0L);
        }
    }
}
