package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1D9R, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D9R {
    @JvmStatic
    public static C1D9S LIZ(Aweme aweme, String str) {
        String str2;
        User author;
        if (aweme == null) {
            return null;
        }
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        if (aweme.isStory()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        C1D9S c1d9s = new C1D9S(aid, str, str2, false, false, 248);
        boolean zLJIJI = C21629519e6.LJIJI(aweme);
        if (!aweme.isFamiliar() && aweme.getAuthor() != null && aweme.getFollowStatus() == 2) {
            aweme.getFollowStatus();
        }
        c1d9s.LJIIIZ = Integer.valueOf(aweme.getSource());
        c1d9s.LIZLLL = zLJIJI;
        boolean z = false;
        c1d9s.LJ = false;
        c1d9s.LJFF = aweme.isFromFamiliarCache();
        c1d9s.LJII = aweme.getAuthorUid();
        if (C19315810an.LJIIIZ(aweme.getAuthor()) || ((author = aweme.getAuthor()) != null && author.getNewFriendType() == 1)) {
            z = true;
        }
        c1d9s.LJI = z;
        return c1d9s;
    }
}
