package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.profile.guide.flow.avatar.ProfileGuideFillFlowAvatarDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kS3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1324080kS3 {
    @JvmStatic
    public static ProfileGuideFillFlowAvatarDialog LIZ(FragmentManager fragmentManager, Bundle bundle) {
        ProfileGuideFillFlowAvatarDialog profileGuideFillFlowAvatarDialog;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("ProfileGuideFillFlowAvatarDialog");
        if (!(fragmentFindFragmentByTag instanceof ProfileGuideFillFlowAvatarDialog) || (profileGuideFillFlowAvatarDialog = (ProfileGuideFillFlowAvatarDialog) fragmentFindFragmentByTag) == null) {
            profileGuideFillFlowAvatarDialog = new ProfileGuideFillFlowAvatarDialog();
        }
        if (bundle != null) {
            profileGuideFillFlowAvatarDialog.setArguments(bundle);
        }
        if (!profileGuideFillFlowAvatarDialog.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(profileGuideFillFlowAvatarDialog, "ProfileGuideFillFlowAvatarDialog");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        return profileGuideFillFlowAvatarDialog;
    }
}
