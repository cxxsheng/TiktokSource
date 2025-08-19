package X;

import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10fx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19347810fx {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(int i, FollowStatus currentStatus) {
        Intrinsics.checkNotNullParameter(currentStatus, "currentStatus");
        if (currentStatus.getLastFollowStatus() == currentStatus.getFollowStatus()) {
            return i;
        }
        if (((currentStatus.getLastFollowStatus() != 2 && currentStatus.getLastFollowStatus() != 1) || (currentStatus.getFollowStatus() != 2 && currentStatus.getFollowStatus() != 1)) && (currentStatus.getLastFollowStatus() != 4 || currentStatus.getFollowStatus() != 0)) {
            if (currentStatus.getFollowStatus() == 2 || currentStatus.getFollowStatus() == 1) {
                i++;
            }
            if (currentStatus.getFollowStatus() == 0) {
                return i - 1;
            }
        }
        return i;
    }
}
