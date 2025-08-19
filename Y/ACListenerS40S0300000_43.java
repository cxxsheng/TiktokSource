package Y;

import X.C1478810oTc;
import X.C1486800ogV;
import X.C1621630sBy;
import X.C17AI;
import X.C17K5;
import X.C17KD;
import X.C20990216yH;
import X.C20990916yO;
import X.InterfaceC21057017Lp;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.interact.model.AnchorLinkmicUserSettings;
import com.bytedance.android.livesdk.chatroom.interact.model.RivalExtraInfo;
import com.bytedance.android.livesdk.chatroom.ui.BannedTipsDialog;
import com.bytedance.android.livesdk.link.model.IBanUser;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class ACListenerS40S0300000_43 implements View.OnClickListener {
    public final int $t;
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
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS40S0300000_43 aCListenerS40S0300000_43, View view) {
        IBanUser iBanUser = (IBanUser) aCListenerS40S0300000_43.l0;
        Context context = (Context) aCListenerS40S0300000_43.l1;
        BannedTipsDialog bannedTipsDialog = (BannedTipsDialog) aCListenerS40S0300000_43.l2;
        String url = iBanUser.getUrl();
        if (url != null) {
            ((C17AI) C1486800ogV.LIZ(C17AI.class)).py0(context, url, new AObjectS332S0100000_43(context, 227));
            bannedTipsDialog.dismiss();
        }
    }

    public static final void onClick$1(ACListenerS40S0300000_43 aCListenerS40S0300000_43, View view) {
        AnchorLinkmicUserSettings anchorLinkmicUserSettings;
        C17KD c17kd = (C17KD) aCListenerS40S0300000_43.l0;
        Room room = (Room) aCListenerS40S0300000_43.l1;
        RivalExtraInfo rivalExtraInfo = (RivalExtraInfo) aCListenerS40S0300000_43.l2;
        c17kd.getClass();
        if (room.getOwner() != null && c17kd.i != null && room.getLinkMicInfo() == null && rivalExtraInfo != null && (anchorLinkmicUserSettings = rivalExtraInfo.anchorLinkmicUserSettings) != null && anchorLinkmicUserSettings.isTurnOn) {
            if (c17kd.i.getLinkUserCenter().LLILZIL().size() > 1 && !c17kd.h2(room.getOwner()) && !rivalExtraInfo.anchorLinkmicUserSettings.acceptMultiAnchorLink) {
                return;
            }
            if (c17kd.h2(room.getOwner())) {
                C17K5 c17k5 = (C17K5) c17kd.g;
                c17k5.getClass();
                c17k5.u.LIZ(new C20990916yO(c17k5.x.LIZIZ().getValue().LIZ, room.getId(), 17, room.getOwnerUserIdString(), room.getOwner().getSecUid(), "click_item_cancel", "", 0));
                return;
            }
            if (room.getLinkMicInfo() == null && !room.linkMap.containsKey(String.valueOf(17)) && !room.linkMap.containsKey(String.valueOf(7)) && !room.linkMap.containsKey(String.valueOf(8))) {
                if (c17kd.i.getLinkUserCenter().getOnlineUserList().size() == 4) {
                    C1478810oTc.LIZIZ(C1621630sBy.LJI(), C1621630sBy.LJJIII(R.string.__res_0x7f11a5d7));
                    return;
                }
                if (c17kd.i.getLinkUserCenter().LLILZIL().size() < 4) {
                    InterfaceC21057017Lp interfaceC21057017Lp = c17kd.g;
                    int i = c17kd.h;
                    C17K5 c17k52 = (C17K5) interfaceC21057017Lp;
                    Room room2 = c17k52.f4424t;
                    if (room2 == null) {
                        return;
                    }
                    long id = room2.getId();
                    long id2 = room.getId();
                    String toUserId = room.getOwnerUserIdString();
                    String secToUserId = room.getOwner().getSecUid();
                    Intrinsics.checkNotNullParameter(toUserId, "toUserId");
                    Intrinsics.checkNotNullParameter(secToUserId, "secToUserId");
                    c17k52.u.LJFF(new C20990216yH(17, id, id2, i, 0, toUserId, secToUserId, room, "", "", 0L, 0, null, null, "", "", null, 7340032));
                    return;
                }
                C1478810oTc.LIZIZ(C1621630sBy.LJI(), C1621630sBy.LJJIIJ(R.string.__res_0x7f11a611, 4));
                return;
            }
            ALogger.i("media_linkmic", "on click linking anchor");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0178  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$2(Y.ACListenerS40S0300000_43 r8, android.view.View r9) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS40S0300000_43.onClick$2(Y.ACListenerS40S0300000_43, android.view.View):void");
    }

    public ACListenerS40S0300000_43(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }

    public ACListenerS40S0300000_43(C17KD c17kd, Room room, RivalExtraInfo rivalExtraInfo, int i, int i2) {
        this.$t = i2;
        this.l0 = c17kd;
        this.l1 = room;
        this.l2 = rivalExtraInfo;
    }
}
