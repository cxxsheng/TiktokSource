package X;

import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;

/* renamed from: X.0tlS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1682070tlS {
    public static int LIZ(QModel qModel) {
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (videoItemParams.getAweme() != null && !PaymentStatusUtils.INSTANCE.isAwemeChargeContent(videoItemParams.getAweme()) && C1692470u2E.LJII(videoItemParams.getAweme())) {
                return 0;
            }
        }
        return 8;
    }
}
