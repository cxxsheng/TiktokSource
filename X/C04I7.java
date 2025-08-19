package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdk.config.LIVE_WORMHOLE_CONFIG;
import com.bytedance.android.livesdkapi.model.WormholeConfig;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import java.util.HashMap;

/* renamed from: X.04I7, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04I7 implements C04KZ {
    public boolean a;
    public final C1116204Ib b;
    public final C04IW c;
    public final C1116504Ie d;

    @Override // X.C04KZ
    public final void F40() {
        this.a = false;
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.C04KZ
    public final boolean v40() {
        return this.a;
    }

    @Override // X.C04KZ
    public final void wormholeNoStreamCheck() {
        ILivePlayerClient iLivePlayerClient;
        String strLIZ;
        WormholeConfig value = LIVE_WORMHOLE_CONFIG.INSTANCE.getValue();
        if (value.LJIIIZ && this.c.LIZLLL != null) {
            if ((!value.LJIIJJI.isEmpty() && !value.LJIIJJI.contains(this.c.LIZLLL.LJFF.getEnterMerge())) || !this.a || ((InterfaceC275220Ajl) this.b.LIZ(InterfaceC1116404Id.class)).parentPage().getRealAction().getCurrentFragment() == this || (iLivePlayerClient = this.d.LIZLLL) == null) {
                return;
            }
            if (Boolean.TRUE.equals(iLivePlayerClient.getEventHub().getFirstFrame().getValue()) || (strLIZ = C919380ZvJ.LIZ(this.d.LIZLLL)) == null) {
                return;
            }
            switch (strLIZ.hashCode()) {
                case -1824756084:
                    if (!strLIZ.equals("tcp_connect")) {
                        return;
                    }
                    break;
                case -1555008205:
                    if (!strLIZ.equals("first_video_package")) {
                        return;
                    }
                    break;
                case -1341410855:
                    if (!strLIZ.equals("tcp_first_package")) {
                        return;
                    }
                    break;
                case 576053712:
                    if (!strLIZ.equals("player_dns_analysis")) {
                        return;
                    }
                    break;
                default:
                    return;
            }
            if (!value.LJIIL.contains(Integer.valueOf(((IMiddlewareHostApp) ServiceManager.LJIIJ(IHostApp.class)).getTTNetNQEConfigHelper().getEffectiveConnectionType()))) {
                return;
            }
            ((InterfaceC1122804Kp) this.b.LIZ(InterfaceC1122804Kp.class)).Ct().tN(this.b.LJIJ);
            HashMap map = new HashMap();
            RoomSession roomSession = this.c.LIZLLL;
            if (roomSession != null) {
                map.put("enter_from_merge", roomSession.LJFF.getEnterMerge());
                map.put("enter_method", this.c.LIZLLL.LJFF.getEnterMethod());
                map.put("action_type", "draw");
            }
            map.put("type", "inner_wormhole_check");
            C2359291HGy.LIZLLL().sendLog("livesdk_feed_no_distribute", map, new Object[0]);
        }
    }

    public C04I7(C1116204Ib c1116204Ib) {
        this.b = c1116204Ib;
        this.c = C04IU.LIZJ(c1116204Ib);
        this.d = C04IU.LJFF(c1116204Ib);
    }

    @Override // X.C04KZ
    public final void enterWormhole(boolean z) {
        if (C07NN.LIZLLL(this.b.LJIIZILJ).LIZJ().LJIJJ(this.b.LIZLLL) || this.a) {
            return;
        }
        this.a = true;
        if (z && this.c.LIZLLL != null) {
            C04OU.LIZ("setIsPrePlay true");
            this.c.LIZLLL.LJJJJJL = true;
        }
        ((C04JH) this.b.LIZ(C04JH.class)).prePullStream(false, "inner_wormhole");
    }
}
