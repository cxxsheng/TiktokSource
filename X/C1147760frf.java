package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0frf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147760frf {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Map map) {
        IRoom room;
        Long lValueOf;
        IBaseUser owner;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        String idString = null;
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.getRoom();
            if (room != null) {
                lValueOf = Long.valueOf(room.getId());
            }
            HashMap map2 = (HashMap) map;
            map2.put("room_id", String.valueOf(lValueOf));
            if (room != null && (owner = room.getOwner()) != null) {
                idString = owner.getIdString();
            }
            map2.put("anchor_id", String.valueOf(idString));
        }
        room = null;
        lValueOf = null;
        HashMap map22 = (HashMap) map;
        map22.put("room_id", String.valueOf(lValueOf));
        if (room != null) {
            idString = owner.getIdString();
        }
        map22.put("anchor_id", String.valueOf(idString));
    }
}
