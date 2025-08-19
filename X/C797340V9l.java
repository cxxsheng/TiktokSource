package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog;
import com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment;
import com.ss.android.ugc.aweme.account.business.qrcode.paddialog.QrCodeLoginPadDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V9l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C797340V9l extends BaseAccountFlowDialogFragment<QrCodeLoginPadDialog> {
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean PV() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "QrCodeLoginPadDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/qrcode/paddialog/QrCodeLoginPadDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "QrCodeLoginPadDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.QR_CODE_LOGIN.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment
    public final BaseAccountFlowDialog YV(FragmentManager fm, Bundle args) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(args, "args");
        Fragment fragmentFindFragmentByTag = fm.findFragmentByTag("QrCodeLoginPadDialog");
        if (fragmentFindFragmentByTag instanceof QrCodeLoginPadDialog) {
            return (BaseAccountFlowDialog) fragmentFindFragmentByTag;
        }
        QrCodeLoginPadDialog qrCodeLoginPadDialog = new QrCodeLoginPadDialog();
        qrCodeLoginPadDialog.setArguments(args);
        if (qrCodeLoginPadDialog.isAdded()) {
            return qrCodeLoginPadDialog;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fm.beginTransaction();
        fragmentTransactionBeginTransaction.add(qrCodeLoginPadDialog, "QrCodeLoginPadDialog");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        return qrCodeLoginPadDialog;
    }
}
