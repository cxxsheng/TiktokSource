package X;

import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;

/* renamed from: X.0abx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C945820abx {
    public static final boolean LIZ(User user) {
        FollowInfo followInfo;
        if (user == null || (followInfo = user.getFollowInfo()) == null || followInfo.followStatus != 3) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(User user) {
        FollowInfo followInfo;
        if (user == null || (followInfo = user.getFollowInfo()) == null || followInfo.followStatus != 2) {
            return false;
        }
        return true;
    }
}
