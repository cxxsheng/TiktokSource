package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.10fh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19346210fh {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(User user, FollowUserEvent followUserEvent) {
        String uid;
        if (user != null && user.getIsEcomShopGuide() && !C10W6.LJIL(user)) {
            followUserEvent.LIZLLL("is_shopping_guide", ProfileManager.VERSION);
            followUserEvent.LIZLLL("to_user_id", user.getUid());
            User userLIZJ = C10W6.LIZJ();
            if (userLIZJ != null) {
                uid = userLIZJ.getUid();
            } else {
                uid = null;
            }
            followUserEvent.LIZLLL("shopping_guide_from_user_id", uid);
        }
    }
}
