package Y;

import X.C1214360hb5;
import X.InterfaceC1214530hbM;
import X.InterfaceC1221530hme;
import android.content.DialogInterface;
import com.bytedance.feelgood.ADFeelgoodDialog;

/* loaded from: classes20.dex */
public class ADListenerS219S0300000_26 implements DialogInterface.OnDismissListener {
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

    public static final void onDismiss$0(ADListenerS219S0300000_26 aDListenerS219S0300000_26, DialogInterface dialogInterface) {
        ADFeelgoodDialog aDFeelgoodDialog = (ADFeelgoodDialog) dialogInterface;
        aDFeelgoodDialog.emptyWebView();
        InterfaceC1214530hbM interfaceC1214530hbM = (InterfaceC1214530hbM) aDListenerS219S0300000_26.l0;
        if (interfaceC1214530hbM != null) {
            interfaceC1214530hbM.LIZLLL(aDFeelgoodDialog.getSurveyResult());
        }
        ((C1214360hb5) aDListenerS219S0300000_26.l2).LJI = false;
    }

    public static final void onDismiss$1(ADListenerS219S0300000_26 aDListenerS219S0300000_26, DialogInterface dialogInterface) {
        ADFeelgoodDialog aDFeelgoodDialog = (ADFeelgoodDialog) dialogInterface;
        if (aDFeelgoodDialog != null) {
            aDFeelgoodDialog.emptyWebView();
        }
        InterfaceC1221530hme interfaceC1221530hme = (InterfaceC1221530hme) aDListenerS219S0300000_26.l0;
        if (interfaceC1221530hme != null) {
            aDFeelgoodDialog.getSurveyResult();
            interfaceC1221530hme.LIZLLL();
        }
        ((C1214360hb5) aDListenerS219S0300000_26.l2).LJI = false;
    }

    public ADListenerS219S0300000_26(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l2 = obj;
        this.l0 = obj2;
        this.l1 = obj3;
    }
}
