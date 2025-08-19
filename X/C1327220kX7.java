package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.profile.guide.flow.gender.ProfileGuideFillFlowGenderDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kX7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1327220kX7 {
    @JvmStatic
    public static ProfileGuideFillFlowGenderDialog LIZ(FragmentManager fragmentManager, Bundle bundle) {
        ProfileGuideFillFlowGenderDialog profileGuideFillFlowGenderDialog;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("ProfileGuideFillFlowGenderDialog");
        if (!(fragmentFindFragmentByTag instanceof ProfileGuideFillFlowGenderDialog) || (profileGuideFillFlowGenderDialog = (ProfileGuideFillFlowGenderDialog) fragmentFindFragmentByTag) == null) {
            profileGuideFillFlowGenderDialog = new ProfileGuideFillFlowGenderDialog();
        }
        if (bundle != null) {
            profileGuideFillFlowGenderDialog.setArguments(bundle);
        }
        if (!profileGuideFillFlowGenderDialog.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(profileGuideFillFlowGenderDialog, "ProfileGuideFillFlowGenderDialog");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        return profileGuideFillFlowGenderDialog;
    }
}
