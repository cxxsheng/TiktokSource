package X;

import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.newprivacylist.BlockType;
import com.ss.android.ugc.aweme.setting.ui.widget.PrivacyUserPermissionDialogFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XKS, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XKS {
    public static PrivacyUserPermissionDialogFragment LIZ(C0XKS c0xks, User user, int i, String enterFrom) {
        String str;
        c0xks.getClass();
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (i == BlockType.NOT_SHOW.getType()) {
            str = "not_show";
        } else {
            if (i != BlockType.NOT_SEE.getType()) {
                return null;
            }
            str = "not_see";
        }
        PrivacyUserPermissionDialogFragment privacyUserPermissionDialogFragment = new PrivacyUserPermissionDialogFragment();
        privacyUserPermissionDialogFragment.user = user;
        privacyUserPermissionDialogFragment.type = str;
        privacyUserPermissionDialogFragment.enterFrom = enterFrom;
        privacyUserPermissionDialogFragment.callback = null;
        return privacyUserPermissionDialogFragment;
    }
}
