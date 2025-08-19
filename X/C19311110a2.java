package X;

import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.10a2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19311110a2 {
    public static final boolean LIZ(C10YT c10yt) {
        String uid;
        User user;
        if (c10yt == null || !c10yt.LJFF) {
            C381700Er7 c381700Er7 = C381700Er7.LIZIZ;
            if (c10yt != null && (user = c10yt.LIZIZ) != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            if (!c381700Er7.LJIIJ(uid)) {
                return false;
            }
        }
        if (LIZIZ(c10yt)) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(C10YT c10yt) {
        Integer numValueOf;
        FollowStatus followStatus;
        FollowStatus followStatus2;
        Integer cache;
        FollowStatus followStatus3;
        if (c10yt != null && (followStatus3 = c10yt.LIZLLL) != null) {
            numValueOf = Integer.valueOf(followStatus3.getFollowStatus());
        } else {
            numValueOf = null;
        }
        if (numValueOf == null || (((followStatus = c10yt.LIZLLL) != null && followStatus.getFollowStatus() == -1) || ((followStatus2 = c10yt.LIZLLL) != null && followStatus2.getFollowStatus() == 0))) {
            return false;
        }
        User user = c10yt.LIZIZ;
        if ((user == null || user.isSecret()) && (cache = SharePrefCache.inst().getPrivacyAccountFollowCount().getCache()) != null && cache.intValue() == 1) {
            return false;
        }
        return true;
    }
}
