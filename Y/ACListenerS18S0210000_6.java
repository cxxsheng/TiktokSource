package Y;

import X.C04YE;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C304780BqL;
import android.content.DialogInterface;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.liveinteract.interact.audience.InteractAudienceGuestWidget;
import com.bytedance.android.live.liveinteract.plantform.core.GuestLinkManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.HashMap;

/* loaded from: classes52.dex */
public class ACListenerS18S0210000_6 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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
        }
    }

    public static final void onClick$2(ACListenerS18S0210000_6 aCListenerS18S0210000_6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        GuestLinkManager guestLinkManagerFh = ((InteractAudienceGuestWidget) aCListenerS18S0210000_6.l0).Fh();
        if (guestLinkManagerFh != null) {
            guestLinkManagerFh.LIZIZ((C04YE) aCListenerS18S0210000_6.l1, aCListenerS18S0210000_6.z2, "cancel_application");
        }
    }

    public static final void onClick$0(ACListenerS18S0210000_6 aCListenerS18S0210000_6, DialogInterface dialogInterface, int i) {
        String str;
        C304780BqL c304780BqL = (C304780BqL) aCListenerS18S0210000_6.l0;
        boolean z = aCListenerS18S0210000_6.z2;
        HashMap<String, String> map = (HashMap) aCListenerS18S0210000_6.l1;
        c304780BqL.getClass();
        HashMap map2 = new HashMap();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map2.put("is_paidlive", str);
        map2.put("click_type", "exit");
        C2359291HGy.LIZLLL().sendLog("livesdk_paidlive_short_live_time_popup_click", map2, C274780Aj3.class, Room.class);
        NewBroadcastMonitor.LJIIJJI(NewBroadcastMonitor.SERVICE.SERVICE_ON_NORMAL_CLOSE_ROOM_DIALOG_CONFIRM, "showPaidCloseRoomDialog");
        c304780BqL.c.I8(map);
        dialogInterface.dismiss();
    }

    public static final void onClick$1(ACListenerS18S0210000_6 aCListenerS18S0210000_6, DialogInterface dialogInterface, int i) {
        String str;
        C304780BqL c304780BqL = (C304780BqL) aCListenerS18S0210000_6.l0;
        boolean z = aCListenerS18S0210000_6.z2;
        HashMap<String, String> map = (HashMap) aCListenerS18S0210000_6.l1;
        c304780BqL.getClass();
        HashMap map2 = new HashMap();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map2.put("is_paidlive", str);
        map2.put("click_type", "cancel");
        C2359291HGy.LIZLLL().sendLog("livesdk_paidlive_short_live_time_popup_click", map2, C274780Aj3.class, Room.class);
        c304780BqL.c.pp(map);
        dialogInterface.dismiss();
    }

    public ACListenerS18S0210000_6(Object obj, boolean z, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z2 = z;
        this.l1 = obj2;
    }
}
