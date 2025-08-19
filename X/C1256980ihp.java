package X;

import com.ss.android.ugc.aweme.experiment.NoDidFeedServerOptAB;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;

/* renamed from: X.0ihp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1256980ihp {
    public static boolean LIZ() {
        if (Feed0VVManagerUtils.isFirstInstallAndFirstLaunch().booleanValue() || C1256990ihq.LIZ != 1) {
            String str = C1IIL.LIZ;
            if (!NoDidFeedServerOptAB.LIZ()) {
                return false;
            }
        }
        return true;
    }
}
