package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;

/* renamed from: X.0UuR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791440UuR {
    public static int LIZ(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null || !C405390FoE.LIZIZ(aweme)) {
            return 0;
        }
        return 8;
    }
}
