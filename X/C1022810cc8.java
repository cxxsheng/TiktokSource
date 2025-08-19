package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;

/* renamed from: X.0cc8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022810cc8 {
    public static final boolean LIZ(Aweme aweme, String str) {
        String videoId;
        if (aweme == null) {
            return false;
        }
        if (TextUtils.equals(aweme.getAid(), str)) {
            return true;
        }
        Video video = aweme.getVideo();
        if (video != null) {
            videoId = video.getVideoId();
        } else {
            videoId = null;
        }
        if (!TextUtils.equals(videoId, str)) {
            return false;
        }
        return true;
    }
}
