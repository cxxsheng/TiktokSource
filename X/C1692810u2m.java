package X;

import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;

/* renamed from: X.0u2m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1692810u2m {
    public static int LIZ(QModel qModel) {
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (videoItemParams.getAweme() == null || C1693230u3S.LIZ(videoItemParams) || C1692800u2l.LJI(videoItemParams.getAweme())) {
                return 8;
            }
            PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
            if ((!paymentStatusUtils.hasAwemePaid(videoItemParams.getAweme()) || !C16EO.LJJJJJL(videoItemParams.getAweme())) && !paymentStatusUtils.isPaymentDisable(videoItemParams.getAweme()) && C1693080u3D.LIZLLL(videoItemParams.getAweme()) && paymentStatusUtils.LJ(videoItemParams.getAweme())) {
                return 0;
            }
        }
        return 8;
    }
}
