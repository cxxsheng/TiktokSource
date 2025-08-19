package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.profile.guide.flow.school.ProfileGuideFillFlowSchoolDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kXP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1327400kXP {
    @JvmStatic
    public static ProfileGuideFillFlowSchoolDialog LIZ(FragmentManager fragmentManager, Bundle bundle) {
        ProfileGuideFillFlowSchoolDialog profileGuideFillFlowSchoolDialog;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("ProfileGuideFillFlowSchoolDialog");
        if (!(fragmentFindFragmentByTag instanceof ProfileGuideFillFlowSchoolDialog) || (profileGuideFillFlowSchoolDialog = (ProfileGuideFillFlowSchoolDialog) fragmentFindFragmentByTag) == null) {
            profileGuideFillFlowSchoolDialog = new ProfileGuideFillFlowSchoolDialog();
        }
        if (bundle != null) {
            profileGuideFillFlowSchoolDialog.setArguments(bundle);
        }
        if (!profileGuideFillFlowSchoolDialog.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(profileGuideFillFlowSchoolDialog, "ProfileGuideFillFlowSchoolDialog");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        return profileGuideFillFlowSchoolDialog;
    }
}
