package X;

import com.ss.android.ugc.aweme.video.urlselector.VideoResolution;
import java.util.Iterator;

/* renamed from: X.03A7, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03A7 {
    public static VideoResolution LIZ(int i) {
        VideoResolution next;
        Iterator<VideoResolution> it = VideoResolution.getEntries().iterator();
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                int iAbs = Math.abs(i - next.getMinSide());
                do {
                    VideoResolution next2 = it.next();
                    int iAbs2 = Math.abs(i - next2.getMinSide());
                    if (iAbs > iAbs2) {
                        next = next2;
                        iAbs = iAbs2;
                    }
                } while (it.hasNext());
            }
        }
        VideoResolution videoResolution = next;
        if (videoResolution == null) {
            return VideoResolution.VKnown;
        }
        return videoResolution;
    }
}
