package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.services.share_story.abs.ShareStoryNewArchV2SupportedVideoTypes;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L84, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L84 {
    public static final boolean LIZ(Aweme aweme) {
        VideoUrlModel playAddr;
        String originUri;
        String aid;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Video video = aweme.getVideo();
        if (video != null && (playAddr = video.getPlayAddr()) != null && (originUri = playAddr.getOriginUri()) != null && originUri.length() > 0 && (aid = aweme.getAid()) != null && aid.length() > 0 && ShareStoryNewArchV2SupportedVideoTypes.INSTANCE.isSupported(aweme) && !C21629519e6.LJJJJZI(aweme)) {
            return true;
        }
        return false;
    }
}
