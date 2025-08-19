package X;

import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02vO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C785902vO {
    public static boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (Intrinsics.areEqual(feedParam.getEventType(), "homepage_familiar") && feedParam.getPageType() == 22) {
            return true;
        }
        return false;
    }
}
