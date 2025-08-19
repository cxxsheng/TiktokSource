package Y;

import X.C1456640ntr;
import X.C17J1;
import X.C17K4;
import X.C17K9;
import X.C17KB;
import X.C20990916yO;
import X.InterfaceC1456630ntq;
import android.content.DialogInterface;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.RivalExtraInfo;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.Iterator;

/* loaded from: classes39.dex */
public class ACListenerS24S0301000_43 implements DialogInterface.OnClickListener {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$1(ACListenerS24S0301000_43 aCListenerS24S0301000_43, DialogInterface dialogInterface, int i) {
        C17KB c17kb = (C17KB) aCListenerS24S0301000_43.l0;
        Room room = (Room) aCListenerS24S0301000_43.l1;
        RivalExtraInfo rivalExtraInfo = (RivalExtraInfo) aCListenerS24S0301000_43.l2;
        int i2 = aCListenerS24S0301000_43.i3;
        c17kb.getClass();
        ARunnableS22S0301000_43 aRunnableS22S0301000_43 = new ARunnableS22S0301000_43(c17kb, room, rivalExtraInfo, i2, 0);
        InterfaceC1456630ntq.f2.getClass();
        if (C1456640ntr.LIZ() != null) {
            C1456640ntr.LIZ().LLFF(14, aRunnableS22S0301000_43, "leave_for_apply", false);
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$4(ACListenerS24S0301000_43 aCListenerS24S0301000_43, DialogInterface dialogInterface, int i) {
        C17K9 c17k9 = (C17K9) aCListenerS24S0301000_43.l0;
        Room room = (Room) aCListenerS24S0301000_43.l1;
        RivalExtraInfo rivalExtraInfo = (RivalExtraInfo) aCListenerS24S0301000_43.l2;
        int i2 = aCListenerS24S0301000_43.i3;
        c17k9.getClass();
        ARunnableS22S0301000_43 aRunnableS22S0301000_43 = new ARunnableS22S0301000_43(c17k9, room, rivalExtraInfo, i2, 1);
        InterfaceC1456630ntq.f2.getClass();
        if (C1456640ntr.LIZ() != null) {
            C1456640ntr.LIZ().LLFF(14, aRunnableS22S0301000_43, "leave_for_apply", false);
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$0(ACListenerS24S0301000_43 aCListenerS24S0301000_43, DialogInterface dialogInterface, int i) {
        C17KB c17kb = (C17KB) aCListenerS24S0301000_43.l0;
        Room room = (Room) aCListenerS24S0301000_43.l1;
        RivalExtraInfo rivalExtraInfo = (RivalExtraInfo) aCListenerS24S0301000_43.l2;
        int i2 = aCListenerS24S0301000_43.i3;
        c17kb.getClass();
        Room currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
        Iterator<User> it = c17kb.h2().e.iterator();
        while (it.hasNext()) {
            User next = it.next();
            if (currentRoom != null && c17kb.r.getLinkOutManager() != null) {
                c17kb.r.getLinkOutManager().LIZ(new C20990916yO(C17J1.LIZ(), next.getLiveRoomId(), 14, next.getIdStr(), next.getSecUid(), "cancel_for_apply", "", 0));
            }
        }
        c17kb.l.UB(room, c17kb.f4427m, rivalExtraInfo, i2);
        dialogInterface.dismiss();
    }

    public static final void onClick$2(ACListenerS24S0301000_43 aCListenerS24S0301000_43, DialogInterface dialogInterface, int i) {
        C17KB c17kb = (C17KB) aCListenerS24S0301000_43.l0;
        Room room = (Room) aCListenerS24S0301000_43.l1;
        RivalExtraInfo rivalExtraInfo = (RivalExtraInfo) aCListenerS24S0301000_43.l2;
        int i2 = aCListenerS24S0301000_43.i3;
        c17kb.getClass();
        Room currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
        if (!c17kb.h2().f.isEmpty()) {
            User user = c17kb.h2().f.get(0);
            if (currentRoom != null && c17kb.r.getLinkOutManager() != null) {
                c17kb.r.getLinkOutManager().LIZ(new C20990916yO(C17J1.LIZ(), user.getLiveRoomId(), 14, user.getIdStr(), user.getSecUid(), "cancel_for_invite", "", 1));
            }
        }
        c17kb.l.lN(room, c17kb.f4427m, rivalExtraInfo, i2);
        dialogInterface.dismiss();
    }

    public static final void onClick$3(ACListenerS24S0301000_43 aCListenerS24S0301000_43, DialogInterface dialogInterface, int i) {
        C17K9 c17k9 = (C17K9) aCListenerS24S0301000_43.l0;
        Room room = (Room) aCListenerS24S0301000_43.l1;
        RivalExtraInfo rivalExtraInfo = (RivalExtraInfo) aCListenerS24S0301000_43.l2;
        int i2 = aCListenerS24S0301000_43.i3;
        c17k9.getClass();
        Room currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
        Iterator<User> it = c17k9.h2().e.iterator();
        while (it.hasNext()) {
            User next = it.next();
            if (currentRoom != null && c17k9.j.getLinkOutManager() != null) {
                c17k9.j.getLinkOutManager().LIZ(new C20990916yO(C17J1.LIZ(), next.getLiveRoomId(), 14, next.getIdStr(), next.getSecUid(), "cancel_for_apply", "", 0));
            }
        }
        ((C17K4) c17k9.f).UB(room, c17k9.h, rivalExtraInfo, i2);
        dialogInterface.dismiss();
    }

    public static final void onClick$5(ACListenerS24S0301000_43 aCListenerS24S0301000_43, DialogInterface dialogInterface, int i) {
        C17K9 c17k9 = (C17K9) aCListenerS24S0301000_43.l0;
        Room room = (Room) aCListenerS24S0301000_43.l1;
        RivalExtraInfo rivalExtraInfo = (RivalExtraInfo) aCListenerS24S0301000_43.l2;
        int i2 = aCListenerS24S0301000_43.i3;
        c17k9.getClass();
        Room currentRoom = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
        if (!c17k9.h2().f.isEmpty()) {
            User user = c17k9.h2().f.get(0);
            if (currentRoom != null && c17k9.j.getLinkOutManager() != null) {
                c17k9.j.getLinkOutManager().LIZ(new C20990916yO(C17J1.LIZ(), user.getLiveRoomId(), 14, user.getIdStr(), user.getSecUid(), "cancel_for_invite", "", 1));
            }
        }
        ((C17K4) c17k9.f).lN(room, c17k9.h, rivalExtraInfo, i2);
        dialogInterface.dismiss();
    }

    public ACListenerS24S0301000_43(Object obj, Object obj2, Object obj3, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.i3 = i;
    }
}
