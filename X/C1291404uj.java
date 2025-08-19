package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.following.ui.RemoveFollowerDialogFragment;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04uj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1291404uj {
    @JvmStatic
    public static void LIZ(FragmentManager fragmentManager, User user, Function0 function0, Function0 function02) {
        RemoveFollowerDialogFragment removeFollowerDialogFragment;
        Intrinsics.checkNotNullParameter(user, "user");
        if (fragmentManager == null) {
            return;
        }
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("RemoveFollowerDialogFragment");
        if (!(fragmentFindFragmentByTag instanceof RemoveFollowerDialogFragment) || (removeFollowerDialogFragment = (RemoveFollowerDialogFragment) fragmentFindFragmentByTag) == null) {
            removeFollowerDialogFragment = new RemoveFollowerDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("user", user);
            removeFollowerDialogFragment.setArguments(bundle);
        }
        removeFollowerDialogFragment.onPositiveListener = function0;
        removeFollowerDialogFragment.onDismissListener = function02;
        if (!removeFollowerDialogFragment.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(removeFollowerDialogFragment, "RemoveFollowerDialogFragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }
}
