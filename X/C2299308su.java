package X;

import Y.ACListenerS2S1300000_4;
import Y.AObserverS235S0100000_1;
import Y.AObserverS238S0100000_4;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.LVideoHighLight;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08su, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2299308su extends C818150VwQ {
    public FeedItemFragmentVM a;
    public VideoItemParams b;
    public FrameLayout d;
    public boolean e;
    public boolean g;
    public LinearLayout h;
    public boolean i;
    public final C20279914Gs c = new C20279914Gs();
    public final AnimatorSet f = new AnimatorSet();

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.e = false;
        this.f.cancel();
    }

    public final void T() {
        String previousPage;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedParam feedParamP;
        VideoItemParams videoItemParams = this.b;
        if (videoItemParams == null) {
            return;
        }
        Aweme aweme = videoItemParams.getAweme();
        VideoItemParams videoItemParams2 = this.b;
        String eventType = null;
        if (videoItemParams2 != null && (interfaceC1659530tB6 = videoItemParams2.mFeedContext) != null && (feedParamP = interfaceC1659530tB6.getFeedParamP()) != null) {
            previousPage = feedParamP.getPreviousPage();
        } else {
            previousPage = null;
        }
        VideoItemParams videoItemParams3 = this.b;
        if (videoItemParams3 != null) {
            eventType = videoItemParams3.getEventType();
        }
        QContext qContext = getQContext();
        if (qContext != null) {
            qContext.activity();
        }
        C1690980tzp.LIZJ(aweme, eventType, previousPage, false, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p44);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS2S1300000_4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, aweme, this, previousPage, 1));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V() {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2299308su.V():void");
    }

    public final void U(VideoItemParams videoItemParams) {
        if (videoItemParams == null) {
            return;
        }
        C20279914Gs c20279914Gs = videoItemParams.mFeedAllScreenHelper;
        if (c20279914Gs == null) {
            c20279914Gs = this.c;
        }
        c20279914Gs.LJIJJLI(getQContext().context(), videoItemParams.getAweme(), this.d, VideoViewHolder.LJJJZ(videoItemParams), VideoViewHolder.LJJLIIIIJ(videoItemParams), videoItemParams.getEventType());
        V();
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        LVideoBriefStruct lVideoBriefStruct;
        LVideoHighLight lVideoHighLight;
        String str = null;
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        this.b = videoItemParams;
        if (videoItemParams == null) {
            return;
        }
        this.d = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p43);
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p44);
        this.h = linearLayout;
        if (linearLayout != null) {
            linearLayout.setVisibility(4);
        }
        this.i = true;
        TextView textView = (TextView) getQuery().find(R.id.p5d).viewNullable();
        if (textView != null) {
            VideoItemParams videoItemParams2 = this.b;
            if (videoItemParams2 != null && (aweme = videoItemParams2.getAweme()) != null && (lVideoBriefStruct = aweme.lvideoBrief) != null && (lVideoHighLight = lVideoBriefStruct.highLightInfo) != null) {
                str = lVideoHighLight.highlightTitle;
            }
            textView.setText(str);
        }
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        QLiveData<Integer> doAdaptation;
        QLiveData<C2299208st> qLiveData3;
        QLiveData<Boolean> qLiveData4;
        FrameLayout.LayoutParams layoutParams;
        if (this.b == null || fragment == null) {
            return;
        }
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        feedItemFragmentVM.K4.observe(fragment, new AObserverS238S0100000_4(this, 77));
        feedItemFragmentVM.b.observe(fragment, new AObserverS238S0100000_4(this, 78));
        if (this.b != null) {
            if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.p43);
                ViewGroup.LayoutParams layoutParams2 = null;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                }
                if (!(layoutParams2 instanceof FrameLayout.LayoutParams) || (layoutParams = (FrameLayout.LayoutParams) layoutParams2) == null) {
                    layoutParams = new FrameLayout.LayoutParams(-1, -2);
                }
                layoutParams.gravity = 17;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
                }
            }
            VideoItemParams videoItemParams = this.b;
            Intrinsics.checkNotNull(videoItemParams);
            C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
            if (c1025120cfr != null) {
                if (this.a == null) {
                    this.a = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, c1025120cfr);
                }
                FeedItemFragmentVM feedItemFragmentVM2 = this.a;
                if (feedItemFragmentVM2 != null && (qLiveData4 = feedItemFragmentVM2.b) != null) {
                    qLiveData4.observe(c1025120cfr, new AObserverS235S0100000_1(this, 28));
                }
                FeedItemFragmentVM feedItemFragmentVM3 = this.a;
                if (feedItemFragmentVM3 != null && (qLiveData3 = feedItemFragmentVM3.D5) != null) {
                    qLiveData3.observe(c1025120cfr, new AObserverS238S0100000_4(this, 82));
                }
                FeedItemFragmentVM feedItemFragmentVM4 = this.a;
                if (feedItemFragmentVM4 != null && (doAdaptation = feedItemFragmentVM4.getDoAdaptation()) != null) {
                    doAdaptation.observe(c1025120cfr, new AObserverS238S0100000_4(this, 83));
                }
                FeedItemFragmentVM feedItemFragmentVM5 = this.a;
                if (feedItemFragmentVM5 != null && (qLiveData2 = feedItemFragmentVM5.k) != null) {
                    qLiveData2.observe(c1025120cfr, new AObserverS238S0100000_4(this, 85));
                }
            }
        }
        FeedItemFragmentVM feedItemFragmentVM6 = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM6 != null && (qLiveData = feedItemFragmentVM6.j) != null) {
            qLiveData.observe(fragment, new AObserverS238S0100000_4(this, 79));
        }
    }
}
