package Y;

import X.AbstractC21162617kz;
import X.C07E4;
import X.C1456640ntr;
import X.C1478810oTc;
import X.C1621630sBy;
import X.C17J1;
import X.C17K4;
import X.C17K9;
import X.C21161917ks;
import X.C21162217kv;
import X.C2359291HGy;
import X.InterfaceC1456630ntq;
import android.view.View;
import com.bytedance.android.live.recharge.platform.business.viewholder.RechargeItem;
import com.bytedance.android.livesdk.chatroom.interact.model.AnchorLinkmicUserSettings;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkerInfo;
import com.bytedance.android.livesdk.chatroom.interact.model.RivalExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes39.dex */
public class ACListenerS14S0301000_43 implements View.OnClickListener {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static final void onClick$1(ACListenerS14S0301000_43 aCListenerS14S0301000_43, View view) {
        RechargeItem rechargeItem = (RechargeItem) aCListenerS14S0301000_43.l0;
        C21162217kv c21162217kv = (C21162217kv) aCListenerS14S0301000_43.l1;
        AbstractC21162617kz<?> abstractC21162617kz = (AbstractC21162617kz) aCListenerS14S0301000_43.l2;
        int i = aCListenerS14S0301000_43.i3;
        if (rechargeItem instanceof RechargeItem.CustomItem) {
            c21162217kv.c.m8(rechargeItem);
        } else {
            if (!(rechargeItem instanceof C21161917ks) || abstractC21162617kz.itemView.isSelected()) {
                return;
            }
            c21162217kv.LJJ(abstractC21162617kz, false, i);
        }
    }

    public static final void onClick$0(ACListenerS14S0301000_43 aCListenerS14S0301000_43, View view) {
        AnchorLinkmicUserSettings anchorLinkmicUserSettings;
        LinkerInfo linkerInfo;
        C17K9 c17k9 = (C17K9) aCListenerS14S0301000_43.l0;
        Room room = (Room) aCListenerS14S0301000_43.l1;
        RivalExtraInfo rivalExtraInfo = (RivalExtraInfo) aCListenerS14S0301000_43.l2;
        int i = aCListenerS14S0301000_43.i3;
        c17k9.getClass();
        if (room.getOwner() != null) {
            InterfaceC1456630ntq.f2.getClass();
            if (C1456640ntr.LIZ() != null && room.getLinkMicInfo() == null && rivalExtraInfo != null && (anchorLinkmicUserSettings = rivalExtraInfo.anchorLinkmicUserSettings) != null && anchorLinkmicUserSettings.isTurnOn) {
                if (room.linkMap.containsKey(String.valueOf(14)) && (linkerInfo = rivalExtraInfo.linkerInfo) != null && linkerInfo.linkedUserInfos.size() < 2) {
                    if (c17k9.i2(room.getOwner())) {
                        ((C17K4) c17k9.f).gk(room, 1);
                        return;
                    }
                    if (room.linkMap.get(String.valueOf(14)).longValue() == C17J1.LIZ()) {
                        return;
                    }
                    if (!c17k9.h2().e.isEmpty()) {
                        C07E4 c07e4 = new C07E4(c17k9.i);
                        c07e4.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11912f);
                        c07e4.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11912d);
                        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118ee5);
                        c07e4.LIZLLL = new ACListenerS210S0000000_43(2);
                        c07e4.LJ = strLJJIII;
                        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f118ee6);
                        c07e4.LJFF = new ACListenerS24S0301000_43(c17k9, room, rivalExtraInfo, i, 3);
                        c07e4.LJI = strLJJIII2;
                        c07e4.LIZ();
                    } else if (!((CopyOnWriteArrayList) c17k9.h2().c).isEmpty() && c17k9.h2().f.isEmpty()) {
                        C07E4 c07e42 = new C07E4(c17k9.i);
                        c07e42.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11912f);
                        c07e42.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11912e);
                        String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f118ee5);
                        c07e42.LIZLLL = new ACListenerS210S0000000_43(3);
                        c07e42.LJ = strLJJIII3;
                        String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f118ee6);
                        c07e42.LJFF = new ACListenerS24S0301000_43(c17k9, room, rivalExtraInfo, i, 4);
                        c07e42.LJI = strLJJIII4;
                        c07e42.LIZ();
                    } else if (c17k9.h2().f.isEmpty()) {
                        ((C17K4) c17k9.f).UB(room, c17k9.h, rivalExtraInfo, i);
                    } else {
                        C1478810oTc.LIZIZ(C1621630sBy.LJI(), C1621630sBy.LJJIII(R.string.__res_0x7f11912c));
                    }
                    HashMap map = new HashMap();
                    map.put("anchor_connect_status", String.valueOf(rivalExtraInfo.linkerInfo.linkedUserInfos.size()));
                    C2359291HGy.LIZLLL().sendLog("livesdk_apply_icon_click", map, Room.class);
                    return;
                }
                if (c17k9.j2(room.getOwner())) {
                    ((C17K4) c17k9.f).gk(room, 0);
                    return;
                }
                if (!c17k9.h2().f.isEmpty()) {
                    C07E4 c07e43 = new C07E4(c17k9.i);
                    c07e43.LIZIZ = C1621630sBy.LJJIII(R.string.__res_0x7f119132);
                    c07e43.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f119131);
                    String strLJJIII5 = C1621630sBy.LJJIII(R.string.__res_0x7f118ee5);
                    c07e43.LIZLLL = new ACListenerS210S0000000_43(4);
                    c07e43.LJ = strLJJIII5;
                    String strLJJIII6 = C1621630sBy.LJJIII(R.string.__res_0x7f118ee6);
                    c07e43.LJFF = new ACListenerS24S0301000_43(c17k9, room, rivalExtraInfo, i, 5);
                    c07e43.LJI = strLJJIII6;
                    c07e43.LIZ();
                    return;
                }
                if (((CopyOnWriteArrayList) c17k9.h2().c).size() == 2) {
                    C1478810oTc.LIZIZ(C1621630sBy.LJI(), C1621630sBy.LJJIII(R.string.__res_0x7f119136));
                } else if (c17k9.h2().LLILZIL().size() < 2) {
                    c17k9.g.get("data_room", (String) new Room());
                    ((C17K4) c17k9.f).lN(room, c17k9.h, rivalExtraInfo, i);
                } else {
                    C1478810oTc.LIZIZ(C1621630sBy.LJI(), C1621630sBy.LJJIII(R.string.__res_0x7f119142));
                }
            }
        }
    }

    public ACListenerS14S0301000_43(Object obj, Object obj2, Object obj3, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.i3 = i;
    }
}
