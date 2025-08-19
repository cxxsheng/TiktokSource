package Y;

import X.C1IXB;
import X.C1IXC;
import X.RunnableC2388761IWh;
import X.RunnableC2388771IWi;
import X.RunnableC2388801IWl;
import X.RunnableC2388811IWm;
import X.RunnableC2388901IWv;
import X.RunnableC2388911IWw;
import android.content.DialogInterface;

/* loaded from: classes50.dex */
public class ADListenerS730S0100000_53 implements DialogInterface.OnDismissListener {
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
            case 4:
                onDismiss$4(this, dialogInterface);
                break;
            case 5:
                onDismiss$5(this, dialogInterface);
                break;
            case 6:
                onDismiss$6(this, dialogInterface);
                break;
            case 7:
                onDismiss$7(this, dialogInterface);
                break;
        }
    }

    public ADListenerS730S0100000_53(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$0(ADListenerS730S0100000_53 aDListenerS730S0100000_53, DialogInterface dialogInterface) {
        ((RunnableC2388761IWh) aDListenerS730S0100000_53.l0).c.onDismiss();
    }

    public static final void onDismiss$1(ADListenerS730S0100000_53 aDListenerS730S0100000_53, DialogInterface dialogInterface) {
        ((RunnableC2388801IWl) aDListenerS730S0100000_53.l0).c.onDismiss();
    }

    public static final void onDismiss$2(ADListenerS730S0100000_53 aDListenerS730S0100000_53, DialogInterface dialogInterface) {
        ((RunnableC2388901IWv) aDListenerS730S0100000_53.l0).c.onCancel();
    }

    public static final void onDismiss$3(ADListenerS730S0100000_53 aDListenerS730S0100000_53, DialogInterface dialogInterface) {
        ((C1IXB) aDListenerS730S0100000_53.l0).e.onCancel();
    }

    public static final void onDismiss$4(ADListenerS730S0100000_53 aDListenerS730S0100000_53, DialogInterface dialogInterface) {
        ((RunnableC2388771IWi) aDListenerS730S0100000_53.l0).c.onDismiss();
    }

    public static final void onDismiss$5(ADListenerS730S0100000_53 aDListenerS730S0100000_53, DialogInterface dialogInterface) {
        ((RunnableC2388811IWm) aDListenerS730S0100000_53.l0).c.onDismiss();
    }

    public static final void onDismiss$6(ADListenerS730S0100000_53 aDListenerS730S0100000_53, DialogInterface dialogInterface) {
        ((RunnableC2388911IWw) aDListenerS730S0100000_53.l0).c.onCancel();
    }

    public static final void onDismiss$7(ADListenerS730S0100000_53 aDListenerS730S0100000_53, DialogInterface dialogInterface) {
        ((C1IXC) aDListenerS730S0100000_53.l0).e.onCancel();
    }
}
