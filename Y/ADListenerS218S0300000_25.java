package Y;

import X.C856600XcF;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketDialogTask;
import com.ss.android.ugc.aweme.goldbooster.popup.LostUserBigRedPacketDialogTask;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.manager.RedPacketLandingManager;

/* loaded from: classes19.dex */
public class ADListenerS218S0300000_25 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$0(ADListenerS218S0300000_25 aDListenerS218S0300000_25, DialogInterface dialogInterface) {
        RedPacketLandingManager redPacketLandingManager = RedPacketLandingManager.LIZ;
        if (!RedPacketLandingManager.LJ((Integer) aDListenerS218S0300000_25.l0, "feed", ((BigRedPacketDialogTask) aDListenerS218S0300000_25.l1).d)) {
            ((C856600XcF) aDListenerS218S0300000_25.l2).LIZIZ();
        }
    }

    public static final void onDismiss$1(ADListenerS218S0300000_25 aDListenerS218S0300000_25, DialogInterface dialogInterface) {
        RedPacketLandingManager redPacketLandingManager = RedPacketLandingManager.LIZ;
        if (!RedPacketLandingManager.LJ((Integer) aDListenerS218S0300000_25.l0, "lost_user", ((LostUserBigRedPacketDialogTask) aDListenerS218S0300000_25.l1).b)) {
            ((C856600XcF) aDListenerS218S0300000_25.l2).LIZIZ();
        }
    }

    public ADListenerS218S0300000_25(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
