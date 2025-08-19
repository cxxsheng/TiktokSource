package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.Set;

/* renamed from: X.0UuL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791380UuL {
    public static int LIZ(QModel qModel) {
        VideoItemParams videoItemParams;
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        if (videoItemParams == null) {
            return 8;
        }
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && aweme.getEcomBelowStoreLabel() != null) {
            return 8;
        }
        Set<String> set = C097B.LIZ;
        if (C097B.LIZIZ(videoItemParams.getEventType())) {
            return 8;
        }
        return 0;
    }
}
