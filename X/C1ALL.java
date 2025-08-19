package X;

import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;

/* renamed from: X.1ALL, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ALL {
    public static boolean LIZ(VideoSegment videoSegment) {
        if (videoSegment == null) {
            return false;
        }
        int i = videoSegment.g;
        int i2 = videoSegment.h;
        if (i > i2) {
            i2 = i;
            i = i2;
        }
        if (i < 1080) {
            if (i2 >= 1920) {
            }
            return true;
        }
        if (i > 1080) {
            return false;
        }
        if (i2 > 1920 || videoSegment.LJFF() >= 35) {
            return false;
        }
        return true;
    }
}
