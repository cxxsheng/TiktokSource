package Y;

import X.C0GKK;
import X.C1677660teL;
import X.C2238431CcY;
import X.C2238621Ccr;
import X.C2256171DCi;
import X.InterfaceC20521715Bs;
import X.InterfaceC2251061Cwv;
import android.app.Dialog;
import android.content.DialogInterface;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.base.widget.bottomsheet.core.BottomSheetPanelDialog;
import com.ss.android.ugc.aweme.feed.recommend.manager.FansRecommendVisibilityGuideManager;
import com.ss.android.ugc.aweme.forward.editdialog.QuickShareDialog;
import com.ss.android.ugc.aweme.forward.editdialog.quick.common.DialogState;
import com.ss.android.ugc.aweme.invite.dialog.FamiliarInviteDialog;
import com.ss.android.ugc.aweme.invite.model.InvitePanelConfig;
import com.ss.android.ugc.aweme.privatestatussetting.privacysettingdialog.PrivacySettingDialogHolderFragment;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public class ADListenerS727S0100000_48 implements DialogInterface.OnDismissListener {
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
            case 8:
                onDismiss$8(this, dialogInterface);
                break;
            case 9:
                onDismiss$9(this, dialogInterface);
                break;
            case 10:
                onDismiss$10(this, dialogInterface);
                break;
        }
    }

    public ADListenerS727S0100000_48(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$0(ADListenerS727S0100000_48 aDListenerS727S0100000_48, DialogInterface dialogInterface) {
        DialogFragment dialogFragment = (DialogFragment) aDListenerS727S0100000_48.l0;
        Dialog dialog = dialogFragment.mDialog;
        if (dialog != null) {
            dialogFragment.onDismiss(dialog);
        }
    }

    public static final void onDismiss$10(ADListenerS727S0100000_48 aDListenerS727S0100000_48, DialogInterface dialogInterface) {
        DialogInterface.OnDismissListener onDismissListener = ((C0GKK) aDListenerS727S0100000_48.l0).LIZ.LJIJJ;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    public static final void onDismiss$3(ADListenerS727S0100000_48 aDListenerS727S0100000_48, DialogInterface dialogInterface) {
        Iterator<T> it = ((BottomSheetPanelDialog) aDListenerS727S0100000_48.l0).onDismissListenerList.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
    }

    public static final void onDismiss$4(ADListenerS727S0100000_48 aDListenerS727S0100000_48, DialogInterface dialogInterface) {
        Function0 function0 = (Function0) aDListenerS727S0100000_48.l0;
        if (function0 != null) {
            function0.invoke();
        }
        if (!FansRecommendVisibilityGuideManager.LIZLLL) {
            FansRecommendVisibilityGuideManager.LIZ.getClass();
            FansRecommendVisibilityGuideManager.LIZLLL("close");
        }
        FansRecommendVisibilityGuideManager.LIZLLL = false;
    }

    public static final void onDismiss$6(ADListenerS727S0100000_48 aDListenerS727S0100000_48, DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = ((C2238621Ccr) aDListenerS727S0100000_48.l0).c.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
    }

    public static final void onDismiss$8(ADListenerS727S0100000_48 aDListenerS727S0100000_48, DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = ((com.ss.android.ugc.aweme.live.soloktv.bottomsheet.BottomSheetPanelDialog) aDListenerS727S0100000_48.l0).onDismissListenerList.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
    }

    public static final void onDismiss$9(ADListenerS727S0100000_48 aDListenerS727S0100000_48, DialogInterface dialogInterface) {
        PrivacySettingDialogHolderFragment privacySettingDialogHolderFragment = (PrivacySettingDialogHolderFragment) aDListenerS727S0100000_48.l0;
        if (privacySettingDialogHolderFragment.h == null) {
            privacySettingDialogHolderFragment.getClass();
            ((PrivacySettingDialogHolderFragment) aDListenerS727S0100000_48.l0).removeFragment();
        }
    }

    public static final void onDismiss$1(ADListenerS727S0100000_48 aDListenerS727S0100000_48, DialogInterface dialogInterface) {
        boolean zBooleanValue;
        C2256171DCi c2256171DCi = (C2256171DCi) aDListenerS727S0100000_48.l0;
        Function1<? super Boolean, Unit> function1 = c2256171DCi.LIZLLL;
        if (function1 != null) {
            Boolean bool = c2256171DCi.LIZ;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            function1.invoke(Boolean.valueOf(zBooleanValue));
        }
        C2256171DCi c2256171DCi2 = (C2256171DCi) aDListenerS727S0100000_48.l0;
        Function1<? super String, Unit> function12 = c2256171DCi2.LIZJ;
        if (function12 != null) {
            String str = c2256171DCi2.LIZIZ;
            if (str == null) {
                str = "other";
            }
            function12.invoke(str);
        }
    }

    public static final void onDismiss$2(ADListenerS727S0100000_48 aDListenerS727S0100000_48, DialogInterface dialogInterface) {
        boolean zBooleanValue;
        C2256171DCi c2256171DCi = (C2256171DCi) aDListenerS727S0100000_48.l0;
        Function1<? super Boolean, Unit> function1 = c2256171DCi.LIZLLL;
        if (function1 != null) {
            Boolean bool = c2256171DCi.LIZ;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            function1.invoke(Boolean.valueOf(zBooleanValue));
        }
        C2256171DCi c2256171DCi2 = (C2256171DCi) aDListenerS727S0100000_48.l0;
        Function1<? super String, Unit> function12 = c2256171DCi2.LIZJ;
        if (function12 != null) {
            String str = c2256171DCi2.LIZIZ;
            if (str == null) {
                str = "other";
            }
            function12.invoke(str);
        }
    }

    public static final void onDismiss$5(ADListenerS727S0100000_48 aDListenerS727S0100000_48, DialogInterface dialogInterface) {
        MutableLiveData<DialogState> mutableLiveData;
        C2238431CcY vm = ((QuickShareDialog) aDListenerS727S0100000_48.l0).getVM();
        if (vm != null && (mutableLiveData = vm.a) != null) {
            mutableLiveData.postValue(DialogState.HIDE);
        }
        ((QuickShareDialog) aDListenerS727S0100000_48.l0).unMountFakeFragment();
        QuickShareDialog quickShareDialog = (QuickShareDialog) aDListenerS727S0100000_48.l0;
        DialogInterface.OnDismissListener onDismissListener = quickShareDialog.outerOnDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(quickShareDialog);
        }
        C1677660teL.LIZ("qsd", "onDismiss");
    }

    public static final void onDismiss$7(ADListenerS727S0100000_48 aDListenerS727S0100000_48, DialogInterface dialogInterface) {
        InterfaceC20521715Bs interfaceC20521715Bs;
        InterfaceC2251061Cwv interfaceC2251061Cwv;
        InvitePanelConfig invitePanelConfig = ((FamiliarInviteDialog) aDListenerS727S0100000_48.l0).config;
        if (invitePanelConfig != null && (interfaceC2251061Cwv = invitePanelConfig.LJIILLIIL) != null) {
            interfaceC2251061Cwv.onDismiss();
        }
        InvitePanelConfig invitePanelConfig2 = ((FamiliarInviteDialog) aDListenerS727S0100000_48.l0).config;
        if (invitePanelConfig2 != null && (interfaceC20521715Bs = invitePanelConfig2.LJIIZILJ) != null) {
            interfaceC20521715Bs.onDismiss();
        }
        ((FamiliarInviteDialog) aDListenerS727S0100000_48.l0).release();
    }
}
