package Y;

import X.C04YG;
import X.C1345970l1M;
import X.C1427550n8w;
import X.C1435900nMP;
import X.C1439560nSJ;
import X.C1448580ngr;
import X.C1450390njm;
import X.C1451060nkr;
import X.C1451990nmM;
import X.C1452010nmO;
import X.C1478810oTc;
import X.C1479200oUF;
import X.C1486070ofK;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C658270Pl8;
import X.C936910aNa;
import X.InterfaceC1162304Zu;
import X.InterfaceC1427570n8y;
import android.app.AlertDialog;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.effect.view.EffectLiveBroadcastActivityProxy;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.floatwindow.PermissionUtil;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ARunnableS366S0100000_30 implements Runnable {
    public final int $t;
    public Object l0;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$3(ARunnableS366S0100000_30 aRunnableS366S0100000_30) {
        ((C1452010nmO) aRunnableS366S0100000_30.l0).LJIILIIL();
    }

    public static final void run$4(ARunnableS366S0100000_30 aRunnableS366S0100000_30) {
        ((DialogInterface) aRunnableS366S0100000_30.l0).dismiss();
    }

    public static final void run$10(ARunnableS366S0100000_30 aRunnableS366S0100000_30) {
        C1451990nmM c1451990nmM = (C1451990nmM) aRunnableS366S0100000_30.l0;
        if (c1451990nmM.b.isViewValid() && !c1451990nmM.i) {
            c1451990nmM.LJIIJ();
        }
    }

    public static final void run$5(ARunnableS366S0100000_30 aRunnableS366S0100000_30) {
        C1450390njm c1450390njm = (C1450390njm) aRunnableS366S0100000_30.l0;
        c1450390njm.getClass();
        c1450390njm.onEvent(new LiveEvent(3));
    }

    public static final void run$7(ARunnableS366S0100000_30 aRunnableS366S0100000_30) {
        C1486070ofK c1486070ofK = (C1486070ofK) aRunnableS366S0100000_30.l0;
        if (c1486070ofK.LIZIZ == null) {
            c1486070ofK.LIZIZ = new UserCenter(c1486070ofK.LIZ.user());
        }
    }

    public static final void run$9(ARunnableS366S0100000_30 aRunnableS366S0100000_30) {
        C1427550n8w c1427550n8w = (C1427550n8w) aRunnableS366S0100000_30.l0;
        c1427550n8w.getClass();
        ((InterfaceC1427570n8y) C658270Pl8.LIZ(InterfaceC1427570n8y.class)).Gj1(c1427550n8w.a, c1427550n8w.e);
    }

    public static final void run$0(ARunnableS366S0100000_30 aRunnableS366S0100000_30) {
        C1478810oTc.LIZ(((C1451060nkr) aRunnableS366S0100000_30.l0).c, R.string.__res_0x7f11a3ff);
        HashMap map = new HashMap();
        map.put(PushMessageHelper.ERROR_TYPE, String.valueOf(1));
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_network_error", map, new Object[0]);
    }

    public static final void run$1(ARunnableS366S0100000_30 aRunnableS366S0100000_30) {
        C1478810oTc.LIZ(((C1451060nkr) aRunnableS366S0100000_30.l0).c, R.string.__res_0x7f11a462);
        HashMap map = new HashMap();
        map.put(PushMessageHelper.ERROR_TYPE, String.valueOf(2));
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_network_error", map, new Object[0]);
    }

    public static final void run$8(ARunnableS366S0100000_30 aRunnableS366S0100000_30) {
        C1345970l1M c1345970l1M = (C1345970l1M) aRunnableS366S0100000_30.l0;
        c1345970l1M.LIZ("[notCanDuet]");
        if (c1345970l1M.LJ != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(new AlertDialog.Builder(c1345970l1M.LJ).setTitle(R.string.__res_0x7f110fc1).setMessage(R.string.__res_0x7f110fc0).setNegativeButton(R.string.__res_0x7f110fbf, (DialogInterface.OnClickListener) null));
        }
    }

    public static final void run$2(ARunnableS366S0100000_30 aRunnableS366S0100000_30) throws JSONException {
        String idStr;
        String idStr2;
        C1451060nkr c1451060nkr = (C1451060nkr) aRunnableS366S0100000_30.l0;
        if (PermissionUtil.hasOverlayPermission(c1451060nkr.c)) {
            Room room = c1451060nkr.f;
            if (room != null && (idStr2 = room.getIdStr()) != null) {
                JSONObject jSONObject = new JSONObject();
                BaseMonitor.LJIILJJIL(jSONObject, "room_id", idStr2);
                C936910aNa.LJIIIIZZ("ttlive_anchor_screenshot_track", 203, jSONObject);
            }
            Room room2 = c1451060nkr.f;
            if (room2 != null && (idStr = room2.getIdStr()) != null) {
                JSONObject jSONObject2 = new JSONObject();
                BaseMonitor.LJIILJJIL(jSONObject2, "room_id", idStr);
                LiveTracingMonitor.LJIIIIZZ("ttlive_anchor_gamelive_track", C1448580ngr.LIZ, 203, 0L, jSONObject2);
            }
            LiveDialog.Builder builder = new LiveDialog.Builder(c1451060nkr.c, 0);
            builder.LJI(R.string.__res_0x7f11ac33);
            builder.LIZ.LIZLLL = C1621630sBy.LJJIII(R.string.__res_0x7f11ac30);
            builder.LIZIZ(0, R.string.__res_0x7f11ac32, new ACListenerS554S0100000_30(c1451060nkr, 9));
            builder.LJIIIIZZ(true);
        }
    }

    public static final void run$6(ARunnableS366S0100000_30 aRunnableS366S0100000_30) {
        boolean z;
        C1439560nSJ c1439560nSJ = (C1439560nSJ) aRunnableS366S0100000_30.l0;
        c1439560nSJ.getClass();
        C04YG c04yg = RoomContext.R9;
        DataCenter dataCenter = c1439560nSJ.dataCenter;
        c04yg.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter);
        if (c1439560nSJ.g != null) {
            boolean z2 = true;
            c1439560nSJ.z = true;
            AnchorVideoResolutionManager.LIZ.getClass();
            if (!AnchorVideoResolutionManager.LJII.equals("uhd") && !AnchorVideoResolutionManager.LJII.equals("hd")) {
                z = false;
            } else {
                z = true;
            }
            C1479200oUF c1479200oUF = C1479200oUF.LIZ;
            c1479200oUF.startRecord("proxy_effect_load");
            EffectLiveBroadcastActivityProxy effectLiveBroadcastActivityProxy = c1439560nSJ.g;
            if (!C1435900nMP.LIZ.getValue().LIZIZ() || !z) {
                z2 = false;
            }
            effectLiveBroadcastActivityProxy.LJFF(z2);
            c1479200oUF.LIZ("proxy_effect_load");
        }
        if (roomContextLIZ != null) {
            ((InterfaceC1162304Zu) roomContextLIZ.h7.LIZ(roomContextLIZ, MiddlewareRoomContext.z8[236])).setValue(Boolean.TRUE);
        }
    }

    public ARunnableS366S0100000_30(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
