package X;

import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsInviteDialogConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.117J, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C117J {
    public static final boolean LIZ(CloseFriendsInviteDialogConfig closeFriendsInviteDialogConfig) {
        Intrinsics.checkNotNullParameter(closeFriendsInviteDialogConfig, "<this>");
        if (!Intrinsics.areEqual(closeFriendsInviteDialogConfig.getScene(), "new_journey_close_friends") && !Intrinsics.areEqual(closeFriendsInviteDialogConfig.getScene(), "new_journey_message_tab") && !Intrinsics.areEqual(closeFriendsInviteDialogConfig.getScene(), "new_journey_camera") && !Intrinsics.areEqual(closeFriendsInviteDialogConfig.getScene(), "scene_friends_list_advanced")) {
            return false;
        }
        return true;
    }
}
