package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillNicknameDialogFragment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10oQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19400310oQ {
    @JvmStatic
    public static ProfileGuideFillNicknameDialogFragment LIZ(FragmentManager fragmentManager, Bundle bundle) {
        ProfileGuideFillNicknameDialogFragment profileGuideFillNicknameDialogFragment;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("ProfileGuideFillAvatarDialogFragment");
        Fragment fragmentFindFragmentByTag2 = fragmentManager.findFragmentByTag("ProfileGuideFillNicknameDialogFragment");
        if (!(fragmentFindFragmentByTag2 instanceof ProfileGuideFillNicknameDialogFragment) || (profileGuideFillNicknameDialogFragment = (ProfileGuideFillNicknameDialogFragment) fragmentFindFragmentByTag2) == null) {
            profileGuideFillNicknameDialogFragment = new ProfileGuideFillNicknameDialogFragment();
        }
        if (bundle != null) {
            profileGuideFillNicknameDialogFragment.setArguments(bundle);
        }
        if (!profileGuideFillNicknameDialogFragment.isAdded() && (fragmentFindFragmentByTag == null || !fragmentFindFragmentByTag.isVisible())) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(profileGuideFillNicknameDialogFragment, "ProfileGuideFillNicknameDialogFragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        return profileGuideFillNicknameDialogFragment;
    }
}
