package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.following.reminder.panel.FollowSetUpdateReminderPanelFragment;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CdG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2238871CdG {
    @JvmStatic
    public static FollowSetUpdateReminderPanelFragment LIZ(User user, String enterFrom, String enterMethod, int i) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        FollowSetUpdateReminderPanelFragment followSetUpdateReminderPanelFragment = new FollowSetUpdateReminderPanelFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("key_user", user);
        bundle.putString("key_enter_from", enterFrom);
        bundle.putString("key_enter_method", enterMethod);
        bundle.putInt("key_is_guide", i);
        followSetUpdateReminderPanelFragment.setArguments(bundle);
        return followSetUpdateReminderPanelFragment;
    }
}
