package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.interaction.profilevisitor.widget.ProfileVisitorPermissionDialogFragment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05hW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1464305hW {
    @JvmStatic
    public static ProfileVisitorPermissionDialogFragment LIZ(FragmentManager fragmentManager) {
        ProfileVisitorPermissionDialogFragment profileVisitorPermissionDialogFragment;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("ProfileVisitorPermissionDialog");
        if (!(fragmentFindFragmentByTag instanceof ProfileVisitorPermissionDialogFragment) || (profileVisitorPermissionDialogFragment = (ProfileVisitorPermissionDialogFragment) fragmentFindFragmentByTag) == null) {
            profileVisitorPermissionDialogFragment = new ProfileVisitorPermissionDialogFragment();
        }
        if (!profileVisitorPermissionDialogFragment.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(profileVisitorPermissionDialogFragment, "ProfileVisitorPermissionDialog");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        return profileVisitorPermissionDialogFragment;
    }
}
