package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillAvatarDialogFragment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10oT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19400610oT {
    @JvmStatic
    public static ProfileGuideFillAvatarDialogFragment LIZ(FragmentManager fragmentManager, Bundle bundle) {
        ProfileGuideFillAvatarDialogFragment profileGuideFillAvatarDialogFragment;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("ProfileGuideFillAvatarDialogFragment");
        if (!(fragmentFindFragmentByTag instanceof ProfileGuideFillAvatarDialogFragment) || (profileGuideFillAvatarDialogFragment = (ProfileGuideFillAvatarDialogFragment) fragmentFindFragmentByTag) == null) {
            profileGuideFillAvatarDialogFragment = new ProfileGuideFillAvatarDialogFragment();
        }
        if (bundle != null) {
            profileGuideFillAvatarDialogFragment.setArguments(bundle);
        }
        if (!profileGuideFillAvatarDialogFragment.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(profileGuideFillAvatarDialogFragment, "ProfileGuideFillAvatarDialogFragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        return profileGuideFillAvatarDialogFragment;
    }
}
