package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;

/* renamed from: X.0ton, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1684140ton {
    public static final boolean LIZ(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        Integer num = aweme.horizontalType;
        if (num == null) {
            Video video = aweme.getVideo();
            if (video == null) {
                return false;
            }
            int width = video.getWidth();
            Video video2 = aweme.getVideo();
            if (video2 == null || width < video2.getHeight()) {
                return false;
            }
            return true;
        }
        if (num.intValue() != 1) {
            return false;
        }
        return true;
    }
}
