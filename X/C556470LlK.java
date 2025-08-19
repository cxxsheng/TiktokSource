package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LlK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C556470LlK {
    public static boolean LIZ(Aweme aweme, FeedParam feedParams) {
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!Intrinsics.areEqual(C556460LlJ.LIZJ, feedParams) || !Intrinsics.areEqual(C556460LlJ.LIZIZ, aweme)) {
            C556460LlJ.LIZIZ = aweme;
            C556460LlJ.LIZJ = feedParams;
            return false;
        }
        return false;
    }
}
