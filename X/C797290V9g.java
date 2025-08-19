package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog;
import com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment;
import com.ss.android.ugc.aweme.account.business.qrsms.QrSmsLoginPadDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V9g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C797290V9g extends BaseAccountFlowDialogFragment<QrSmsLoginPadDialog> {
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean PV() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "QrSmsLoginPadDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/qrsms/QrSmsLoginPadDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "QrSmsLoginPadDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.QR_SMS_GUIDE_LOGIN.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment
    public final BaseAccountFlowDialog YV(FragmentManager fm, Bundle args) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(args, "args");
        Fragment fragmentFindFragmentByTag = fm.findFragmentByTag("QrSmsLoginPadDialog");
        if (fragmentFindFragmentByTag instanceof QrSmsLoginPadDialog) {
            return (BaseAccountFlowDialog) fragmentFindFragmentByTag;
        }
        QrSmsLoginPadDialog qrSmsLoginPadDialog = new QrSmsLoginPadDialog();
        qrSmsLoginPadDialog.setArguments(args);
        if (qrSmsLoginPadDialog.isAdded()) {
            return qrSmsLoginPadDialog;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fm.beginTransaction();
        fragmentTransactionBeginTransaction.add(qrSmsLoginPadDialog, "QrSmsLoginPadDialog");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        return qrSmsLoginPadDialog;
    }
}
