package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.recommenduser.util.RecUserTrigger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13x6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20218513x6 {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedRecUserCard_");
        sb.append(RecUserTrigger.EMPTY_PAGE);
        LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("FeedRecUserCard_");
        sb2.append(RecUserTrigger.EMPTY_UNREAD_DATA);
        LIZIZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("FeedRecUserCard_");
        sb3.append(RecUserTrigger.EMPTY_HISTORY_DATA);
        LIZJ = StringBuilderCache.release(sb3);
    }

    public static String LIZ(RecUserTrigger trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        int i = C20218313x4.LIZ[trigger.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return LIZJ;
                }
                throw new NoWhenBranchMatchedException();
            }
            return LIZIZ;
        }
        return LIZ;
    }
}
