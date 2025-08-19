package Y;

import X.C17K4;
import X.C17K5;
import X.C17KL;
import X.C17KM;
import X.C17LP;
import X.C2359291HGy;
import X.InterfaceC21055817Ld;
import android.view.View;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes39.dex */
public class ACListenerS5S0210000_43 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$1(ACListenerS5S0210000_43 aCListenerS5S0210000_43, View view) {
        C17KM c17km = (C17KM) aCListenerS5S0210000_43.l0;
        boolean z = aCListenerS5S0210000_43.z2;
        InterfaceC21055817Ld interfaceC21055817Ld = (InterfaceC21055817Ld) aCListenerS5S0210000_43.l1;
        if (z) {
            c17km.getClass();
        } else {
            c17km.getClass();
        }
        C17K5 c17k5 = (C17K5) interfaceC21055817Ld;
        List<Room> list = c17k5.p.LIZ;
        if (list != null && !Lists.isEmpty(list)) {
            c17k5.o = c17k5.p.LIZ.size();
        }
        c17k5.q.a = c17k5.CV(c17k5.p);
        c17k5.q.notifyDataSetChanged();
    }

    public static final void onClick$0(ACListenerS5S0210000_43 aCListenerS5S0210000_43, View view) {
        C17KL c17kl = (C17KL) aCListenerS5S0210000_43.l0;
        boolean z = aCListenerS5S0210000_43.z2;
        C17LP c17lp = (C17LP) aCListenerS5S0210000_43.l1;
        if (z) {
            c17kl.c = !c17kl.c;
        }
        boolean z2 = c17kl.c;
        C17K4 c17k4 = (C17K4) c17lp;
        c17k4.getClass();
        Boolean boolValueOf = Boolean.valueOf(z2);
        HashMap map = new HashMap();
        Room currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
        if (currentRoom != null) {
            map.put("room_id", String.valueOf(currentRoom.getRoomId()));
            map.put("anchor_id", currentRoom.getOwnerUserIdString());
        }
        map.put("room_status", "live");
        map.put("anchor_connect_status", "0");
        if (boolValueOf.booleanValue()) {
            map.put("button_type", "show");
        } else {
            map.put("button_type", "fold");
        }
        map.put("connection_type", "");
        map.put("connection_sub_type", "");
        map.put("invite_mode", "");
        map.put("source", "link_banner");
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_list_fold_click", map, new Object[0]);
        if (z2) {
            List<Room> list = c17k4.v.LIZ;
            if (list != null && !Lists.isEmpty(list)) {
                c17k4.u = c17k4.v.LIZ.size();
            }
        } else {
            c17k4.GV(c17k4.v);
        }
        c17k4.w.a = c17k4.HV(c17k4.v, z2);
        c17k4.w.notifyDataSetChanged();
    }

    public ACListenerS5S0210000_43(Object obj, boolean z, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z2 = z;
        this.l1 = obj2;
    }
}
