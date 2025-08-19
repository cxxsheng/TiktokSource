package X;

import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;

/* renamed from: X.0u2n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1692820u2n {
    public static int LIZ(QModel qModel) {
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (videoItemParams.getAweme() == null || C1693230u3S.LIZ(videoItemParams) || C1692800u2l.LJI(videoItemParams.getAweme()) || PaymentStatusUtils.INSTANCE.isAwemeChargeContent(videoItemParams.getAweme())) {
                return 8;
            }
            if (C1693090u3E.LJIILIIL(videoItemParams.getAweme()) || C1692470u2E.LJ(videoItemParams.getAweme()) || C1693080u3D.LJIILL(videoItemParams.getAweme()) || C1693080u3D.LJIILJJIL(videoItemParams.getAweme()) || C1693080u3D.LJIILIIL(videoItemParams.getAweme())) {
                return 0;
            }
        }
        return 8;
    }
}
