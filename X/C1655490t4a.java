package X;

import com.ss.android.ugc.aweme.familiar.feed.api.model.MixGroupStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t4a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1655490t4a {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(Aweme aweme) {
        StoryGroupStruct storyGroup;
        if (C21629519e6.LJJLIIIJLJLI(aweme)) {
            if (aweme != null) {
                storyGroup = aweme.getStoryGroup();
            } else {
                storyGroup = null;
            }
            if (storyGroup instanceof MixGroupStruct) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZ(Aweme aweme) {
        StoryGroupStruct storyGroup;
        if (C21629519e6.LJJLIIIJLJLI(aweme)) {
            if (aweme != null) {
                storyGroup = aweme.getStoryGroup();
            } else {
                storyGroup = null;
            }
            if (storyGroup instanceof MixGroupStruct) {
                StoryGroupStruct storyGroup2 = aweme.getStoryGroup();
                Intrinsics.checkNotNull(storyGroup2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.feed.api.model.MixGroupStruct");
                if (((MixGroupStruct) storyGroup2).getFixedTotalCount()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
