package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.privacy.model.PermissionDialogConfig;
import com.ss.android.ugc.aweme.privacy.story.StoryFriendsPermissionDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FEi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C390930FEi {
    @JvmStatic
    public static StoryFriendsPermissionDialog LIZ(FragmentManager fragmentManager, PermissionDialogConfig permissionDialogConfig) {
        StoryFriendsPermissionDialog storyFriendsPermissionDialog;
        Intrinsics.checkNotNullParameter(permissionDialogConfig, "permissionDialogConfig");
        Fragment fragmentFindFragmentByTag = null;
        if (fragmentManager != null) {
            fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("StoryFriendsPermissionDialog");
        }
        if (!(fragmentFindFragmentByTag instanceof StoryFriendsPermissionDialog) || (storyFriendsPermissionDialog = (StoryFriendsPermissionDialog) fragmentFindFragmentByTag) == null) {
            storyFriendsPermissionDialog = new StoryFriendsPermissionDialog();
        }
        storyFriendsPermissionDialog.setPermissionDialogConfig(permissionDialogConfig);
        try {
            if (!storyFriendsPermissionDialog.isAdded() && fragmentManager != null) {
                storyFriendsPermissionDialog.show(fragmentManager, "StoryFriendsPermissionDialog");
                return storyFriendsPermissionDialog;
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri.sto2.sto30", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
        }
        return storyFriendsPermissionDialog;
    }
}
