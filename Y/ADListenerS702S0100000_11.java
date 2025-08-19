package Y;

import X.C0J0S;
import X.C0J0T;
import X.C483600Ir5;
import android.content.DialogInterface;
import com.bytedance.bdp.app.interactgame.placeholder.InteractFARActivity;
import com.minigame.merge.miniapp.business.goldcoin.GoldCoinServiceImpl;
import com.minigame.merge.miniapp.business.revisit.RevisitServiceImpl;

/* loaded from: classes4.dex */
public class ADListenerS702S0100000_11 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
            case 2:
                onDismiss$2(this, dialogInterface);
                break;
            case 3:
                onDismiss$3(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$0(ADListenerS702S0100000_11 aDListenerS702S0100000_11, DialogInterface dialogInterface) {
        ((GoldCoinServiceImpl) aDListenerS702S0100000_11.l0).isShowingDialog = false;
    }

    public static final void onDismiss$3(ADListenerS702S0100000_11 aDListenerS702S0100000_11, DialogInterface dialogInterface) {
        ((InteractFARActivity) aDListenerS702S0100000_11.l0).finish();
    }

    public ADListenerS702S0100000_11(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$1(ADListenerS702S0100000_11 aDListenerS702S0100000_11, DialogInterface dialogInterface) {
        ((RevisitServiceImpl) aDListenerS702S0100000_11.l0).setShow(false);
    }

    public static final void onDismiss$2(ADListenerS702S0100000_11 aDListenerS702S0100000_11, DialogInterface dialogInterface) {
        C483600Ir5.LIZ(((C0J0S) ((C0J0T) aDListenerS702S0100000_11.l0)).LIZ.b.getAppContext(), "mp_performance_data_close_click");
    }
}
