package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0zwm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919730zwm {
    public static final boolean LIZIZ(User user) {
        if (user == null) {
            return false;
        }
        if (user.getIsCloseFriend() != 1 && user.getCloseFriendType() != 1 && user.getCloseFriendType() != 3) {
            return false;
        }
        return true;
    }

    public static final String LIZ(User user) {
        if (user == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{uid:");
        sb.append(user.getUid());
        sb.append(", cf_type:");
        sb.append(user.getCloseFriendType());
        sb.append(", is_cf:");
        sb.append(user.getIsCloseFriend());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
