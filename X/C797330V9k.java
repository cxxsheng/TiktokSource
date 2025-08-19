package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog;
import com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.paddialog.SmsLoginInputSmsPadDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V9k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C797330V9k extends BaseAccountFlowDialogFragment<SmsLoginInputSmsPadDialog> {
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "SmsLoginInputSmsPadDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/phone/smslogin/paddialog/SmsLoginInputSmsPadDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SmsLoginInputSmsPadDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.PHONE_SMS_INPUT_SMS.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment
    public final BaseAccountFlowDialog YV(FragmentManager fm, Bundle args) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(args, "args");
        Fragment fragmentFindFragmentByTag = fm.findFragmentByTag("SmsLoginInputSmsPadDialog");
        if (fragmentFindFragmentByTag instanceof SmsLoginInputSmsPadDialog) {
            return (BaseAccountFlowDialog) fragmentFindFragmentByTag;
        }
        SmsLoginInputSmsPadDialog smsLoginInputSmsPadDialog = new SmsLoginInputSmsPadDialog();
        smsLoginInputSmsPadDialog.setArguments(args);
        if (smsLoginInputSmsPadDialog.isAdded()) {
            return smsLoginInputSmsPadDialog;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fm.beginTransaction();
        fragmentTransactionBeginTransaction.add(smsLoginInputSmsPadDialog, "SmsLoginInputSmsPadDialog");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        return smsLoginInputSmsPadDialog;
    }
}
