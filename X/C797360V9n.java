package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog;
import com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment;
import com.ss.android.ugc.aweme.account.business.trusted.dialog.TrustedEnvLoginPadDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V9n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C797360V9n extends BaseAccountFlowDialogFragment<TrustedEnvLoginPadDialog> {
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean PV() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "TrustedEnvLoginPadDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/trusted/dialog/TrustedEnvLoginPadDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TrustedEnvLoginPadDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getSuggestMethod() {
        return "trustdevice_one_click";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.TRUSTED_ENV_LOGIN.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment
    public final BaseAccountFlowDialog YV(FragmentManager fm, Bundle args) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(args, "args");
        Fragment fragmentFindFragmentByTag = fm.findFragmentByTag("TrustedEnvLoginPadDialog");
        if (fragmentFindFragmentByTag instanceof TrustedEnvLoginPadDialog) {
            return (BaseAccountFlowDialog) fragmentFindFragmentByTag;
        }
        TrustedEnvLoginPadDialog trustedEnvLoginPadDialog = new TrustedEnvLoginPadDialog();
        trustedEnvLoginPadDialog.setArguments(args);
        if (trustedEnvLoginPadDialog.isAdded()) {
            return trustedEnvLoginPadDialog;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fm.beginTransaction();
        fragmentTransactionBeginTransaction.add(trustedEnvLoginPadDialog, "TrustedEnvLoginPadDialog");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        return trustedEnvLoginPadDialog;
    }
}
