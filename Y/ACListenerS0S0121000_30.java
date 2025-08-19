package Y;

import X.C1480860oWv;
import X.C1480890oWy;
import X.C1480900oWz;
import X.InterfaceC945220aaz;
import android.app.Activity;
import android.content.DialogInterface;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.rxbus.RxBus;

/* loaded from: classes25.dex */
public class ACListenerS0S0121000_30 implements DialogInterface.OnClickListener {
    public final int $t;
    public int i3;
    public Object l0;
    public boolean z1;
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
        }
    }

    public ACListenerS0S0121000_30(C1480900oWz c1480900oWz, int i) {
        this.$t = i;
        this.l0 = c1480900oWz;
        this.i3 = -1;
        this.z1 = false;
        this.z2 = false;
    }

    public static final void onClick$0(ACListenerS0S0121000_30 aCListenerS0S0121000_30, DialogInterface dialogInterface, int i) {
        C1480900oWz c1480900oWz = (C1480900oWz) aCListenerS0S0121000_30.l0;
        int i2 = aCListenerS0S0121000_30.i3;
        boolean z = aCListenerS0S0121000_30.z1;
        boolean z2 = aCListenerS0S0121000_30.z2;
        c1480900oWz.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    c1480900oWz.LJIILL();
                    return;
                }
                return;
            }
            RxBus.LIZJ().LIZ(new C1480890oWy());
            c1480900oWz.LJIJJLI = i2;
            InterfaceC945220aaz interfaceC945220aaz = c1480900oWz.LJIILIIL;
            if (interfaceC945220aaz != null) {
                interfaceC945220aaz.onClick(1);
            }
            ((IMiddlewareRoomService) ServiceManager.getService(IRoomService.class)).setIsOnNeedMuteAudioFullPage(true);
            if (z) {
                C1480860oWv.LJIIJ(c1480900oWz.LIZ, c1480900oWz.LIZJ, 40007, c1480900oWz.LIZLLL, c1480900oWz.LIZJ(), C1480900oWz.LJJII, c1480900oWz.LJJI);
                return;
            } else {
                C1480860oWv.LJIIJ(c1480900oWz.LIZ, c1480900oWz.LIZJ, 40004, c1480900oWz.LIZLLL, c1480900oWz.LIZJ(), C1480900oWz.LJJII, c1480900oWz.LJJI);
                return;
            }
        }
        RxBus.LIZJ().LIZ(new C1480890oWy());
        c1480900oWz.LJIJJLI = i2;
        InterfaceC945220aaz interfaceC945220aaz2 = c1480900oWz.LJIILIIL;
        if (interfaceC945220aaz2 != null) {
            interfaceC945220aaz2.onClick(0);
        }
        ((IMiddlewareRoomService) ServiceManager.getService(IRoomService.class)).setIsOnNeedMuteAudioFullPage(true);
        if (z) {
            if (z2) {
                C1480860oWv.LJIILL(c1480900oWz.LIZ, c1480900oWz.LIZJ, 40008, C1480900oWz.LJJII, c1480900oWz.LJJI);
                return;
            } else {
                C1480860oWv.LJIILL(c1480900oWz.LIZ, c1480900oWz.LIZJ, 40006, C1480900oWz.LJJII, c1480900oWz.LJJI);
                return;
            }
        }
        Activity activity = c1480900oWz.LIZ;
        Fragment fragment = c1480900oWz.LIZJ;
        int i3 = C1480900oWz.LJJIFFI;
        C1480860oWv.LJIILIIL(activity, fragment, c1480900oWz.LJJI);
    }

    public static final void onClick$1(ACListenerS0S0121000_30 aCListenerS0S0121000_30, DialogInterface dialogInterface, int i) {
        C1480900oWz c1480900oWz = (C1480900oWz) aCListenerS0S0121000_30.l0;
        int i2 = aCListenerS0S0121000_30.i3;
        boolean z = aCListenerS0S0121000_30.z1;
        boolean z2 = aCListenerS0S0121000_30.z2;
        c1480900oWz.getClass();
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    c1480900oWz.LJIILL();
                    return;
                }
                return;
            }
            RxBus.LIZJ().LIZ(new C1480890oWy());
            c1480900oWz.LJIJJLI = i2;
            InterfaceC945220aaz interfaceC945220aaz = c1480900oWz.LJIILIIL;
            if (interfaceC945220aaz != null) {
                interfaceC945220aaz.onClick(1);
            }
            ((IMiddlewareRoomService) ServiceManager.getService(IRoomService.class)).setIsOnNeedMuteAudioFullPage(true);
            if (new SSettingKey<Boolean>() { // from class: X.0Ons
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                if (z) {
                    C1480860oWv.LJIIJ(c1480900oWz.LIZ, c1480900oWz.LIZJ, 40007, c1480900oWz.LIZLLL, c1480900oWz.LIZJ(), C1480900oWz.LJJII, c1480900oWz.LJJI);
                    return;
                } else {
                    C1480860oWv.LJIIJ(c1480900oWz.LIZ, c1480900oWz.LIZJ, 40004, c1480900oWz.LIZLLL, c1480900oWz.LIZJ(), C1480900oWz.LJJII, c1480900oWz.LJJI);
                    return;
                }
            }
            if (z) {
                C1480860oWv.LJIIIZ(c1480900oWz.LIZ, c1480900oWz.LIZJ, 40007, c1480900oWz.LIZLLL, c1480900oWz.LIZJ(), C1480900oWz.LJJII, c1480900oWz.LJJI);
                return;
            } else {
                C1480860oWv.LJIIIZ(c1480900oWz.LIZ, c1480900oWz.LIZJ, 40004, c1480900oWz.LIZLLL, c1480900oWz.LIZJ(), C1480900oWz.LJJII, c1480900oWz.LJJI);
                return;
            }
        }
        RxBus.LIZJ().LIZ(new C1480890oWy());
        c1480900oWz.LJIJJLI = i2;
        InterfaceC945220aaz interfaceC945220aaz2 = c1480900oWz.LJIILIIL;
        if (interfaceC945220aaz2 != null) {
            interfaceC945220aaz2.onClick(0);
        }
        ((IMiddlewareRoomService) ServiceManager.getService(IRoomService.class)).setIsOnNeedMuteAudioFullPage(true);
        if (z) {
            if (z2) {
                C1480860oWv.LJIILL(c1480900oWz.LIZ, c1480900oWz.LIZJ, 40008, C1480900oWz.LJJII, c1480900oWz.LJJI);
                return;
            } else {
                C1480860oWv.LJIILL(c1480900oWz.LIZ, c1480900oWz.LIZJ, 40006, C1480900oWz.LJJII, c1480900oWz.LJJI);
                return;
            }
        }
        C1480860oWv.LJIIJJI(c1480900oWz.LIZ, c1480900oWz.LIZJ, 40003, C1480900oWz.LJJII, c1480900oWz.LJJI);
    }

    public ACListenerS0S0121000_30(C1480900oWz c1480900oWz, int i, boolean z, boolean z2, int i2) {
        this.$t = i2;
        this.l0 = c1480900oWz;
        this.i3 = i;
        this.z1 = z;
        this.z2 = z2;
    }
}
