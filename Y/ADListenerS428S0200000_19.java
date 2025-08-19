package Y;

import X.C797890VBo;
import X.C856600XcF;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.login.authorize.AuthorizeActivity;
import com.ss.android.ugc.aweme.account.business.ui.AccountPrivacyView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes13.dex */
public class ADListenerS428S0200000_19 implements DialogInterface.OnDismissListener {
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
            case 2:
                onDismiss$2(this, dialogInterface);
                break;
            case 3:
                onDismiss$3(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$0(ADListenerS428S0200000_19 aDListenerS428S0200000_19, DialogInterface dialogInterface) {
        ((AuthorizeActivity) aDListenerS428S0200000_19.l1).Y3(0, (Intent) aDListenerS428S0200000_19.l0);
    }

    public static final void onDismiss$2(ADListenerS428S0200000_19 aDListenerS428S0200000_19, DialogInterface dialogInterface) {
        ((Function0) aDListenerS428S0200000_19.l0).invoke();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener((Dialog) aDListenerS428S0200000_19.l1, null);
    }

    public static final void onDismiss$3(ADListenerS428S0200000_19 aDListenerS428S0200000_19, DialogInterface dialogInterface) {
        ((C856600XcF) aDListenerS428S0200000_19.l0).LIZIZ();
        Function0 function0 = (Function0) aDListenerS428S0200000_19.l1;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onDismiss$1(ADListenerS428S0200000_19 aDListenerS428S0200000_19, DialogInterface dialogInterface) {
        BaseAccountLoginFragment baseAccountLoginFragment;
        DuxAccountActionButton duxAccountActionButtonGW;
        boolean zBooleanValue;
        BaseAccountFlowFragment baseAccountFlowFragment = ((AccountPrivacyView) aDListenerS428S0200000_19.l0).c;
        if ((baseAccountFlowFragment instanceof BaseAccountLoginFragment) && (baseAccountLoginFragment = (BaseAccountLoginFragment) baseAccountFlowFragment) != null && (duxAccountActionButtonGW = baseAccountLoginFragment.gW()) != null) {
            Boolean bool = (Boolean) aDListenerS428S0200000_19.l1;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = true;
            }
            duxAccountActionButtonGW.setEnabled(zBooleanValue);
        }
        BaseAccountFlowFragment baseAccountFlowFragment2 = ((AccountPrivacyView) aDListenerS428S0200000_19.l0).c;
        if (baseAccountFlowFragment2 != null && baseAccountFlowFragment2.isAdded()) {
            C797890VBo.LIZ(baseAccountFlowFragment2).b.setValue(Boolean.FALSE);
        }
        Function1<Boolean, Unit> onDialogDismissListener = ((AccountPrivacyView) aDListenerS428S0200000_19.l0).getOnDialogDismissListener();
        if (onDialogDismissListener != null) {
            onDialogDismissListener.invoke(Boolean.valueOf(((AccountPrivacyView) aDListenerS428S0200000_19.l0).getCheckable().isChecked()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ADListenerS428S0200000_19(Object obj, C856600XcF c856600XcF, Function0<Unit> function0) {
        this.$t = function0;
        this.l0 = obj;
        this.l1 = c856600XcF;
    }
}
