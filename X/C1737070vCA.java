package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.im.business.typingsettingpage.UserTypingPrivacyDialogFragment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vCA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737070vCA {
    @JvmStatic
    public static void LIZ(FragmentManager fragmentManager, String enterFrom, Function1 function1) {
        UserTypingPrivacyDialogFragment userTypingPrivacyDialogFragment;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("UserTypingPrivacyDialogFragment");
        if (!(fragmentFindFragmentByTag instanceof UserTypingPrivacyDialogFragment) || (userTypingPrivacyDialogFragment = (UserTypingPrivacyDialogFragment) fragmentFindFragmentByTag) == null) {
            userTypingPrivacyDialogFragment = new UserTypingPrivacyDialogFragment();
        }
        if (!userTypingPrivacyDialogFragment.isAdded()) {
            Bundle bundle = new Bundle();
            bundle.putString("enter_from", enterFrom);
            userTypingPrivacyDialogFragment.setArguments(bundle);
            userTypingPrivacyDialogFragment.registerSuccessCallback(function1);
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(userTypingPrivacyDialogFragment, "UserTypingPrivacyDialogFragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }
}
