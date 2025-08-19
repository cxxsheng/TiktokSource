package Y;

import X.AbstractC2396701IlF;
import X.AnonymousClass1454;
import X.C1855830yHi;
import X.C19MZ;
import androidx.lifecycle.Observer;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosScaleService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.ViewScalingProxyPresenter;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.IncentiveChatGroupInviteCellUI;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.celllogic.IncentiveChatGroupReceiveCellUI;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public class AObserverS279S0100000_53 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    public AObserverS279S0100000_53(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$1(AObserverS279S0100000_53 aObserverS279S0100000_53, Object obj) {
        ((IncentiveChatGroupInviteCellUI) aObserverS279S0100000_53.l0).updateByRelationData((C1855830yHi) obj);
    }

    public static final void onChanged$2(AObserverS279S0100000_53 aObserverS279S0100000_53, Object obj) {
        ((IncentiveChatGroupReceiveCellUI) aObserverS279S0100000_53.l0).updateByRelationData((C1855830yHi) obj);
    }

    public static final void onChanged$0(AObserverS279S0100000_53 aObserverS279S0100000_53, Object it) {
        String eventType;
        AbstractC2396701IlF abstractC2396701IlF;
        Intrinsics.checkNotNullParameter(it, "it");
        String aid = ((ViewScalingProxyPresenter) aObserverS279S0100000_53.l0).videoItemParams.getAweme().getAid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("configuration Changed  with :");
        sb.append(it);
        C19MZ.LIZ(aid, StringBuilderCache.release(sb));
        if (!IPadCommonServiceDelegate.INSTANCE.isPad()) {
            ViewScalingProxyPresenter viewScalingProxyPresenter = (ViewScalingProxyPresenter) aObserverS279S0100000_53.l0;
            viewScalingProxyPresenter.j = 0;
            viewScalingProxyPresenter.i = 0;
        }
        if (PhotosScaleService.INSTANCE.isFlexibleScreen(QPresenterKt.getContext((ViewScalingProxyPresenter) aObserverS279S0100000_53.l0))) {
            ViewScalingProxyPresenter viewScalingProxyPresenter2 = (ViewScalingProxyPresenter) aObserverS279S0100000_53.l0;
            AbstractC2396701IlF abstractC2396701IlF2 = viewScalingProxyPresenter2.e;
            if (abstractC2396701IlF2 != null) {
                abstractC2396701IlF2.LJIILJJIL = 2.14748365E9f;
            }
            AbstractC2396701IlF abstractC2396701IlF3 = viewScalingProxyPresenter2.f;
            if (abstractC2396701IlF3 != null) {
                abstractC2396701IlF3.LJIILJJIL = 2.14748365E9f;
            }
            AbstractC2396701IlF abstractC2396701IlF4 = viewScalingProxyPresenter2.g;
            if (abstractC2396701IlF4 != null) {
                abstractC2396701IlF4.LJIILJJIL = 2.14748365E9f;
            }
            viewScalingProxyPresenter2.w.LJIILJJIL = 2.14748365E9f;
            AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
            VideoItemParams videoItemParams = viewScalingProxyPresenter2.videoItemParams;
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            } else {
                eventType = null;
            }
            if (anonymousClass1454.LJIIJJI(viewScalingProxyPresenter2.h, eventType) && (abstractC2396701IlF = viewScalingProxyPresenter2.f9953J) != null) {
                abstractC2396701IlF.LJIILJJIL = 2.14748365E9f;
            }
        }
        ViewScalingProxyPresenter viewScalingProxyPresenter3 = (ViewScalingProxyPresenter) aObserverS279S0100000_53.l0;
        viewScalingProxyPresenter3.f9954m = 0;
        viewScalingProxyPresenter3.n = 0;
        viewScalingProxyPresenter3.o = 0;
        viewScalingProxyPresenter3.p = 0.0d;
        viewScalingProxyPresenter3.q = 0.0d;
        viewScalingProxyPresenter3.r = 0;
    }
}
