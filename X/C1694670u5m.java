package X;

import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.payment.perf.lynx.LynxViewPreloadManager;
import com.ss.android.ugc.aweme.payment.qpresenter.payment.FeedPaymentAnnieXCardPresenter;
import com.ss.android.ugc.aweme.payment.util.PaymentTeaPerformance;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0u5m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694670u5m {
    public final /* synthetic */ FeedPaymentAnnieXCardPresenter LIZ;

    public C1694670u5m(FeedPaymentAnnieXCardPresenter feedPaymentAnnieXCardPresenter) {
        this.LIZ = feedPaymentAnnieXCardPresenter;
    }

    public final void LIZIZ(AnnieXLynxView annieXLynxView, String str) {
        Intrinsics.checkNotNullParameter(annieXLynxView, "annieXLynxView");
        Lazy lazy = PaymentTeaPerformance.LIZ;
        TicketEntrance ticketEntrance = TicketEntrance.AUTO_SHOW;
        FeedPaymentAnnieXCardPresenter feedPaymentAnnieXCardPresenter = this.LIZ;
        Aweme aweme = feedPaymentAnnieXCardPresenter.h;
        FeedParam feedParamLJJ = feedPaymentAnnieXCardPresenter.g.LJJ();
        if (str == null) {
            str = this.LIZ.N;
        }
        PaymentTeaPerformance.LJI(ticketEntrance, aweme, feedParamLJJ, "ent_bill", str);
    }

    public final void LIZ(AnnieXLynxView annieXLynxView, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(annieXLynxView, "annieXLynxView");
        if (!this.LIZ.f11545X) {
            if (StringExtKt.isNotNullOrEmpty(str)) {
                LynxViewPreloadManager lynxViewPreloadManager = LynxViewPreloadManager.LIZ;
                if (!LynxViewPreloadManager.LIZLLL.contains(str)) {
                    return;
                }
            } else {
                return;
            }
        }
        this.LIZ.LJLILLLLZI(annieXLynxView, "onShowAfterLoadRecall");
        annieXLynxView.onShow();
    }
}
