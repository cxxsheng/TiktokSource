package X;

import com.ss.android.ugc.aweme.account.business.popview.forcelogin.UserPopType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VVt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C803140VVt {
    public static UserPopType LIZ(String style) {
        Intrinsics.checkNotNullParameter(style, "style");
        UserPopType userPopType = UserPopType.map.get(style);
        if (userPopType == null) {
            return UserPopType.DEFAULT;
        }
        return userPopType;
    }
}
