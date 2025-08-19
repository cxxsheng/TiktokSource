package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog;
import com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment;
import com.ss.android.ugc.aweme.account.business.phone.passwordlogin.paddialog.FindPasswordPadDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V9h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C797300V9h extends BaseAccountFlowDialogFragment<FindPasswordPadDialog> {
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "FindPasswordPadDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/phone/passwordlogin/paddialog/FindPasswordPadDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FindPasswordPadDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.FIND_PASSWORD.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment
    public final BaseAccountFlowDialog YV(FragmentManager fm, Bundle args) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(args, "args");
        Fragment fragmentFindFragmentByTag = fm.findFragmentByTag("FindPasswordPadDialog");
        if (fragmentFindFragmentByTag instanceof FindPasswordPadDialog) {
            return (BaseAccountFlowDialog) fragmentFindFragmentByTag;
        }
        FindPasswordPadDialog findPasswordPadDialog = new FindPasswordPadDialog();
        findPasswordPadDialog.setArguments(args);
        if (findPasswordPadDialog.isAdded()) {
            return findPasswordPadDialog;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fm.beginTransaction();
        fragmentTransactionBeginTransaction.add(findPasswordPadDialog, "FindPasswordPadDialog");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        return findPasswordPadDialog;
    }
}
