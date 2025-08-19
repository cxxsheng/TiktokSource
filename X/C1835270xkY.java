package X;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.group.view.PublicGroupMsgReminderSettingDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xkY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1835270xkY {
    @JvmStatic
    public static void LIZ(FragmentManager fragmentManager, Conversation conversation, boolean z, String enterFrom, String selectTypeMob, Function1 function1) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(selectTypeMob, "selectTypeMob");
        if (fragmentManager == null) {
            return;
        }
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("GroupMsgReminderSettingDialog");
        if (!(fragmentFindFragmentByTag instanceof PublicGroupMsgReminderSettingDialog) || fragmentFindFragmentByTag == null) {
            fragmentFindFragmentByTag = new PublicGroupMsgReminderSettingDialog(conversation, function1);
        }
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", enterFrom);
        bundle.putBoolean("fold", z);
        fragmentFindFragmentByTag.setArguments(bundle);
        if (!fragmentFindFragmentByTag.isAdded()) {
            if (TextUtils.isEmpty(selectTypeMob)) {
                selectTypeMob = C1835300xkb.LIZ(conversation);
            }
            C1854550yFe.LJ(conversation, enterFrom, selectTypeMob);
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(fragmentFindFragmentByTag, "GroupMsgReminderSettingDialog");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }
}
