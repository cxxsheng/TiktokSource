package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog;
import com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment;
import com.ss.android.ugc.aweme.account.business.phone.passwordlogin.paddialog.PhonePasswordLoginPadDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V9i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C797310V9i extends BaseAccountFlowDialogFragment<PhonePasswordLoginPadDialog> {
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "PhonePasswordLoginPadDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/phone/passwordlogin/paddialog/PhonePasswordLoginPadDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PhonePasswordLoginPadDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getSuggestMethod() {
        return "password";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.PHONE_PASSWORD_LOGIN.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment
    public final BaseAccountFlowDialog YV(FragmentManager fm, Bundle args) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(args, "args");
        Fragment fragmentFindFragmentByTag = fm.findFragmentByTag("PhonePasswordLoginPadDialog");
        if (fragmentFindFragmentByTag instanceof PhonePasswordLoginPadDialog) {
            return (BaseAccountFlowDialog) fragmentFindFragmentByTag;
        }
        PhonePasswordLoginPadDialog phonePasswordLoginPadDialog = new PhonePasswordLoginPadDialog();
        phonePasswordLoginPadDialog.setArguments(args);
        if (phonePasswordLoginPadDialog.isAdded()) {
            return phonePasswordLoginPadDialog;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fm.beginTransaction();
        fragmentTransactionBeginTransaction.add(phonePasswordLoginPadDialog, "PhonePasswordLoginPadDialog");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        return phonePasswordLoginPadDialog;
    }
}
