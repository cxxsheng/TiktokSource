package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;

/* renamed from: X.0Uu6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791230Uu6 {
    public static int LIZ(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme = null;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            aweme = videoItemParams.getAweme();
        }
        return C21618419cJ.LJI(aweme);
    }
}
