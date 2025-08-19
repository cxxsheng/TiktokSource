package Y;

import X.AbstractC2396691IlE;
import X.AbstractC2396701IlF;
import X.AnonymousClass1454;
import X.C1020003s3;
import X.C1075890dzk;
import X.C1855830yHi;
import X.C2387591IRu;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.generalvideoscaling.ViewScalingProxyPresenter;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveChatGroupInviteViewHolder;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder.IncentiveChatGroupReceiveViewHolder;

/* loaded from: classes50.dex */
public class AObjectS188S0100000_53 implements Observer {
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
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
        }
    }

    public AObjectS188S0100000_53(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$6(AObjectS188S0100000_53 aObjectS188S0100000_53, Object obj) {
        ((IncentiveChatGroupInviteViewHolder) aObjectS188S0100000_53.l0).J4((C1855830yHi) obj);
    }

    public static final void onChanged$7(AObjectS188S0100000_53 aObjectS188S0100000_53, Object obj) {
        ((IncentiveChatGroupReceiveViewHolder) aObjectS188S0100000_53.l0).I4((C1855830yHi) obj);
    }

    public static final void onChanged$0(AObjectS188S0100000_53 aObjectS188S0100000_53, Object obj) {
        String eventType;
        AbstractC2396701IlF abstractC2396701IlF;
        if (((ViewScalingProxyPresenter) aObjectS188S0100000_53.l0).videoItemParams.fragment.getUserVisibleHint()) {
            AbstractC2396701IlF abstractC2396701IlF2 = ((ViewScalingProxyPresenter) aObjectS188S0100000_53.l0).e;
            if (abstractC2396701IlF2 != null) {
                abstractC2396701IlF2.LJIIIZ();
            }
            AbstractC2396701IlF abstractC2396701IlF3 = ((ViewScalingProxyPresenter) aObjectS188S0100000_53.l0).f;
            if (abstractC2396701IlF3 != null) {
                abstractC2396701IlF3.LJIIIZ();
            }
            AbstractC2396701IlF abstractC2396701IlF4 = ((ViewScalingProxyPresenter) aObjectS188S0100000_53.l0).g;
            if (abstractC2396701IlF4 != null) {
                abstractC2396701IlF4.LJIIIZ();
            }
            ((ViewScalingProxyPresenter) aObjectS188S0100000_53.l0).w.LJIIIZ();
            AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
            VideoItemParams videoItemParams = ((ViewScalingProxyPresenter) aObjectS188S0100000_53.l0).videoItemParams;
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            } else {
                eventType = null;
            }
            if (anonymousClass1454.LJIIJJI(((ViewScalingProxyPresenter) aObjectS188S0100000_53.l0).h, eventType) && (abstractC2396701IlF = ((ViewScalingProxyPresenter) aObjectS188S0100000_53.l0).f9953J) != null) {
                abstractC2396701IlF.LJIIIZ();
            }
        }
    }

    public static final void onChanged$1(AObjectS188S0100000_53 aObjectS188S0100000_53, Object obj) {
        VideoItemParams videoItemParams;
        BaseFeedPlayerView baseFeedPlayerView;
        View videoView;
        String eventType;
        AbstractC2396701IlF abstractC2396701IlF;
        if (C1020003s3.LIZ(((C1075890dzk) obj).LIZ, "on_page_selected") && (videoItemParams = ((ViewScalingProxyPresenter) aObjectS188S0100000_53.l0).videoItemParams) != null && (baseFeedPlayerView = videoItemParams.mBaseFeedPlayerView) != null && (videoView = baseFeedPlayerView.getVideoView()) != null) {
            ViewScalingProxyPresenter viewScalingProxyPresenter = (ViewScalingProxyPresenter) aObjectS188S0100000_53.l0;
            AbstractC2396701IlF abstractC2396701IlF2 = viewScalingProxyPresenter.e;
            if (abstractC2396701IlF2 != null) {
                abstractC2396701IlF2.LJII();
            }
            AbstractC2396701IlF abstractC2396701IlF3 = viewScalingProxyPresenter.f;
            if (abstractC2396701IlF3 != null) {
                abstractC2396701IlF3.LJII();
            }
            AbstractC2396701IlF abstractC2396701IlF4 = viewScalingProxyPresenter.g;
            if (abstractC2396701IlF4 != null) {
                abstractC2396701IlF4.LJII();
            }
            viewScalingProxyPresenter.w.LJII();
            AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
            VideoItemParams videoItemParams2 = viewScalingProxyPresenter.videoItemParams;
            if (videoItemParams2 != null) {
                eventType = videoItemParams2.getEventType();
            } else {
                eventType = null;
            }
            if (anonymousClass1454.LJIIJJI(viewScalingProxyPresenter.h, eventType) && (abstractC2396701IlF = viewScalingProxyPresenter.f9953J) != null) {
                abstractC2396701IlF.LJII();
            }
            C2387591IRu.LJ(17, videoView);
        }
    }

    public static final void onChanged$2(AObjectS188S0100000_53 aObjectS188S0100000_53, Object obj) {
        BaseFeedPlayerView baseFeedPlayerView;
        View videoView;
        if (obj == null) {
            AbstractC2396701IlF abstractC2396701IlF = ((ViewScalingProxyPresenter) aObjectS188S0100000_53.l0).f9953J;
            if (abstractC2396701IlF != null) {
                abstractC2396701IlF.LJIIJ();
            }
            ((ViewScalingProxyPresenter) aObjectS188S0100000_53.l0).f9953J = null;
            return;
        }
        ViewScalingProxyPresenter viewScalingProxyPresenter = (ViewScalingProxyPresenter) aObjectS188S0100000_53.l0;
        if (viewScalingProxyPresenter.E == null) {
            viewScalingProxyPresenter.E = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewScalingProxyPresenter.d, R.id.p5a);
        }
        ViewScalingProxyPresenter viewScalingProxyPresenter2 = (ViewScalingProxyPresenter) aObjectS188S0100000_53.l0;
        View view = viewScalingProxyPresenter2.E;
        if (view == null) {
            return;
        }
        VideoItemParams videoItemParams = viewScalingProxyPresenter2.videoItemParams;
        if (videoItemParams != null && (baseFeedPlayerView = videoItemParams.mBaseFeedPlayerView) != null && (videoView = baseFeedPlayerView.getVideoView()) != null && videoView.getTop() != view.getTop()) {
            view.setTop(videoView.getTop());
        }
        viewScalingProxyPresenter2.Z();
        viewScalingProxyPresenter2.Y();
    }

    public static final void onChanged$3(AObjectS188S0100000_53 aObjectS188S0100000_53, Object obj) {
        String eventType;
        AbstractC2396691IlE abstractC2396691IlE;
        if (((com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter) aObjectS188S0100000_53.l0).videoItemParams.fragment.getUserVisibleHint()) {
            AbstractC2396691IlE abstractC2396691IlE2 = ((com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter) aObjectS188S0100000_53.l0).e;
            if (abstractC2396691IlE2 != null) {
                abstractC2396691IlE2.onResume();
            }
            AbstractC2396691IlE abstractC2396691IlE3 = ((com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter) aObjectS188S0100000_53.l0).f;
            if (abstractC2396691IlE3 != null) {
                abstractC2396691IlE3.onResume();
            }
            AbstractC2396691IlE abstractC2396691IlE4 = ((com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter) aObjectS188S0100000_53.l0).g;
            if (abstractC2396691IlE4 != null) {
                abstractC2396691IlE4.onResume();
            }
            ((com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter) aObjectS188S0100000_53.l0).v.onResume();
            AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
            VideoItemParams videoItemParams = ((com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter) aObjectS188S0100000_53.l0).videoItemParams;
            if (videoItemParams != null) {
                eventType = videoItemParams.getEventType();
            } else {
                eventType = null;
            }
            if (anonymousClass1454.LJIIJJI(((com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter) aObjectS188S0100000_53.l0).h, eventType) && (abstractC2396691IlE = ((com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter) aObjectS188S0100000_53.l0).I) != null) {
                abstractC2396691IlE.onResume();
            }
        }
    }

    public static final void onChanged$4(AObjectS188S0100000_53 aObjectS188S0100000_53, Object obj) {
        VideoItemParams videoItemParams;
        BaseFeedPlayerView baseFeedPlayerView;
        View videoView;
        String eventType;
        AbstractC2396691IlE abstractC2396691IlE;
        if (C1020003s3.LIZ(((C1075890dzk) obj).LIZ, "on_page_selected") && (videoItemParams = ((com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter) aObjectS188S0100000_53.l0).videoItemParams) != null && (baseFeedPlayerView = videoItemParams.mBaseFeedPlayerView) != null && (videoView = baseFeedPlayerView.getVideoView()) != null) {
            com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter viewScalingProxyPresenter = (com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter) aObjectS188S0100000_53.l0;
            AbstractC2396691IlE abstractC2396691IlE2 = viewScalingProxyPresenter.e;
            if (abstractC2396691IlE2 != null) {
                abstractC2396691IlE2.LJI();
            }
            AbstractC2396691IlE abstractC2396691IlE3 = viewScalingProxyPresenter.f;
            if (abstractC2396691IlE3 != null) {
                abstractC2396691IlE3.LJI();
            }
            AbstractC2396691IlE abstractC2396691IlE4 = viewScalingProxyPresenter.g;
            if (abstractC2396691IlE4 != null) {
                abstractC2396691IlE4.LJI();
            }
            viewScalingProxyPresenter.v.LJI();
            AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
            VideoItemParams videoItemParams2 = viewScalingProxyPresenter.videoItemParams;
            if (videoItemParams2 != null) {
                eventType = videoItemParams2.getEventType();
            } else {
                eventType = null;
            }
            if (anonymousClass1454.LJIIJJI(viewScalingProxyPresenter.h, eventType) && (abstractC2396691IlE = viewScalingProxyPresenter.I) != null) {
                abstractC2396691IlE.LJI();
            }
            C2387591IRu.LJ(17, videoView);
        }
    }

    public static final void onChanged$5(AObjectS188S0100000_53 aObjectS188S0100000_53, Object obj) {
        BaseFeedPlayerView baseFeedPlayerView;
        View videoView;
        if (obj == null) {
            AbstractC2396691IlE abstractC2396691IlE = ((com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter) aObjectS188S0100000_53.l0).I;
            if (abstractC2396691IlE != null) {
                abstractC2396691IlE.LJIIIIZZ();
            }
            ((com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter) aObjectS188S0100000_53.l0).I = null;
            return;
        }
        com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter viewScalingProxyPresenter = (com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter) aObjectS188S0100000_53.l0;
        if (viewScalingProxyPresenter.D == null) {
            viewScalingProxyPresenter.D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewScalingProxyPresenter.d, R.id.p5a);
        }
        com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter viewScalingProxyPresenter2 = (com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.ViewScalingProxyPresenter) aObjectS188S0100000_53.l0;
        View view = viewScalingProxyPresenter2.D;
        if (view == null) {
            return;
        }
        VideoItemParams videoItemParams = viewScalingProxyPresenter2.videoItemParams;
        if (videoItemParams != null && (baseFeedPlayerView = videoItemParams.mBaseFeedPlayerView) != null && (videoView = baseFeedPlayerView.getVideoView()) != null && videoView.getTop() != view.getTop()) {
            view.setTop(videoView.getTop());
        }
        viewScalingProxyPresenter2.a0();
        viewScalingProxyPresenter2.Z();
    }
}
