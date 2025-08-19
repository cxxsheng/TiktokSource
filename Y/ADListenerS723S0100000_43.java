package Y;

import X.C20955016sb;
import X.C21151017j7;
import X.InterfaceC20863716ds;
import X.InterfaceC21151817jF;
import X.ViewOnClickListenerC21159917kY;
import android.app.Dialog;
import android.content.DialogInterface;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.recharge.RechargeSecurityConfirmDialogFragment;
import com.bytedance.android.live.revlink.impl.pk.linkout.PkAnchorControlService;
import com.bytedance.android.livesdk.gift.platform.core.preview.view.UgcGiftSaleDialog;
import com.bytedance.android.livesdk.gift.platform.core.preview.viewmodel.UgcGiftDialogViewModel;
import com.bytedance.android.livesdk.interactivity.medialink.widget.MediaLinkControlWidget;
import com.bytedance.android.livesdk.wgamex.gameinvite.WGameInviteControlWidget;
import kotlin.Unit;

/* loaded from: classes39.dex */
public class ADListenerS723S0100000_43 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;

    public static final void onDismiss$9(ADListenerS723S0100000_43 aDListenerS723S0100000_43, DialogInterface dialogInterface) {
        RechargeSecurityConfirmDialogFragment.onViewCreated$lambda$1((RechargeSecurityConfirmDialogFragment) aDListenerS723S0100000_43.l0, dialogInterface);
    }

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
            case 8:
                onDismiss$8(this, dialogInterface);
                break;
            case 9:
                onDismiss$9(this, dialogInterface);
                break;
            case 10:
                onDismiss$10(this, dialogInterface);
                break;
            case 11:
                onDismiss$11(this, dialogInterface);
                break;
            case 12:
                onDismiss$12(this, dialogInterface);
                break;
            case 13:
                onDismiss$13(this, dialogInterface);
                break;
            case 14:
                onDismiss$14(this, dialogInterface);
                break;
            case 15:
                onDismiss$15(this, dialogInterface);
                break;
            case 16:
                onDismiss$16(this, dialogInterface);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onDismiss$17(this, dialogInterface);
                break;
            case 18:
                onDismiss$18(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$1(ADListenerS723S0100000_43 aDListenerS723S0100000_43, DialogInterface dialogInterface) {
        ((MediaLinkControlWidget) aDListenerS723S0100000_43.l0).n = null;
    }

    public static final void onDismiss$11(ADListenerS723S0100000_43 aDListenerS723S0100000_43, DialogInterface dialogInterface) {
        ((InterfaceC20863716ds) aDListenerS723S0100000_43.l0).onDismiss();
    }

    public static final void onDismiss$12(ADListenerS723S0100000_43 aDListenerS723S0100000_43, DialogInterface dialogInterface) {
        ((InterfaceC20863716ds) aDListenerS723S0100000_43.l0).onDismiss();
    }

    public static final void onDismiss$17(ADListenerS723S0100000_43 aDListenerS723S0100000_43, DialogInterface dialogInterface) {
        ((InterfaceC20863716ds) aDListenerS723S0100000_43.l0).onDismiss();
    }

    public static final void onDismiss$18(ADListenerS723S0100000_43 aDListenerS723S0100000_43, DialogInterface dialogInterface) {
        ((InterfaceC20863716ds) aDListenerS723S0100000_43.l0).onDismiss();
    }

    public static final void onDismiss$3(ADListenerS723S0100000_43 aDListenerS723S0100000_43, DialogInterface dialogInterface) {
        ((WGameInviteControlWidget) aDListenerS723S0100000_43.l0).d = null;
    }

    public static final void onDismiss$5(ADListenerS723S0100000_43 aDListenerS723S0100000_43, DialogInterface dialogInterface) {
        ((PkAnchorControlService) aDListenerS723S0100000_43.l0).e = null;
    }

    public static final void onDismiss$6(ADListenerS723S0100000_43 aDListenerS723S0100000_43, DialogInterface dialogInterface) {
        ((C20955016sb) aDListenerS723S0100000_43.l0).c = null;
    }

    public static final void onDismiss$7(ADListenerS723S0100000_43 aDListenerS723S0100000_43, DialogInterface dialogInterface) {
        ((C21151017j7) aDListenerS723S0100000_43.l0).LIZ = null;
    }

    public ADListenerS723S0100000_43(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$0(ADListenerS723S0100000_43 aDListenerS723S0100000_43, DialogInterface dialogInterface) {
        UgcGiftDialogViewModel ugcGiftDialogViewModel = ((UgcGiftSaleDialog) aDListenerS723S0100000_43.l0).viewModel;
        if (ugcGiftDialogViewModel != null) {
            ugcGiftDialogViewModel.LIZIZ();
        }
    }

    public static final void onDismiss$10(ADListenerS723S0100000_43 aDListenerS723S0100000_43, DialogInterface dialogInterface) {
        InterfaceC21151817jF interfaceC21151817jF = (InterfaceC21151817jF) aDListenerS723S0100000_43.l0;
        if (interfaceC21151817jF != null) {
            interfaceC21151817jF.LIZ();
        }
    }

    public static final void onDismiss$13(ADListenerS723S0100000_43 aDListenerS723S0100000_43, DialogInterface dialogInterface) {
        InterfaceC20863716ds interfaceC20863716ds = (InterfaceC20863716ds) aDListenerS723S0100000_43.l0;
        if (interfaceC20863716ds != null) {
            interfaceC20863716ds.onDismiss();
        }
    }

    public static final void onDismiss$14(ADListenerS723S0100000_43 aDListenerS723S0100000_43, DialogInterface dialogInterface) {
        InterfaceC20863716ds interfaceC20863716ds = (InterfaceC20863716ds) aDListenerS723S0100000_43.l0;
        if (interfaceC20863716ds != null) {
            interfaceC20863716ds.onDismiss();
        }
    }

    public static final void onDismiss$15(ADListenerS723S0100000_43 aDListenerS723S0100000_43, DialogInterface dialogInterface) {
        InterfaceC20863716ds interfaceC20863716ds = (InterfaceC20863716ds) aDListenerS723S0100000_43.l0;
        if (interfaceC20863716ds != null) {
            interfaceC20863716ds.onDismiss();
        }
    }

    public static final void onDismiss$16(ADListenerS723S0100000_43 aDListenerS723S0100000_43, DialogInterface dialogInterface) {
        InterfaceC20863716ds interfaceC20863716ds = (InterfaceC20863716ds) aDListenerS723S0100000_43.l0;
        if (interfaceC20863716ds != null) {
            interfaceC20863716ds.onDismiss();
        }
    }

    public static final void onDismiss$2(ADListenerS723S0100000_43 aDListenerS723S0100000_43, DialogInterface dialogInterface) {
        Dialog dialog = super/*androidx.fragment.app.DialogFragment*/.getDialog();
        if (dialog != null) {
            dialog.cancel();
        }
    }

    public static final void onDismiss$4(ADListenerS723S0100000_43 aDListenerS723S0100000_43, DialogInterface dialogInterface) {
        WGameInviteControlWidget wGameInviteControlWidget = (WGameInviteControlWidget) aDListenerS723S0100000_43.l0;
        wGameInviteControlWidget.e = null;
        wGameInviteControlWidget.Jg().Yk1().setValue(0);
        ((WGameInviteControlWidget) aDListenerS723S0100000_43.l0).reset();
    }

    public static final void onDismiss$8(ADListenerS723S0100000_43 aDListenerS723S0100000_43, DialogInterface dialogInterface) {
        ViewOnClickListenerC21159917kY viewOnClickListenerC21159917kY = (ViewOnClickListenerC21159917kY) aDListenerS723S0100000_43.l0;
        viewOnClickListenerC21159917kY.a.g.onNext(Boolean.FALSE);
        viewOnClickListenerC21159917kY.a.h.onNext(Unit.INSTANCE);
    }
}
