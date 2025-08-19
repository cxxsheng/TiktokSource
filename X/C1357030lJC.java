package X;

import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lJC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1357030lJC {
    public static final C1357030lJC LIZ = new C1357030lJC();

    public final long LIZ() {
        return ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
    }

    public static long LIZIZ(Aweme aweme) {
        Video video;
        long duration = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration();
        if (duration <= 0) {
            if (aweme != null && (video = aweme.getVideo()) != null && Integer.valueOf(video.getDuration()) != null) {
                Video video2 = aweme.getVideo();
                Intrinsics.checkNotNull(video2);
                if (video2.getDuration() > 0) {
                    Intrinsics.checkNotNull(aweme.getVideo());
                    return r0.getDuration();
                }
                return 1L;
            }
            return 1L;
        }
        return duration;
    }
}
