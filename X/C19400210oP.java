package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.profile.guide.ProfileGuideFavoritePrivacyFragment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10oP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19400210oP {
    @JvmStatic
    public static ProfileGuideFavoritePrivacyFragment LIZ(FragmentManager fragmentManager, Bundle bundle) {
        ProfileGuideFavoritePrivacyFragment profileGuideFavoritePrivacyFragment;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("ProfileGuideLikePrivacyFragment");
        if (!(fragmentFindFragmentByTag instanceof ProfileGuideFavoritePrivacyFragment) || (profileGuideFavoritePrivacyFragment = (ProfileGuideFavoritePrivacyFragment) fragmentFindFragmentByTag) == null) {
            profileGuideFavoritePrivacyFragment = new ProfileGuideFavoritePrivacyFragment();
        }
        if (bundle != null) {
            profileGuideFavoritePrivacyFragment.setArguments(bundle);
        }
        if (!profileGuideFavoritePrivacyFragment.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(profileGuideFavoritePrivacyFragment, "ProfileGuideLikePrivacyFragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        return profileGuideFavoritePrivacyFragment;
    }
}
