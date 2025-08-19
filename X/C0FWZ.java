package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupAvatarEditBottomDialog;

/* renamed from: X.0FWZ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FWZ {
    public static void LIZ(FragmentManager fragmentManager, String str) {
        if (fragmentManager == null) {
            return;
        }
        GroupAvatarEditBottomDialog groupAvatarEditBottomDialog = new GroupAvatarEditBottomDialog();
        Bundle bundle = new Bundle();
        bundle.putString("conversation_id", str);
        groupAvatarEditBottomDialog.setArguments(bundle);
        groupAvatarEditBottomDialog.show(fragmentManager, "GroupAvatarEditBottomDialog");
    }
}
