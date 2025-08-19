package X;

import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2;
import com.ss.android.ugc.aweme.payment.util.PaymentStatusUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u2O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1692570u2O extends AbsPreviewListenerPresenterV2 {
    @Override // X.C1CZ5
    public void LJLJJI(C1670160tSF params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2, X.C1348700l5l
    public void LJJIZ() {
        super.LJJIZ();
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2
    public boolean LJJJJIZL() {
        PaymentStatusUtils paymentStatusUtils = PaymentStatusUtils.INSTANCE;
        if (paymentStatusUtils.LJ(this.h) && !paymentStatusUtils.hasAwemePaid(this.h)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.payment.qpresenter.base.AbsPreviewListenerPresenterV2, X.C1348700l5l
    public void LJJJ(VideoItemParams videoItemParams) {
        super.LJJJ(videoItemParams);
    }
}
