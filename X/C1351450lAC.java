package X;

import com.ss.android.ugc.aweme.discover.absettings.SearchLongPressPanelExp;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lAC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1351450lAC {
    public static boolean LIZ(FeedParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        String eventType = param.getEventType();
        if (SearchLongPressPanelExp.LIZ()) {
            if (Intrinsics.areEqual(eventType, "general_search") || Intrinsics.areEqual(eventType, "search_result") || Intrinsics.areEqual(eventType, "search_experience")) {
                return true;
            }
            return false;
        }
        return false;
    }
}
