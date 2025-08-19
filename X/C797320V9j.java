package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialog;
import com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment;
import com.ss.android.ugc.aweme.account.business.phone.smslogin.paddialog.SmsLoginInputPhonePadDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V9j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C797320V9j extends BaseAccountFlowDialogFragment<SmsLoginInputPhonePadDialog> {
    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "SmsLoginInputPhonePadDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/phone/smslogin/paddialog/SmsLoginInputPhonePadDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment, com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SmsLoginInputPhonePadDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getSuggestMethod() {
        return "phone_sms";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.PHONE_SMS_LOGIN.getValue());
    }

    @Override // com.ss.android.ugc.aweme.account.business.login.BaseAccountFlowDialogFragment
    public final BaseAccountFlowDialog YV(FragmentManager fm, Bundle args) {
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(args, "args");
        Fragment fragmentFindFragmentByTag = fm.findFragmentByTag("SmsLoginInputPhonePadDialog");
        if (fragmentFindFragmentByTag instanceof SmsLoginInputPhonePadDialog) {
            return (BaseAccountFlowDialog) fragmentFindFragmentByTag;
        }
        SmsLoginInputPhonePadDialog smsLoginInputPhonePadDialog = new SmsLoginInputPhonePadDialog();
        smsLoginInputPhonePadDialog.setArguments(args);
        if (smsLoginInputPhonePadDialog.isAdded()) {
            return smsLoginInputPhonePadDialog;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fm.beginTransaction();
        fragmentTransactionBeginTransaction.add(smsLoginInputPhonePadDialog, "SmsLoginInputPhonePadDialog");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        return smsLoginInputPhonePadDialog;
    }
}
