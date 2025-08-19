package X;

import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Ai, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1860507Ai {
    public static final boolean LIZ(C921690Zz2 c921690Zz2, String str) {
        String userId;
        IHostUser iHostUserUser;
        IUser curUser;
        Intrinsics.checkNotNullParameter(c921690Zz2, "<this>");
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(str)) {
            C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
            if (c1486130ofQ == null || (iHostUserUser = c1486130ofQ.user()) == null || (curUser = iHostUserUser.getCurUser()) == null || (userId = curUser.getUserId()) == null) {
                userId = "";
            }
            if (Intrinsics.areEqual(str, userId)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
