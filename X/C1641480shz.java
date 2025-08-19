package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0shz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641480shz {
    public static final String LIZ(IBaseUser iBaseUser) {
        Intrinsics.checkNotNullParameter(iBaseUser, "<this>");
        String userId = iBaseUser.getUserId();
        Intrinsics.checkNotNullExpressionValue(userId, "getUserId(...)");
        return userId;
    }
}
