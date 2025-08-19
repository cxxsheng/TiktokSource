package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.profile.guide.flow.location.ProfileGuideFillFlowLocationDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kRS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1323710kRS {
    @JvmStatic
    public static ProfileGuideFillFlowLocationDialog LIZ(FragmentManager fragmentManager, Bundle bundle) {
        ProfileGuideFillFlowLocationDialog profileGuideFillFlowLocationDialog;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("ProfileGuideFillFlowLocationDialog");
        if (!(fragmentFindFragmentByTag instanceof ProfileGuideFillFlowLocationDialog) || (profileGuideFillFlowLocationDialog = (ProfileGuideFillFlowLocationDialog) fragmentFindFragmentByTag) == null) {
            profileGuideFillFlowLocationDialog = new ProfileGuideFillFlowLocationDialog();
        }
        if (bundle != null) {
            profileGuideFillFlowLocationDialog.setArguments(bundle);
        }
        if (!profileGuideFillFlowLocationDialog.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(profileGuideFillFlowLocationDialog, "ProfileGuideFillFlowLocationDialog");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        return profileGuideFillFlowLocationDialog;
    }
}
