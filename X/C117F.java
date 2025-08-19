package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.closefriends.model.CloseFriendRelationStatus;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;

/* renamed from: X.117F, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C117F {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(int i) {
        return i == 1 || i == 3;
    }

    public static CloseFriendRelationStatus LIZIZ(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return CloseFriendRelationStatus.None;
                    }
                    return CloseFriendRelationStatus.Mutual;
                }
                CloseFriendsRelationService closeFriendsRelationService = CloseFriendsRelationService.LIZIZ;
                if (closeFriendsRelationService.LIZLLL() && SettingsManager.getInstance().getBooleanValue("fix_cf_single_status_enable", true)) {
                    return CloseFriendRelationStatus.Reverse;
                }
                if (closeFriendsRelationService.getTwoWayCloseFriendEnable()) {
                    return CloseFriendRelationStatus.ToApprove;
                }
                return CloseFriendRelationStatus.Reverse;
            }
            CloseFriendsRelationService closeFriendsRelationService2 = CloseFriendsRelationService.LIZIZ;
            if (closeFriendsRelationService2.LIZLLL() && SettingsManager.getInstance().getBooleanValue("fix_cf_single_status_enable", true)) {
                return CloseFriendRelationStatus.Single;
            }
            if (closeFriendsRelationService2.getTwoWayCloseFriendEnable()) {
                return CloseFriendRelationStatus.Requested;
            }
            return CloseFriendRelationStatus.Single;
        }
        return CloseFriendRelationStatus.None;
    }
}
