package X;

import com.ss.android.ugc.aweme.common.follow.AddButtonType;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.102w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192247102w {
    public static final boolean LIZ(User user) {
        Intrinsics.checkNotNullParameter(user, "<this>");
        if (user.getButtonType() == AddButtonType.ADD_FOLLOW.getType()) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(User user) {
        Intrinsics.checkNotNullParameter(user, "<this>");
        if (user.getButtonType() == AddButtonType.ADD_FRIEND.getType()) {
            return true;
        }
        return false;
    }
}
