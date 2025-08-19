package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillUniqueIdDialogFragment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10oU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19400710oU {
    @JvmStatic
    public static ProfileGuideFillUniqueIdDialogFragment LIZ(FragmentManager fragmentManager, Bundle bundle) {
        ProfileGuideFillUniqueIdDialogFragment profileGuideFillUniqueIdDialogFragment;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("ProfileGuideFillUniqueIdDialogFragment");
        if (!(fragmentFindFragmentByTag instanceof ProfileGuideFillUniqueIdDialogFragment) || (profileGuideFillUniqueIdDialogFragment = (ProfileGuideFillUniqueIdDialogFragment) fragmentFindFragmentByTag) == null) {
            profileGuideFillUniqueIdDialogFragment = new ProfileGuideFillUniqueIdDialogFragment();
        }
        if (bundle != null) {
            profileGuideFillUniqueIdDialogFragment.setArguments(bundle);
        }
        if (!profileGuideFillUniqueIdDialogFragment.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(profileGuideFillUniqueIdDialogFragment, "ProfileGuideFillUniqueIdDialogFragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        return profileGuideFillUniqueIdDialogFragment;
    }
}
