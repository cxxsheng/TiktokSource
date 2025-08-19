package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog;
import com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment;
import com.ss.android.ugc.aweme.account.business.onekey.dialog.OneKeyLoginPadDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V9m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C797350V9m extends BaseAccountFlowDialogFragment<OneKeyLoginPadDialog> {
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean PV() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "OneKeyLoginPadDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/onekey/dialog/OneKeyLoginPadDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "OneKeyLoginPadDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getSuggestMethod() {
        return "one_click";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.ONE_KEY_LOGIN.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment
    public final BaseAccountFlowDialog YV(FragmentManager fm, Bundle args) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(args, "args");
        Fragment fragmentFindFragmentByTag = fm.findFragmentByTag("OneKeyLoginPadDialog");
        if (fragmentFindFragmentByTag instanceof OneKeyLoginPadDialog) {
            return (BaseAccountFlowDialog) fragmentFindFragmentByTag;
        }
        OneKeyLoginPadDialog oneKeyLoginPadDialog = new OneKeyLoginPadDialog();
        oneKeyLoginPadDialog.setArguments(args);
        if (oneKeyLoginPadDialog.isAdded()) {
            return oneKeyLoginPadDialog;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fm.beginTransaction();
        fragmentTransactionBeginTransaction.add(oneKeyLoginPadDialog, "OneKeyLoginPadDialog");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        return oneKeyLoginPadDialog;
    }
}
