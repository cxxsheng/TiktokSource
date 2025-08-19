package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.privacy.commonpanel.UserSelectDialog;
import com.ss.android.ugc.aweme.privacy.model.CommonPanelParams;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DA9, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DA9 {
    @JvmStatic
    public static UserSelectDialog LIZ(FragmentManager fragmentManager, CommonPanelParams commonPanelParams) {
        UserSelectDialog userSelectDialog;
        Intrinsics.checkNotNullParameter(commonPanelParams, "commonPanelParams");
        Fragment fragmentFindFragmentByTag = null;
        if (fragmentManager != null) {
            fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("UserSelectDialog");
        }
        if (!(fragmentFindFragmentByTag instanceof UserSelectDialog) || (userSelectDialog = (UserSelectDialog) fragmentFindFragmentByTag) == null) {
            userSelectDialog = new UserSelectDialog();
        }
        userSelectDialog.setCommonPanelParams(commonPanelParams);
        try {
            if (!userSelectDialog.isAdded() && fragmentManager != null) {
                userSelectDialog.show(fragmentManager, "UserSelectDialog");
                return userSelectDialog;
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri.com301.use78", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
        }
        return userSelectDialog;
    }
}
