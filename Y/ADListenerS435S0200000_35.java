package Y;

import X.C1797280wlH;
import X.C1797310wlK;
import android.app.Dialog;
import android.content.DialogInterface;
import com.minigame.merge.miniapp.dialog.BdpDialogFragment;

/* loaded from: classes30.dex */
public class ADListenerS435S0200000_35 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;
    public Object l1;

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

    public static final void onDismiss$0(ADListenerS435S0200000_35 aDListenerS435S0200000_35, DialogInterface dialogInterface) {
        ((C1797280wlH) aDListenerS435S0200000_35.l0).callDismiss(((BdpDialogFragment) aDListenerS435S0200000_35.l1).getDialog());
    }

    public static final void onDismiss$1(ADListenerS435S0200000_35 aDListenerS435S0200000_35, DialogInterface dialogInterface) {
        ((C1797310wlK) aDListenerS435S0200000_35.l0).LIZIZ((Dialog) aDListenerS435S0200000_35.l1);
    }

    public ADListenerS435S0200000_35(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
