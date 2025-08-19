package X;

import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u09, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1691180u09 extends AbstractC1691150u06 implements C1CZ5 {
    public InterfaceC1685090tqK e;
    public final Set<InterfaceC1691190u0A> f;

    @Override // X.C1CZ5
    public final void LJI(Long l) {
    }

    @Override // X.C1CZ5
    public final void LJIJI() {
    }

    @Override // X.C1CZ5
    public final void LJLJJI(C1670160tSF params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public final void LIZJ() {
        InterfaceC1685090tqK interfaceC1685090tqK = this.e;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.LJJII(this);
        }
        this.e = null;
        this.b = null;
        this.c = null;
        this.d = null;
    }

    @Override // X.C1CZ5
    public final void LJFF(C1694220u53 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1CZ5
    public final void LJII(C960790b06 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1CZ5
    public final void LJIILJJIL(C1695330u6q paymentData) {
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
    }

    @Override // X.C1CZ5
    public final void LJJ(C1694230u54 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1CZ5
    public final void LJJI(C1694220u53 params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.C1CZ5
    public final void LJJJLZIJ(C964790b6Y params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1691180u09(IFeedBottomBtnAbility feedBottomActionAbility) {
        super(feedBottomActionAbility);
        Intrinsics.checkNotNullParameter(feedBottomActionAbility, "feedBottomActionAbility");
        this.f = new LinkedHashSet();
    }

    @Override // X.C1CZ5
    public final void LJIIJ(C960800b07 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator<InterfaceC1691190u0A> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().LJIIJ(params);
        }
    }

    @Override // X.C1CZ5
    public final void LJIILIIL(C1684710tpi params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator<InterfaceC1691190u0A> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().LJIIJJI(params);
        }
    }

    @Override // X.AbstractC1691150u06
    public final void LIZIZ(QContext qContext, VideoItemParams videoItemParams, Aweme aweme) {
        String paymentEntranceKey;
        IPaymentService iPaymentServiceLJIILJJIL;
        FeedParam feedParamLJJ;
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.LIZIZ(qContext, videoItemParams, aweme);
        VideoItemParams videoItemParams2 = this.c;
        InterfaceC1685090tqK interfaceC1685090tqKLJI = null;
        if (videoItemParams2 != null && (feedParamLJJ = videoItemParams2.LJJ()) != null) {
            paymentEntranceKey = feedParamLJJ.getPaymentEntranceKey();
        } else {
            paymentEntranceKey = null;
        }
        Aweme aweme2 = this.b;
        if (aweme2 != null) {
            if (paymentEntranceKey != null && (iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL()) != null) {
                interfaceC1685090tqKLJI = iPaymentServiceLJIILJJIL.LJI(aweme2.getAid(), paymentEntranceKey);
            }
            this.e = interfaceC1685090tqKLJI;
            if (interfaceC1685090tqKLJI == null) {
                ALog.i("PreviewProgressBottomActionAbility", "asyncbind get paymentBusinessManager: return cuz no paymentBusinessManager");
                return;
            }
        }
        InterfaceC1685090tqK interfaceC1685090tqK = this.e;
        if (interfaceC1685090tqK != null) {
            interfaceC1685090tqK.LIZLLL(this);
        }
    }
}
