package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.ColdLaunchFriendsOnlinePushContent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendsOnlineRemindPanelFragment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WmH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C837340WmH {
    @JvmStatic
    public static FriendsOnlineRemindPanelFragment LIZ(FragmentActivity fragmentActivity, ColdLaunchFriendsOnlinePushContent onlineFriends) {
        FriendsOnlineRemindPanelFragment friendsOnlineRemindPanelFragment;
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(onlineFriends, "onlineFriends");
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("FriendsOnlineFragment");
        if (!(fragmentFindFragmentByTag instanceof FriendsOnlineRemindPanelFragment) || (friendsOnlineRemindPanelFragment = (FriendsOnlineRemindPanelFragment) fragmentFindFragmentByTag) == null) {
            friendsOnlineRemindPanelFragment = new FriendsOnlineRemindPanelFragment();
        }
        if (!friendsOnlineRemindPanelFragment.isAdded()) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("online_friends", onlineFriends);
            friendsOnlineRemindPanelFragment.setArguments(bundle);
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(friendsOnlineRemindPanelFragment, "FriendsOnlineFragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        return friendsOnlineRemindPanelFragment;
    }
}
