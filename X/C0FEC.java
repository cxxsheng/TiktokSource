package X;

import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FEC, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FEC {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final int LIZ(IMUser imUser) {
        Intrinsics.checkNotNullParameter(imUser, "imUser");
        if (imUser.getFollowStatus() == 2) {
            return 0;
        }
        if (imUser.getFollowStatus() == 1 && imUser.getFollowerStatus() == 0) {
            return 2;
        }
        if (imUser.getFollowStatus() == 0 && imUser.getFollowerStatus() == 1) {
            return 1;
        }
        return 3;
    }
}
