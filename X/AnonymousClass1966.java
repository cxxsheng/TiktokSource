package X;

import Y.AObjectS181S0100000_44;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.button.FeedAdDualButtonView;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1966, reason: invalid class name */
/* loaded from: classes40.dex */
public final class AnonymousClass1966 extends BaseAdFeedComponent {
    public FeedAdDualButtonView A;
    public C1567830qnC B;
    public final AObjectS181S0100000_44 C;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.DUAL_BUTTON;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        C1673830tYA<Long> c1673830tYA;
        super.LJJJJL();
        C1567830qnC c1567830qnC = this.B;
        if (c1567830qnC != null && (c1673830tYA = c1567830qnC.b) != null) {
            c1673830tYA.removeObserver(this.C);
        }
        FeedAdDualButtonView feedAdDualButtonView = this.A;
        if (feedAdDualButtonView != null) {
            RunnableC923103cQ runnableC923103cQ = feedAdDualButtonView.j;
            if (runnableC923103cQ != null) {
                TimonTransmit.android_view_View_removeCallbacks(feedAdDualButtonView, runnableC923103cQ);
            }
            RunnableC1357040lJD runnableC1357040lJD = feedAdDualButtonView.k;
            if (runnableC1357040lJD != null) {
                TimonTransmit.android_view_View_removeCallbacks(feedAdDualButtonView, runnableC1357040lJD);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        FeedAdDualButtonView feedAdDualButtonView = this.A;
        if (feedAdDualButtonView != null) {
            feedAdDualButtonView.setVisibility(8);
            feedAdDualButtonView.LIZLLL();
        }
        FeedAdDualButtonView feedAdDualButtonView2 = this.A;
        if (feedAdDualButtonView2 != null) {
            RunnableC923103cQ runnableC923103cQ = feedAdDualButtonView2.j;
            if (runnableC923103cQ != null) {
                TimonTransmit.android_view_View_removeCallbacks(feedAdDualButtonView2, runnableC923103cQ);
            }
            RunnableC1357040lJD runnableC1357040lJD = feedAdDualButtonView2.k;
            if (runnableC1357040lJD != null) {
                TimonTransmit.android_view_View_removeCallbacks(feedAdDualButtonView2, runnableC1357040lJD);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        super.LJJJJJL();
        FeedAdDualButtonView feedAdDualButtonView = this.A;
        if (feedAdDualButtonView != null) {
            Aweme aweme = this.a.getAweme();
            int i = 0;
            if ((aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ2.getButtonStyle() == 4) || 0 != 0 || (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getButtonStyle() == 3)) {
                if (!feedAdDualButtonView.LIZLLL()) {
                    i = 8;
                }
                feedAdDualButtonView.setVisibility(i);
            } else {
                feedAdDualButtonView.setVisibility(8);
                feedAdDualButtonView.LIZLLL();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() throws Resources.NotFoundException {
        Fragment fragment;
        ViewStub viewStub;
        C1673830tYA<Long> c1673830tYA;
        super.LJJIJLIJ();
        final Aweme aweme = this.a.getAweme();
        if (aweme == null || (fragment = this.a.getFragment()) == null || (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id._4rl_res_0x7f0ac76d)) == null) {
            return;
        }
        AnonymousClass1967 anonymousClass1967 = new AnonymousClass1967();
        Context context = this.a.getContext();
        C21615119bm adViewController = this.a.LIZLLL();
        C08P3 c08p3 = new C08P3() { // from class: X.194J
            @Override // X.C08P3
            public final void LIZ(int i) {
                AdOpenUtilsService.LIZ().LIZLLL(this.LIZ.a.getContext(), aweme, this.LIZ.a.LIZLLL(), i, this.LIZ.a.LJ());
            }
        };
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adViewController, "adViewController");
        anonymousClass1967.LIZ = context;
        anonymousClass1967.LIZIZ = aweme;
        anonymousClass1967.LIZJ = adViewController;
        anonymousClass1967.LIZLLL = c08p3;
        viewStub.setLayoutResource(R.layout.__res_0x7f0d1f75);
        View viewInflate = viewStub.inflate();
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ad.button.FeedAdDualButtonView");
        FeedAdDualButtonView feedAdDualButtonView = (FeedAdDualButtonView) viewInflate;
        this.A = feedAdDualButtonView;
        if (feedAdDualButtonView != null) {
            feedAdDualButtonView.LIZIZ(anonymousClass1967);
        }
        C1567830qnC c1567830qnC = null;
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ != null) {
            viewModelProviderLIZ.get(C1673220tXB.class);
        }
        ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(fragment, null, true);
        if (viewModelProviderLIZ2 != null) {
            c1567830qnC = (C1567830qnC) viewModelProviderLIZ2.get(C1567830qnC.class);
        }
        this.B = c1567830qnC;
        if (c1567830qnC != null && (c1673830tYA = c1567830qnC.b) != null) {
            c1673830tYA.observe(fragment, this.C, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass1966(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.C = new AObjectS181S0100000_44(this, 242);
    }
}
