package X;

import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YQP, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YQP {
    @JvmStatic
    public static boolean LIZ(BaseFlowFeed feed) {
        Intrinsics.checkNotNullParameter(feed, "feed");
        if (feed.getFeedType() != 6 && feed.getFeedType() != 66667) {
            return false;
        }
        return true;
    }
}
