package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.profile.guide.flow.birthday.ProfileGuideFillFlowBirthdayDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kXG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1327310kXG {
    @JvmStatic
    public static ProfileGuideFillFlowBirthdayDialog LIZ(FragmentManager fragmentManager, Bundle bundle) {
        ProfileGuideFillFlowBirthdayDialog profileGuideFillFlowBirthdayDialog;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("ProfileGuideFillFlowBirthdayDialog");
        if (!(fragmentFindFragmentByTag instanceof ProfileGuideFillFlowBirthdayDialog) || (profileGuideFillFlowBirthdayDialog = (ProfileGuideFillFlowBirthdayDialog) fragmentFindFragmentByTag) == null) {
            profileGuideFillFlowBirthdayDialog = new ProfileGuideFillFlowBirthdayDialog();
        }
        if (bundle != null) {
            profileGuideFillFlowBirthdayDialog.setArguments(bundle);
        }
        if (!profileGuideFillFlowBirthdayDialog.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(profileGuideFillFlowBirthdayDialog, "ProfileGuideFillFlowBirthdayDialog");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        return profileGuideFillFlowBirthdayDialog;
    }
}
