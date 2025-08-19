package X;

import com.bytedance.android.live.revlink.impl.multianchor.constants.PlayMode;
import com.bytedance.android.live.revlink.impl.multianchor.feed.viewstate.FeedMultiPlayMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21027917Ak {
    public static final PlayMode LIZ(FeedMultiPlayMode feedMultiPlayMode) {
        if (feedMultiPlayMode != null) {
            int i = C21027817Aj.LIZ[feedMultiPlayMode.ordinal()];
            if (i != 1 && i != 2 && i != 3) {
                if (i == 4) {
                    return PlayMode.TEAM_PK;
                }
            } else {
                return PlayMode.PERSONAL_PK;
            }
        }
        return PlayMode.PERSONAL_PK;
    }

    public static final int LIZIZ(C17D6 c17d6) {
        Intrinsics.checkNotNullParameter(c17d6, "<this>");
        if (c17d6 instanceof C21034817Db) {
            return 0;
        }
        if (c17d6 instanceof C17D5) {
            return 1;
        }
        if (c17d6 instanceof C17D4) {
            return 2;
        }
        if (c17d6 instanceof C17D7) {
            return 3;
        }
        throw new NoWhenBranchMatchedException();
    }
}
