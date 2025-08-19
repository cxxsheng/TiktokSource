package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.friends.remove.FamiliarRemoveFriendDialogFragment;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Y9, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10Y9 {
    @JvmStatic
    public static void LIZ(FragmentManager fragmentManager, C10YA params, User receivedUser) {
        FamiliarRemoveFriendDialogFragment familiarRemoveFriendDialogFragment;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(receivedUser, "receivedUser");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("FamiliarRemoveFriendDialogFragment");
        if (!(fragmentFindFragmentByTag instanceof FamiliarRemoveFriendDialogFragment) || (familiarRemoveFriendDialogFragment = (FamiliarRemoveFriendDialogFragment) fragmentFindFragmentByTag) == null) {
            familiarRemoveFriendDialogFragment = new FamiliarRemoveFriendDialogFragment();
        }
        familiarRemoveFriendDialogFragment.setEnterFrom(params.LIZ);
        familiarRemoveFriendDialogFragment.setEnterMethod(params.LIZJ);
        familiarRemoveFriendDialogFragment.setPreviousPage(params.LIZIZ);
        familiarRemoveFriendDialogFragment.setAid(params.LIZLLL);
        familiarRemoveFriendDialogFragment.setUser(receivedUser);
        familiarRemoveFriendDialogFragment.delayShow(fragmentManager, "FamiliarRemoveFriendDialogFragment");
    }
}
