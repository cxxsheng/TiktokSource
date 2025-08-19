package X;

import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsInviteDialogConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1173, reason: invalid class name */
/* loaded from: classes33.dex */
public final class AnonymousClass1173 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(CloseFriendsInviteDialogConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return Intrinsics.areEqual(config.getScene(), "new_journey_camera");
    }

    public static boolean LIZ(CloseFriendsInviteDialogConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!Intrinsics.areEqual(config.getScene(), "new_journey_close_friends") && !Intrinsics.areEqual(config.getScene(), "new_journey_message_tab") && !Intrinsics.areEqual(config.getScene(), "scene_friends_list_advanced")) {
            return false;
        }
        return true;
    }
}
