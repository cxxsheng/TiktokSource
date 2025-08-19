package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.im.business.sleepremindpage.UserSleepReminderDialogFragment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05ey, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1448505ey {
    @JvmStatic
    public static UserSleepReminderDialogFragment LIZ(FragmentManager fragmentManager) {
        UserSleepReminderDialogFragment userSleepReminderDialogFragment;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", "chat");
        C1866710yZG.LJFF("sleep_alert_setting_show", c1849320y7D.builder());
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("UserSleepReminderDialogFriend");
        if (!(fragmentFindFragmentByTag instanceof UserSleepReminderDialogFragment) || (userSleepReminderDialogFragment = (UserSleepReminderDialogFragment) fragmentFindFragmentByTag) == null) {
            userSleepReminderDialogFragment = new UserSleepReminderDialogFragment();
        }
        if (!userSleepReminderDialogFragment.isAdded()) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(userSleepReminderDialogFragment, "UserSleepReminderDialogFriend");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        return userSleepReminderDialogFragment;
    }
}
