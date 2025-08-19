package Y;

import X.C19349210gB;
import X.C19349510gE;
import X.InterfaceC19314010aV;
import X.InterfaceC19356210hJ;
import X.InterfaceC19396310nm;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.profile.ui.ProfileSetSchoolFragment;

/* loaded from: classes33.dex */
public class ADListenerS719S0100000_38 implements DialogInterface.OnDismissListener {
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
        }
    }

    public static final void onDismiss$6(ADListenerS719S0100000_38 aDListenerS719S0100000_38, DialogInterface dialogInterface) {
        ((ProfileSetSchoolFragment) aDListenerS719S0100000_38.l0).isShowingAlertDialog = false;
    }

    public ADListenerS719S0100000_38(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$0(ADListenerS719S0100000_38 aDListenerS719S0100000_38, DialogInterface dialogInterface) {
        C19349210gB.LIZ.LIZIZ((C19349510gE) aDListenerS719S0100000_38.l0);
    }

    public static final void onDismiss$1(ADListenerS719S0100000_38 aDListenerS719S0100000_38, DialogInterface dialogInterface) {
        InterfaceC19356210hJ interfaceC19356210hJ = (InterfaceC19356210hJ) aDListenerS719S0100000_38.l0;
        if (interfaceC19356210hJ != null) {
            interfaceC19356210hJ.onDismiss();
        }
    }

    public static final void onDismiss$2(ADListenerS719S0100000_38 aDListenerS719S0100000_38, DialogInterface dialogInterface) {
        InterfaceC19314010aV interfaceC19314010aV = (InterfaceC19314010aV) aDListenerS719S0100000_38.l0;
        if (interfaceC19314010aV != null) {
            interfaceC19314010aV.onDismiss();
        }
    }

    public static final void onDismiss$3(ADListenerS719S0100000_38 aDListenerS719S0100000_38, DialogInterface dialogInterface) {
        InterfaceC19314010aV interfaceC19314010aV = (InterfaceC19314010aV) aDListenerS719S0100000_38.l0;
        if (interfaceC19314010aV != null) {
            interfaceC19314010aV.onDismiss();
        }
    }

    public static final void onDismiss$4(ADListenerS719S0100000_38 aDListenerS719S0100000_38, DialogInterface dialogInterface) {
        InterfaceC19396310nm interfaceC19396310nm = (InterfaceC19396310nm) aDListenerS719S0100000_38.l0;
        if (interfaceC19396310nm != null) {
            interfaceC19396310nm.onDialogDismiss();
        }
    }

    public static final void onDismiss$5(ADListenerS719S0100000_38 aDListenerS719S0100000_38, DialogInterface dialogInterface) {
        C19349210gB.LIZ.LIZIZ((C19349510gE) aDListenerS719S0100000_38.l0);
    }
}
