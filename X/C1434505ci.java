package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.im.sdk.group.view.GroupMsgPartRemindNewStyleSecondPageDialog;
import com.ss.android.ugc.aweme.im.sdk.group.view.GroupMsgReinderSettingNewStyleDialog;
import kotlin.jvm.JvmStatic;

/* renamed from: X.05ci, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1434505ci {
    @JvmStatic
    public static void LIZ(FragmentManager fragmentManager, GroupMsgReinderSettingNewStyleDialog.GroupMsgPartRemindController groupMsgPartRemindController, int i, String str) {
        if (fragmentManager == null) {
            return;
        }
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("GroupMsgPartRemindSettingDialog");
        if (!(fragmentFindFragmentByTag instanceof GroupMsgPartRemindNewStyleSecondPageDialog) || fragmentFindFragmentByTag == null) {
            fragmentFindFragmentByTag = new GroupMsgPartRemindNewStyleSecondPageDialog(groupMsgPartRemindController);
        }
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", str);
        bundle.putInt("height", i);
        fragmentFindFragmentByTag.setArguments(bundle);
        if (!fragmentFindFragmentByTag.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(fragmentFindFragmentByTag, "GroupMsgPartRemindSettingDialog");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }
}
