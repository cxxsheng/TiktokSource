package X;

import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ldm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C551790Ldm {
    @JvmStatic
    public static boolean LIZ(FeedParam feedParam) {
        if (feedParam != null && Intrinsics.areEqual(feedParam.getEventType(), "duet_page")) {
            if (Intrinsics.areEqual(feedParam.getFrom(), "duet_page_duet") || Intrinsics.areEqual(feedParam.getFrom(), "duet_page_sing")) {
                return true;
            }
            return false;
        }
        return false;
    }
}
