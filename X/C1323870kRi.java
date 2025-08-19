package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.profile.guide.flow.nickname.ProfileGuideFillFlowNicknameDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kRi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1323870kRi {
    @JvmStatic
    public static ProfileGuideFillFlowNicknameDialog LIZ(FragmentManager fragmentManager, Bundle bundle) {
        ProfileGuideFillFlowNicknameDialog profileGuideFillFlowNicknameDialog;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("ProfileGuideFillFlowNicknameDialog");
        if (!(fragmentFindFragmentByTag instanceof ProfileGuideFillFlowNicknameDialog) || (profileGuideFillFlowNicknameDialog = (ProfileGuideFillFlowNicknameDialog) fragmentFindFragmentByTag) == null) {
            profileGuideFillFlowNicknameDialog = new ProfileGuideFillFlowNicknameDialog();
        }
        if (bundle != null) {
            profileGuideFillFlowNicknameDialog.setArguments(bundle);
        }
        if (!profileGuideFillFlowNicknameDialog.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(profileGuideFillFlowNicknameDialog, "ProfileGuideFillFlowNicknameDialog");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        return profileGuideFillFlowNicknameDialog;
    }
}
