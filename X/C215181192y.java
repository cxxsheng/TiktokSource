package X;

import Y.ACallableS11S2100000_44;
import Y.ACallableS14S1100000_23;
import Y.ACallableS431S0100000_44;
import Y.AContinuationS678S0100000_33;
import Y.AObserverS238S0100000_4;
import Y.AObserverS263S0100000_33;
import Y.AObserverS272S0100000_44;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.exp.AdComponentViewLeakFixV1;
import com.ss.android.ugc.aweme.ad.base.lifecycle.feed.AdFeedUIControlVM;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.commercialize.abtest.AdDisableUnusedTraceExp;
import com.ss.android.ugc.aweme.commercialize.abtest.AdVideoResetDescContainerAB;
import com.ss.android.ugc.aweme.commercialize.crash.CommercializeCrashDataManagerServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentCore;
import com.ss.android.ugc.aweme.commercialize.feed.IFeedAdComponentPreloadProvider;
import com.ss.android.ugc.aweme.commercialize.feed.client.AdQuickSlideServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.exp.CleanBottomViewSwitch;
import com.ss.android.ugc.aweme.commercialize.feed.exp.FeedAdCommonVideoVMDisable;
import com.ss.android.ugc.aweme.commercialize.feed.exp.UpdatePlayPositionFixExp;
import com.ss.android.ugc.aweme.commercialize.feed.exp.UpdateProgressTaskReplaceExp;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadStage;
import com.ss.android.ugc.aweme.commercialize.service.AdViewTagService;
import com.ss.android.ugc.aweme.commercialize.service.IAdPreloadViewProvider;
import com.ss.android.ugc.aweme.commercialize.service.IAdQuickSlideService;
import com.ss.android.ugc.aweme.commercialize.service.IAdViewTagService;
import com.ss.android.ugc.aweme.commercialize.utils.AdCardTraceLogger;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.TrueViewPlayRecorder;
import com.ss.android.ugc.aweme.experiment.EnableAdViewsPreloadAB;
import com.ss.android.ugc.aweme.experiment.EnableAdViewsPreloadABV2;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.experiment.FeedDetailAdSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.PkgInfos;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.playable.PlayableLandPageConfig;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.AutoNextViewModel;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.ui.PenetrateTouchRelativeLayout;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.landpage.AdLandpagePlayerService;
import com.ss.android.ugc.aweme.playable.PlayableServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.192y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C215181192y implements InterfaceC1668730tPw {
    public static final String LJJIJLIJ = C215181192y.class.getSimpleName();
    public final IFeedViewHolder LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final Fragment LIZLLL;
    public Aweme LJ;
    public LinearLayout LJFF;
    public FrameLayout LJI;
    public LinearLayout LJII;
    public View LJIIIIZZ;
    public final AdFeedComponentCore LJIIIZ;
    public PenetrateTouchRelativeLayout LJIIJ;
    public C1318760kJT LJIIJJI;
    public final Context LJIIL;
    public final C21615119bm LJIILIIL;
    public Fragment LJIILJJIL;
    public FeedItemFragmentVM LJIILL;
    public final TransmitHandler LJIILLIIL;
    public RunnableC21400318iE LJIIZILJ;
    public String LJIJ;
    public String LJIJI;
    public String LJIJJ;
    public View LJIJJLI;
    public C21401018iL LJIL;
    public AdFeedUIControlVM LJJ;
    public C195J LJJI;
    public C21401218iN LJJIFFI;
    public C1673740tY1 LJJII;
    public long LJJIII;
    public boolean LJJIIJ;
    public RunnableC19818812Zj LJJIIJZLJL;
    public final AObserverS238S0100000_4 LJJIIZ;
    public InterfaceC21402018iV LJJIIZI;
    public InterfaceC1564960qiZ LJJIJ;
    public final C988703n0 LJJIJIIJI;
    public final AObserverS263S0100000_33 LJJIJIIJIL;
    public JSONObject LJJIJIL;
    public AObserverS272S0100000_44 LJJIJL;

    @Override // X.InterfaceC1668730tPw
    public final C21615119bm LIZLLL() {
        return this.LJIILIIL;
    }

    @Override // X.InterfaceC1668730tPw
    public final void LLLJL() {
        this.LJIILIIL.LLLJL();
    }

    @Override // X.InterfaceC1668730tPw
    public final void LLLLIILLL() {
        C21403518ik.LIZ.getClass();
        C21403518ik.LIZLLL = false;
    }

    @Override // X.InterfaceC1668730tPw
    public final void onHolderPause() {
        RunnableC19818812Zj runnableC19818812Zj = RunnableC19818812Zj.a;
        this.LJIILLIIL.postDelayed(runnableC19818812Zj, 1000L);
        this.LJJIIJZLJL = runnableC19818812Zj;
    }

    @Override // X.InterfaceC1668730tPw
    public final void LIZ() {
        C21401018iL c21401018iL;
        QArchLiveData<Integer> qArchLiveData;
        if (!FeedAdCommonVideoVMDisable.LIZ() && (c21401018iL = this.LJIL) != null && (qArchLiveData = c21401018iL.a) != null) {
            qArchLiveData.setValue(2);
        }
    }

    @Override // X.InterfaceC1668730tPw
    public final void LIZJ() {
        C21401018iL c21401018iL;
        QArchLiveData<Integer> qArchLiveData;
        if (!FeedAdCommonVideoVMDisable.LIZ() && (c21401018iL = this.LJIL) != null && (qArchLiveData = c21401018iL.a) != null) {
            qArchLiveData.setValue(3);
        }
    }

    @Override // X.InterfaceC1668730tPw
    public final void LLLL() {
        QLiveData<Boolean> qLiveData;
        C1318760kJT c1318760kJT = this.LJIIJJI;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(null, "ad_on_fragment_pager_resume");
        }
        FeedItemFragmentVM feedItemFragmentVM = this.LJIILL;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.f10065Y) != null) {
            qLiveData.setValue(Boolean.TRUE);
        }
        C1069410dpI.LIZ = true;
    }

    @Override // X.InterfaceC1668730tPw
    public final void LLLLII() {
        AnonymousClass1911 anonymousClass1911;
        MutableLiveData<Pair<Boolean, Boolean>> mutableLiveData;
        C21401218iN c21401218iN = this.LJJIFFI;
        if (c21401218iN != null && (anonymousClass1911 = c21401218iN.LJII) != null && (mutableLiveData = anonymousClass1911.g) != null) {
            mutableLiveData.setValue(new Pair<>(Boolean.FALSE, Boolean.TRUE));
        }
    }

    @Override // X.InterfaceC1668730tPw
    public final void LLLLIIIILLL() {
        boolean zLJJJLIIL = CommonAdDataBaseUtils.LJJJLIIL(this.LJ);
        if (!C1975207hj.LIZ(this.LJ) && zLJJJLIIL) {
            DmtToast.makeNegativeToast(this.LJIIL, R.string.__res_0x7f110287).show();
        }
    }

    @Override // X.InterfaceC1668730tPw
    public final void LLLLIIL() {
        EventBusWrapper.unregister(this);
        this.LJJIIJ = false;
        C21401218iN c21401218iN = this.LJJIFFI;
        if (c21401218iN != null) {
            c21401218iN.LIZIZ();
        }
        C1552580qOb.LIZJ(hashCode());
    }

    @Override // X.InterfaceC1668730tPw
    public final void LLLLIL() {
        AnonymousClass1911 anonymousClass1911;
        MutableLiveData<Boolean> mutableLiveData;
        C21401218iN c21401218iN = this.LJJIFFI;
        if (c21401218iN != null && (anonymousClass1911 = c21401218iN.LJII) != null && (mutableLiveData = anonymousClass1911.h) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC1668730tPw
    public final void doAdaptation() {
        C1673740tY1 c1673740tY1;
        C1673830tYA<Object> c1673830tYA;
        C21401218iN c21401218iN = this.LJJIFFI;
        if (c21401218iN != null && (c1673740tY1 = c21401218iN.LJFF) != null && (c1673830tYA = c1673740tY1.a) != null) {
            c1673830tYA.setValue(null);
        }
    }

    @Override // X.InterfaceC1668730tPw
    public final void onHolderResume() {
        if (((Boolean) UpdatePlayPositionFixExp.LIZ.getValue()).booleanValue()) {
            RunnableC19818812Zj runnableC19818812Zj = this.LJJIIJZLJL;
            if (runnableC19818812Zj != null) {
                QmiHandler.removeCallbacks2(this.LJIILLIIL, runnableC19818812Zj);
            }
            this.LJJIIJZLJL = null;
        }
        C1069410dpI.LIZ = true;
    }

    @Override // X.InterfaceC1668730tPw
    public final void onRecycle() {
        if (AdComponentViewLeakFixV1.LIZ()) {
            C21401218iN c21401218iN = this.LJJIFFI;
            if (c21401218iN != null) {
                c21401218iN.LIZLLL();
            }
            this.LJJIIZI = new C21402918ie();
            this.LJJIJ = new InterfaceC1564960qiZ() { // from class: X.1933
                @Override // X.InterfaceC1564960qiZ
                public final void LIZ(int i) {
                }

                @Override // X.InterfaceC1564960qiZ
                public final /* synthetic */ void LIZIZ() {
                }
            };
            this.LJIJJLI = null;
        }
    }

    @Override // X.InterfaceC1668730tPw
    public final void onReplay() {
        C21401018iL c21401018iL;
        QArchLiveData<Integer> qArchLiveData;
        if (!FeedAdCommonVideoVMDisable.LIZ() && (c21401018iL = this.LJIL) != null && (qArchLiveData = c21401018iL.a) != null) {
            qArchLiveData.setValue(7);
        }
    }

    @Override // X.InterfaceC1668730tPw
    public final void onResume() {
        QLiveData<Boolean> qLiveData;
        C1318760kJT c1318760kJT = this.LJIIJJI;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(null, "ad_on_fragment_resume");
        }
        FeedItemFragmentVM feedItemFragmentVM = this.LJIILL;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.f10064X) != null) {
            qLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC1668730tPw
    public final void LJFF() throws JSONException {
        QLiveData<Boolean> qLiveData;
        if (this.LJ != null) {
            C10787043q.LIZ(this.LJI);
            C1318760kJT c1318760kJT = this.LJIIJJI;
            if (c1318760kJT != null) {
                c1318760kJT.bl1(Boolean.TRUE, "update_ad_user_follow_ui");
            }
            FeedItemFragmentVM feedItemFragmentVM = this.LJIILL;
            if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.w) != null) {
                qLiveData.setValue(Boolean.TRUE);
            }
        }
        Aweme aweme = this.LJ;
        if (aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null) {
            C1544440qBT.LIZIZ(this.LJIIL);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0022 A[PHI: r2
      0x0022: PHI (r2v3 boolean) = (r2v1 boolean), (r2v4 boolean) binds: [B:18:0x002f, B:12:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    @Override // X.InterfaceC1668730tPw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LLLLIILL() {
        /*
            r4 = this;
            X.18iN r2 = r4.LJJIFFI
            r3 = 0
            if (r2 == 0) goto L32
            java.lang.String r1 = "AdFeedLifecycleDelegate"
            java.lang.String r0 = "onShowAdLayout"
            com.ss.android.ugc.aweme.ad.base.log.AdALogHelper.LJIIIIZZ(r1, r0)
            X.1911 r0 = r2.LJII
            if (r0 == 0) goto L19
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.e
            if (r1 == 0) goto L19
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
        L19:
            X.1911 r1 = r2.LJII
            if (r1 == 0) goto L2e
            boolean r0 = r1.f
            r2 = 1
            if (r0 != r2) goto L2e
        L22:
            r1.f = r3
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r1.e
            if (r1 == 0) goto L2d
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r1.setValue(r0)
        L2d:
            return r2
        L2e:
            r2 = 0
            if (r1 == 0) goto L2d
            goto L22
        L32:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C215181192y.LLLLIILL():boolean");
    }

    @Override // X.InterfaceC1668730tPw
    public final void onPlayCompleted() {
        QArchLiveData<Integer> qArchLiveData;
        QArchLiveData qArchLiveData2;
        if (!FeedAdCommonVideoVMDisable.LIZ()) {
            C21401018iL c21401018iL = this.LJIL;
            if (c21401018iL != null && (qArchLiveData2 = c21401018iL.c) != null) {
                qArchLiveData2.setValue(Long.valueOf(C1357030lJC.LIZ.LIZ()));
            }
            C21401018iL c21401018iL2 = this.LJIL;
            if (c21401018iL2 != null && (qArchLiveData = c21401018iL2.a) != null) {
                qArchLiveData.setValue(4);
            }
        }
    }

    @Override // X.InterfaceC1668730tPw
    public final void LLLLILI() {
        C890720YqB c890720YqBLJIIJJI;
        int videoLength;
        Video video;
        C21401018iL c21401018iL;
        QArchLiveData qArchLiveData;
        if (!FeedAdCommonVideoVMDisable.LIZ() && (c21401018iL = this.LJIL) != null && (qArchLiveData = c21401018iL.c) != null) {
            qArchLiveData.setValue(Long.valueOf(C1357030lJC.LIZ.LIZ()));
        }
        Aweme aweme = this.LJ;
        String aid = null;
        if (aweme != null && aweme.getVideo() != null && CommonAdDataBaseUtils.LJJJJJL(this.LIZIZ) && (c890720YqBLJIIJJI = CommercialFlowFeedService.LIZ().LJIIJJI()) != null) {
            Aweme aweme2 = this.LJ;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            }
            long jLIZ = C1357030lJC.LIZ.LIZ();
            Aweme aweme3 = this.LJ;
            if (aweme3 != null && (video = aweme3.getVideo()) != null) {
                videoLength = video.getVideoLength();
            } else {
                videoLength = 0;
            }
            c890720YqBLJIIJJI.LJII(videoLength, jLIZ, aid);
        }
    }

    @Override // X.InterfaceC1668730tPw
    public final void unbind() {
        this.LJJIIJ = false;
        C21401218iN c21401218iN = this.LJJIFFI;
        if (c21401218iN != null) {
            c21401218iN.LJ();
        }
        PlayableServiceImpl.LJ().LIZJ(this.LJ);
        AppDownloadServiceDelegate.LJIIL().getDownloadDepend().LIZLLL(false);
        AppDownloadServiceDelegate.LJIIL().getDownloadDepend().LJIILL(null);
        ServiceManager.get();
        Set<IFeedAdComponentPreloadProvider> setCom_ss_android_ugc_aweme_commercialize_feed_IFeedAdComponentPreloadProvider = MonsterSingleTon.com_ss_android_ugc_aweme_commercialize_feed_IFeedAdComponentPreloadProvider(false);
        if (setCom_ss_android_ugc_aweme_commercialize_feed_IFeedAdComponentPreloadProvider != null) {
            for (IFeedAdComponentPreloadProvider iFeedAdComponentPreloadProvider : setCom_ss_android_ugc_aweme_commercialize_feed_IFeedAdComponentPreloadProvider) {
                if (iFeedAdComponentPreloadProvider != null) {
                    iFeedAdComponentPreloadProvider.release(this.LJIIL);
                }
            }
        }
    }

    @Override // X.InterfaceC1668730tPw
    public final void onViewHolderUnSelected() {
        C1673830tYA<C215235195a> c1673830tYA;
        C1673830tYA<C1573630qwY> c1673830tYA2;
        C1673830tYA<MotionEvent> c1673830tYA3;
        AwemeRawAd awemeRawAdLIZIZ;
        PkgInfos pkgInfos;
        InterfaceC929120aB1 interfaceC929120aB1LIZJ;
        String str;
        User author;
        AdFeedPlayerVM adFeedPlayerVM;
        AObserverS272S0100000_44 aObserverS272S0100000_44;
        LinearLayout linearLayout;
        InterfaceC19891012lN interfaceC19891012lN;
        this.LJJIIJ = true;
        C21403518ik.LIZ.getClass();
        C21403518ik.LIZLLL = false;
        CommercializeCrashDataManagerServiceImpl.LIZIZ().LIZ(this.LJ);
        Fragment fragment = this.LIZLLL;
        if ((fragment instanceof C20234413zf) && (interfaceC19891012lN = (InterfaceC19891012lN) C1328480kZ9.LIZ(fragment).getAbility(InterfaceC19891012lN.class)) != null) {
            SplashAdServices.getSplashAdService().LJIJJLI(this.LJIIL, this.LJ, interfaceC19891012lN.getCurrentDuration(), interfaceC19891012lN.LJJIJIIJI() + 1);
        }
        C1552580qOb.LIZJ(hashCode());
        if (Intrinsics.areEqual(this.LIZIZ, "homepage_hot") && this.LJ != null) {
            C934330aJQ.LJ = null;
            C934330aJQ.LIZ = null;
            C934330aJQ.LIZIZ = null;
            C934330aJQ.LIZJ = null;
            C934330aJQ.LIZLLL = null;
            C934330aJQ.LJFF = null;
            C934330aJQ.LJI = null;
        }
        C814010Vpk.LIZ.clear();
        if (!AdDisableUnusedTraceExp.LIZ()) {
            AdCardTraceLogger adCardTraceLogger = AdCardTraceLogger.LIZ;
            Aweme aweme = this.LJ;
            adCardTraceLogger.getClass();
            AdCardTraceLogger.LJII(aweme);
        }
        Aweme aweme2 = this.LJ;
        if (aweme2 != null) {
            aweme2.setAdDescMaxLines(4);
        }
        Aweme aweme3 = this.LJ;
        if (aweme3 != null) {
            aweme3.setAdDescHandle(true);
        }
        RunnableC21400318iE runnableC21400318iE = this.LJIIZILJ;
        if (runnableC21400318iE != null) {
            QmiHandler.removeCallbacks2(runnableC21400318iE.a, runnableC21400318iE);
        }
        if (((Boolean) AdVideoResetDescContainerAB.LIZ.getValue()).booleanValue() && (linearLayout = this.LJFF) != null) {
            linearLayout.setTranslationX(0.0f);
            linearLayout.setTranslationY(0.0f);
            linearLayout.setAlpha(1.0f);
            linearLayout.setVisibility(0);
        }
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(this.LJIILJJIL, null, true);
        if (viewModelProviderLIZ != null && (adFeedPlayerVM = (AdFeedPlayerVM) viewModelProviderLIZ.get(AdFeedPlayerVM.class)) != null && (aObserverS272S0100000_44 = this.LJJIJL) != null) {
            adFeedPlayerVM.h.removeObserver(aObserverS272S0100000_44);
        }
        if (CommonAdDataBaseUtils.LJJJJJL(this.LIZIZ)) {
            AdLandpagePlayerService.LIZLLL().setPlayer(null);
        }
        AdLandPagePreloadServiceImpl.LJIILL().LIZ();
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.LJ);
        if (awemeRawAdLIZIZ2 != null && AwemeRawAdExtensions.getHasAdFeedbackTags(awemeRawAdLIZIZ2)) {
            Aweme aweme4 = this.LJ;
            if (aweme4 != null && (author = aweme4.getAuthor()) != null && author.isLive()) {
                str = "aweme_webcast";
            } else {
                str = "aweme_video";
            }
            Task.callInBackground(new ACallableS14S1100000_23(awemeRawAdLIZIZ2, str, 3)).continueWith(new AContinuationS678S0100000_33(this, 3), Task.UI_THREAD_EXECUTOR);
        }
        Aweme aweme5 = this.LJ;
        if (aweme5 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme5)) != null && (pkgInfos = awemeRawAdLIZIZ.getPkgInfos()) != null && pkgInfos.getShowType() == 3) {
            IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
            IVideoPendant iVideoPendantLIZIZ = iPendantFactoryLJII.LIZIZ();
            if (iVideoPendantLIZIZ != null) {
                iVideoPendantLIZIZ.onAdUnSelected();
            }
            if (CommonAdDataBaseUtils.LJJJ(this.LJ) && !CommonAdDataBaseUtils.LJJJI(this.LJ) && (interfaceC929120aB1LIZJ = iPendantFactoryLJII.LIZJ()) != null) {
                interfaceC929120aB1LIZJ.onAdUnSelected();
            }
        }
        if (this.LJ != null) {
            C1276150jCk.LIZJ = true;
            C1276150jCk.LIZ.remove("SCENE_COMMERCE_FEED");
        }
        AdFeedUIControlVM adFeedUIControlVM = this.LJJ;
        if (adFeedUIControlVM != null && (c1673830tYA3 = adFeedUIControlVM.j) != null) {
            c1673830tYA3.removeObserver(this.LJJIIZ);
        }
        C195J c195j = this.LJJI;
        if (c195j != null && (c1673830tYA2 = c195j.f4491t) != null) {
            c1673830tYA2.removeObserver(this.LJJIJIIJI);
        }
        C195J c195j2 = this.LJJI;
        if (c195j2 != null && (c1673830tYA = c195j2.l) != null) {
            c1673830tYA.removeObserver(this.LJJIJIIJIL);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v101, types: [X.1930] */
    @Override // X.InterfaceC1668730tPw
    public final void LIZIZ() {
        AwemeRawAd awemeRawAdLIZIZ;
        CardStruct defaultCardInfo;
        C1673830tYA<C215235195a> c1673830tYA;
        C1673830tYA<C1573630qwY> c1673830tYA2;
        C1673830tYA<MotionEvent> c1673830tYA3;
        LinearLayout linearLayout;
        AwemeRawAd awemeRawAdLIZIZ2;
        PkgInfos pkgInfos;
        InterfaceC929120aB1 interfaceC929120aB1LIZJ;
        ViewModelProvider viewModelProviderLIZ;
        AdFeedPlayerVM adFeedPlayerVM;
        C1673830tYA<C1674810tZk> c1673830tYA4;
        AwemeRawAd awemeRawAdLIZIZ3;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        LinearLayout linearLayout2;
        String authorUid;
        String string;
        Fragment fragment;
        ViewGroup viewGroup;
        C1276150jCk.LIZJ = true;
        C1276150jCk.LIZ.add("SCENE_COMMERCE_FEED");
        LJI(AdViewPreloadStage.STAGE_SELECTED, this.LJ);
        CommercializeCrashDataManagerServiceImpl.LIZIZ().onSelected(this.LJ);
        IAdViewTagService iAdViewTagServiceLIZJ = AdViewTagService.LIZJ();
        Aweme aweme = this.LJ;
        View view = this.LJIJJLI;
        if (view == null) {
            view = new View(this.LJIIL);
        }
        iAdViewTagServiceLIZJ.LIZIZ(view, aweme, "feed_cell", null);
        Aweme aweme2 = this.LJ;
        if (aweme2 != null && !CommonAdDataBaseUtils.LJJJ(aweme2) && (fragment = this.LIZLLL) != null && fragment.getView() != null) {
            C215293197g c215293197g = C215293197g.LIZIZ;
            AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(this.LJ);
            View view2 = this.LIZLLL.getView();
            if (view2 instanceof ViewGroup) {
                viewGroup = (ViewGroup) view2;
            } else {
                viewGroup = null;
            }
            c215293197g.LJJJJ(awemeRawAdLIZIZ4, viewGroup, this.LJIIL, new Runnable() { // from class: X.1930
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    EventBusWrapper.post(new C1351460lAD(true, 1, this.a.LJIIL.hashCode()));
                }
            });
        }
        C1069410dpI.LIZ = true;
        if (this.LJ != null) {
            Task.callInBackground(new ACallableS431S0100000_44(this, 19));
            int iHashCode = hashCode();
            C1556190qUQ c1556190qUQ = new C1556190qUQ();
            c1556190qUQ.LIZIZ(this.LJ);
            C1552580qOb.LIZIZ(iHashCode, (C1556550qV0) c1556190qUQ.LIZ);
            if (Intrinsics.areEqual(this.LIZIZ, "homepage_hot")) {
                Aweme aweme3 = this.LJ;
                if (aweme3 != null) {
                    authorUid = aweme3.getAuthorUid();
                } else {
                    authorUid = null;
                }
                AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(this.LJ);
                if (awemeRawAdLIZIZ5 != null && awemeRawAdLIZIZ5.getDouPlusType() == 2) {
                    C934330aJQ.LJ = UGCMonitor.TYPE_VIDEO;
                    C934330aJQ.LIZ = authorUid;
                    C934330aJQ.LIZIZ = awemeRawAdLIZIZ5.getCreativeIdStr();
                    C934330aJQ.LIZJ = awemeRawAdLIZIZ5.getLogExtra();
                    Long adId = awemeRawAdLIZIZ5.getAdId();
                    if (adId == null || (string = adId.toString()) == null) {
                        string = "";
                    }
                    C934330aJQ.LIZLLL = string;
                    C934330aJQ.LJFF = null;
                    C934330aJQ.LJI = null;
                }
            }
        }
        if (!((Boolean) AdVideoResetDescContainerAB.LIZ.getValue()).booleanValue() && (linearLayout2 = this.LJFF) != null) {
            linearLayout2.setTranslationX(0.0f);
            linearLayout2.setTranslationY(0.0f);
            linearLayout2.setAlpha(1.0f);
            linearLayout2.setVisibility(0);
        }
        if (InterfaceC879650YWa.LIZIZ.LIZ(this.LJ) != null) {
            Context context = this.LJIIL;
            Aweme aweme4 = this.LJ;
            AnonymousClass1980.onRawAdEvent(context, "show_complete", aweme4, AnonymousClass1980.LJIIL(context, aweme4));
        }
        if (!CommonAdDataBaseUtils.LJJJ(this.LJ)) {
            PenetrateTouchRelativeLayout penetrateTouchRelativeLayout = this.LJIIJ;
            if (penetrateTouchRelativeLayout != null && (viewPropertyAnimatorAnimate = penetrateTouchRelativeLayout.animate()) != null) {
                viewPropertyAnimatorAnimate.cancel();
            }
            PenetrateTouchRelativeLayout penetrateTouchRelativeLayout2 = this.LJIIJ;
            if (penetrateTouchRelativeLayout2 != null) {
                penetrateTouchRelativeLayout2.setAlpha(1.0f);
            }
            PenetrateTouchRelativeLayout penetrateTouchRelativeLayout3 = this.LJIIJ;
            if (penetrateTouchRelativeLayout3 != null) {
                penetrateTouchRelativeLayout3.LJIILIIL(0, "Commerce.initAdLayout");
            }
        }
        Aweme aweme5 = this.LJ;
        if (((aweme5 != null && AwemeRawAdExtensions.LJII(aweme5)) || ((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LJ)) != null && (defaultCardInfo = awemeRawAdLIZIZ.getDefaultCardInfo()) != null && defaultCardInfo.getCardType() == 12)) && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(this.LJ)) != null) {
            awemeRawAdLIZIZ3.setCardOnceClick(false);
        }
        C21400218iD.LJIIIZ();
        if (TrueViewPlayRecorder.LIZ.LJIIJJI(this.LJ)) {
            if (((Boolean) UpdateProgressTaskReplaceExp.LIZ.getValue()).booleanValue()) {
                Fragment fragment2 = this.LJIILJJIL;
                if (fragment2 != null) {
                    if (this.LJJIJL == null) {
                        this.LJJIJL = new AObserverS272S0100000_44(this, 38);
                    }
                    AObserverS272S0100000_44 aObserverS272S0100000_44 = this.LJJIJL;
                    if (aObserverS272S0100000_44 != null && (viewModelProviderLIZ = C951690alQ.LIZ(fragment2, null, true)) != null && (adFeedPlayerVM = (AdFeedPlayerVM) viewModelProviderLIZ.get(AdFeedPlayerVM.class)) != null && (c1673830tYA4 = adFeedPlayerVM.h) != null) {
                        c1673830tYA4.observe(fragment2, aObserverS272S0100000_44, false);
                    }
                }
            } else {
                if (this.LJIIZILJ == null) {
                    this.LJIIZILJ = new RunnableC21400318iE(this);
                }
                RunnableC21400318iE runnableC21400318iE = this.LJIIZILJ;
                if (runnableC21400318iE != null) {
                    QmiHandler.removeCallbacks2(runnableC21400318iE.a, runnableC21400318iE);
                    runnableC21400318iE.a.postDelayed(runnableC21400318iE, 200L);
                }
            }
        }
        if (CommonAdDataBaseUtils.LJJJJJL(this.LIZIZ)) {
            AdLandpagePlayerService.LIZLLL().setPlayer(C1690690tzM.LIZJ());
        }
        if (this.LJ != null) {
            C215293197g.LIZIZ.LJIILIIL().LIZIZ();
        }
        this.LJJIII = System.currentTimeMillis();
        Aweme aweme6 = this.LJ;
        if (aweme6 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme6)) != null && (pkgInfos = awemeRawAdLIZIZ2.getPkgInfos()) != null && pkgInfos.getShowType() == 3) {
            float fDip2Px = UIUtils.dip2Px(this.LJIIL, 114.0f) + UIUtils.getStatusBarHeight(this.LJIIL);
            IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
            IVideoPendant iVideoPendantLIZIZ = iPendantFactoryLJII.LIZIZ();
            if (iVideoPendantLIZIZ != null) {
                iVideoPendantLIZIZ.onAdSelected(fDip2Px);
            }
            if (CommonAdDataBaseUtils.LJJJ(this.LJ) && !CommonAdDataBaseUtils.LJJJI(this.LJ) && (interfaceC929120aB1LIZJ = iPendantFactoryLJII.LIZJ()) != null) {
                interfaceC929120aB1LIZJ.onAdSelected(fDip2Px);
            }
        }
        if (this.LJ != null) {
            C0LNA c0lna = C0LN9.LIZ;
            String str = this.LIZIZ;
            c0lna.getClass();
            if (C0LNA.LIZ(str) && !TextUtils.isEmpty(FeedDetailAdSetting.LIZ().LIZIZ()) && (linearLayout = this.LJII) != null) {
                linearLayout.setVisibility(8);
            }
        }
        Fragment fragment3 = this.LJIILJJIL;
        if (fragment3 != null) {
            AdFeedUIControlVM adFeedUIControlVM = this.LJJ;
            if (adFeedUIControlVM != null && (c1673830tYA3 = adFeedUIControlVM.j) != null) {
                c1673830tYA3.observe(fragment3, this.LJJIIZ, false);
            }
            C195J c195j = this.LJJI;
            if (c195j != null && (c1673830tYA2 = c195j.f4491t) != null) {
                c1673830tYA2.observe(fragment3, this.LJJIJIIJI, false);
            }
            C195J c195j2 = this.LJJI;
            if (c195j2 != null && (c1673830tYA = c195j2.l) != null) {
                c1673830tYA.observe(fragment3, this.LJJIJIIJIL, false);
            }
        }
    }

    public final void LJII(FeedParam feedParam) {
        String activityId;
        String newSourceType;
        String newSourceId = null;
        if (feedParam != null) {
            activityId = feedParam.getActivityId();
        } else {
            activityId = null;
        }
        this.LJIJ = activityId;
        if (feedParam != null) {
            newSourceType = feedParam.getNewSourceType();
        } else {
            newSourceType = null;
        }
        this.LJIJI = newSourceType;
        if (feedParam != null) {
            newSourceId = feedParam.getNewSourceId();
        }
        this.LJIJJ = newSourceId;
    }

    @Override // X.InterfaceC1668730tPw
    @Deprecated(message = "")
    public final void LLLLJ(Aweme aweme) {
        AnonymousClass1911 anonymousClass1911;
        MutableLiveData<Pair<Boolean, Boolean>> mutableLiveData;
        C21401218iN c21401218iN = this.LJJIFFI;
        if (c21401218iN != null && (anonymousClass1911 = c21401218iN.LJII) != null && (mutableLiveData = anonymousClass1911.g) != null) {
            mutableLiveData.setValue(new Pair<>(Boolean.TRUE, Boolean.FALSE));
        }
    }

    @Override // X.InterfaceC1668730tPw
    public final void onBuffering(boolean z) {
        QArchLiveData<Integer> qArchLiveData;
        QArchLiveData<Integer> qArchLiveData2;
        if (!FeedAdCommonVideoVMDisable.LIZ()) {
            if (z) {
                C21401018iL c21401018iL = this.LJIL;
                if (c21401018iL != null && (qArchLiveData2 = c21401018iL.a) != null) {
                    qArchLiveData2.setValue(5);
                    return;
                }
                return;
            }
            C21401018iL c21401018iL2 = this.LJIL;
            if (c21401018iL2 == null || (qArchLiveData = c21401018iL2.a) == null) {
                return;
            }
            qArchLiveData.setValue(6);
        }
    }

    @Override // X.InterfaceC1668730tPw
    public void onGetVideoProgressEvent(InterfaceC1668740tPx interfaceC1668740tPx) {
        C1673830tYA<C929260aBF> c1673830tYA;
        C929260aBF value;
        try {
            C1673740tY1 c1673740tY1 = this.LJJII;
            if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.j) != null && (value = c1673830tYA.getValue()) != null && value.LIZ) {
                if (this.LJ != null) {
                    if (interfaceC1668740tPx != null) {
                        interfaceC1668740tPx.LIZ(C1357030lJC.LIZ.LIZ());
                    }
                } else if (interfaceC1668740tPx != null) {
                    interfaceC1668740tPx.LIZ(-1L);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.cvd.com63", "ogvipro2e", "java/lang/Exception", ProfileManager.VERSION);
            if (interfaceC1668740tPx != null) {
                interfaceC1668740tPx.LIZ(-1L);
            }
        }
    }

    @Override // X.InterfaceC1668730tPw
    public void onGetVideoShowTimeEvent(InterfaceC1668750tPy interfaceC1668750tPy) {
        C1673830tYA<C929260aBF> c1673830tYA;
        C929260aBF value;
        C1673740tY1 c1673740tY1 = this.LJJII;
        if (c1673740tY1 != null && (c1673830tYA = c1673740tY1.j) != null && (value = c1673830tYA.getValue()) != null && value.LIZ && interfaceC1668750tPy != null) {
            long j = this.LJJIII;
            String str = this.LIZIZ;
            if (str == null) {
                str = "";
            }
            interfaceC1668750tPy.LIZ(j, str);
        }
    }

    @Override // X.InterfaceC1668730tPw
    public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
        IAdQuickSlideService iAdQuickSlideServiceLJ;
        QArchLiveData<Integer> qArchLiveData;
        QArchLiveData qArchLiveData2;
        Long lLIZLLL;
        MutableLiveData<Long> mutableLiveData;
        if (!FeedAdCommonVideoVMDisable.LIZ()) {
            C21401018iL c21401018iL = this.LJIL;
            if (c21401018iL != null && (mutableLiveData = c21401018iL.b) != null) {
                C1357030lJC c1357030lJC = C1357030lJC.LIZ;
                Aweme aweme = this.LJ;
                IFeedViewHolder iFeedViewHolder = this.LIZ;
                if (iFeedViewHolder != null) {
                    iFeedViewHolder.getVideoPlayerView();
                }
                c1357030lJC.getClass();
                mutableLiveData.setValue(Long.valueOf(C1357030lJC.LIZIZ(aweme)));
            }
            C21401018iL c21401018iL2 = this.LJIL;
            if (c21401018iL2 != null && (qArchLiveData2 = c21401018iL2.c) != null) {
                if (feedPlayReadyParam != null) {
                    lLIZLLL = feedPlayReadyParam.LIZLLL();
                } else {
                    lLIZLLL = null;
                }
                qArchLiveData2.setValue(lLIZLLL);
            }
            C21401018iL c21401018iL3 = this.LJIL;
            if (c21401018iL3 != null && (qArchLiveData = c21401018iL3.a) != null) {
                qArchLiveData.setValue(1);
            }
        }
        C944250aZQ.e.getClass();
        C944250aZQ.f = 0L;
        C944250aZQ.g = false;
        if (!CommonAdDataBaseUtils.LJJJ(this.LJ)) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdQuickSlideService.class, false);
            if (serviceFromMap != null) {
                iAdQuickSlideServiceLJ = (IAdQuickSlideService) serviceFromMap;
            } else {
                iAdQuickSlideServiceLJ = AdQuickSlideServiceImpl.LJ();
            }
            iAdQuickSlideServiceLJ.checkAndInit();
            iAdQuickSlideServiceLJ.LIZLLL();
        }
    }

    @Override // X.InterfaceC1668730tPw
    public final void LJ(C1025120cfr c1025120cfr) {
        AdFeedUIControlVM adFeedUIControlVM;
        C195J c195j;
        ViewModelProvider.Factory factory;
        C21401018iL c21401018iL;
        this.LJIILJJIL = c1025120cfr;
        FeedItemFragmentVM feedItemFragmentVM = null;
        if (!FeedAdCommonVideoVMDisable.LIZ()) {
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(c1025120cfr, null, true);
            if (viewModelProviderLIZ != null) {
                c21401018iL = (C21401018iL) viewModelProviderLIZ.get(C21401018iL.class);
            } else {
                c21401018iL = null;
            }
            this.LJIL = c21401018iL;
        }
        ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(c1025120cfr, null, true);
        if (viewModelProviderLIZ2 != null) {
            adFeedUIControlVM = (AdFeedUIControlVM) viewModelProviderLIZ2.get(AdFeedUIControlVM.class);
        } else {
            adFeedUIControlVM = null;
        }
        this.LJJ = adFeedUIControlVM;
        ViewModelProvider viewModelProviderLIZ3 = C951690alQ.LIZ(c1025120cfr, null, true);
        if (viewModelProviderLIZ3 != null) {
            c195j = (C195J) viewModelProviderLIZ3.get(C195J.class);
        } else {
            c195j = null;
        }
        this.LJJI = c195j;
        if ((this.LJIIL instanceof FragmentActivity) && this.LJJIFFI == null) {
            IFeedViewHolder iFeedViewHolder = this.LIZ;
            String TAG = LJJIJLIJ;
            if (iFeedViewHolder == null) {
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                C1259310ila.LIZ(TAG, "AdFeedLifecycleDelegate", new Throwable("baseHolder is null"));
            } else if (this.LIZLLL == null) {
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                C1259310ila.LIZ(TAG, "AdFeedLifecycleDelegate", new Throwable("feedFragment is null"));
            } else if (c1025120cfr == null) {
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                C1259310ila.LIZ(TAG, "AdFeedLifecycleDelegate", new Throwable("feedItemFragment is null"));
            } else {
                this.LJJIFFI = new C21401218iN((FragmentActivity) this.LJIIL, this.LIZ, c1025120cfr, this.LIZLLL, this.LJJIIZI);
            }
            this.LJJII = C08OV.LIZ(c1025120cfr, 6);
        }
        if ((c1025120cfr instanceof QViewModelOwner) && c1025120cfr != null) {
            factory = c1025120cfr.getFactory();
        } else {
            factory = null;
        }
        ViewModelProvider viewModelProviderLIZ4 = C951690alQ.LIZ(c1025120cfr, factory, true);
        if (viewModelProviderLIZ4 != null) {
            feedItemFragmentVM = (FeedItemFragmentVM) viewModelProviderLIZ4.get(FeedItemFragmentVM.class);
        }
        this.LJIILL = feedItemFragmentVM;
    }

    @Override // X.InterfaceC1668730tPw
    public final void bind(Aweme aweme) {
        IAdQuickSlideService iAdQuickSlideServiceLJ;
        String webUrl;
        Boolean adLandingPagePreConnectHostEnable;
        Fragment fragment;
        if (aweme == null) {
            return;
        }
        boolean z = true;
        C1276150jCk.LIZJ = true;
        C1276150jCk.LIZ.add("SCENE_COMMERCE_FEED");
        this.LJ = aweme;
        LJI(AdViewPreloadStage.STAGE_BIND, aweme);
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdQuickSlideService.class, false);
        if (serviceFromMap != null) {
            iAdQuickSlideServiceLJ = (IAdQuickSlideService) serviceFromMap;
        } else {
            iAdQuickSlideServiceLJ = AdQuickSlideServiceImpl.LJ();
        }
        iAdQuickSlideServiceLJ.LIZJ(this.LJIIL, this.LJ);
        C21401218iN c21401218iN = this.LJJIFFI;
        if (c21401218iN != null) {
            c21401218iN.LIZ();
        }
        CommercializeCrashDataManagerServiceImpl.LIZIZ().onBind(aweme);
        aweme.setActivityId(this.LJIJ);
        aweme.setNewSourceType(this.LJIJI);
        aweme.setNewSourceId(this.LJIJJ);
        AdFeedComponentCore adFeedComponentCore = this.LJIIIZ;
        if (adFeedComponentCore != null) {
            adFeedComponentCore.LIZ(this.LJJIIZI, this.LIZJ, null);
        }
        if (!AdDisableUnusedTraceExp.LIZ()) {
            AdCardTraceLogger.LIZ.LJ(this.LJ);
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                PlayableLandPageConfig.Companion.getClass();
                if (PlayableLandPageConfig.Companion.LIZ(awemeRawAdLIZIZ) && (fragment = this.LJIILJJIL) != null && fragment.getActivity() != null) {
                    Bundle bundle = new Bundle();
                    bundle.putString("ad_js_url", SharePrefCache.inst().getJsActlogUrl().getCache());
                    if (AnonymousClass0151.LIZ(16)) {
                        bundle.putBoolean("bundle_auto_play_audio", true);
                    }
                    bundle.putString("aweme_json_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(AnonymousClass1980.LJIIL(this.LJIIL, aweme)));
                }
            }
        }
        try {
            adLandingPagePreConnectHostEnable = C01Z8.LIZIZ.LIZ.getAdLandingPageConfig().getAdLandingPagePreConnectHostEnable();
            Intrinsics.checkNotNullExpressionValue(adLandingPagePreConnectHostEnable, "getAdLandingPagePreConnectHostEnable(...)");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.cvd.com63", "trpre1con9adwepaghos", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (adLandingPagePreConnectHostEnable.booleanValue()) {
            if (TTWebSdk.isTTWebView()) {
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.LJ);
                if (awemeRawAdLIZIZ2 == null || (webUrl = awemeRawAdLIZIZ2.getWebUrl()) == null) {
                    webUrl = "";
                }
                if (!TextUtils.isEmpty(webUrl)) {
                    String host = Uri.parse(webUrl).getHost();
                    if (!TextUtils.isEmpty(host)) {
                        Task.callInBackground(new ACallableS11S2100000_44(this, webUrl, host, 1));
                    }
                }
            }
        }
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ3 != null) {
            PkgInfos pkgInfos = awemeRawAdLIZIZ3.getPkgInfos();
            if (pkgInfos != null) {
                if (AwemeRawAdExtensions.LJIIZILJ(pkgInfos.getAppName()) && AwemeRawAdExtensions.LJIIZILJ(pkgInfos.getDeveloperName()) && AwemeRawAdExtensions.LJIIZILJ(pkgInfos.getVersionName()) && AwemeRawAdExtensions.LJIIZILJ(pkgInfos.getPermissionUrl()) && AwemeRawAdExtensions.LJIIZILJ(pkgInfos.getPolicyUrl())) {
                    InterfaceC19773912Ic downloadDepend = AppDownloadServiceDelegate.LJIIL().getDownloadDepend();
                    if (pkgInfos.getShowType() != 3 && pkgInfos.getShowType() != 4) {
                        z = false;
                    }
                    downloadDepend.LIZLLL(z);
                }
                AppDownloadServiceDelegate.LJIIL().getDownloadDepend().LJIILL(pkgInfos);
            } else if (awemeRawAdLIZIZ3.getDownloadMode() != 2 && AwemeRawAdExtensions.LJIIZILJ(awemeRawAdLIZIZ3.getDownloadUrl())) {
                EnsureManager.ensureNotReachHere("hasDownloadUrl but no pkgInfos");
            }
        }
        if (Intrinsics.areEqual("others_homepage", this.LIZIZ)) {
            LLLL();
        }
        Fragment fragment2 = this.LIZLLL;
        if (fragment2 != null && fragment2.getView() != null && !CommonAdDataBaseUtils.LJJJ(this.LJ)) {
            C215293197g.LIZIZ.LJII(this.LJIIL);
        }
    }

    @Override // X.InterfaceC1668730tPw
    public final void LLLLLIL(String str, boolean z) {
        this.LJIILIIL.LJIILJJIL(str, z);
    }

    @Override // X.InterfaceC1668730tPw
    public final void LLLJIL(String str, boolean z) {
        FrameLayout frameLayout;
        int i;
        if (!TextUtils.equals(this.LIZIZ, "homepage_follow") && (!C1965407g9.LIZ(this.LIZIZ) || !((Boolean) CleanBottomViewSwitch.LIZ.getValue()).booleanValue())) {
            FrameLayout frameLayout2 = this.LJI;
            if (frameLayout2 != null) {
                if (z) {
                    i = 4;
                } else {
                    i = 0;
                }
                frameLayout2.setVisibility(i);
            }
            if (!z && (frameLayout = this.LJI) != null) {
                frameLayout.setAlpha(1.0f);
            }
        }
        C21401218iN c21401218iN = this.LJJIFFI;
        if (c21401218iN != null) {
            c21401218iN.LIZJ(str, z);
        }
    }

    @Override // X.InterfaceC1668730tPw
    public final void LLLLL(float f, float f2) throws JSONException {
        if (AdDisableUnusedTraceExp.LIZ()) {
            return;
        }
        if (this.LJJIJIL == null) {
            this.LJJIJIL = new JSONObject();
        }
        try {
            JSONObject jSONObject = this.LJJIJIL;
            if (jSONObject != null) {
                jSONObject.put("process", f);
            }
            JSONObject jSONObject2 = this.LJJIJIL;
            if (jSONObject2 != null) {
                jSONObject2.put("duration", f2);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.cvd.com63", "ovipro2cha", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public final void LJI(AdViewPreloadStage stage, Aweme aweme) {
        Activity activity;
        if (aweme == null) {
            return;
        }
        Fragment fragment = this.LIZLLL;
        if (fragment == null || fragment.getActivity() == null) {
            Context context = this.LJIIL;
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                Intrinsics.checkNotNullParameter(stage, "stage");
                if (((Number) EnableAdViewsPreloadAB.LIZ.getValue()).intValue() == 1 && ((Number) EnableAdViewsPreloadABV2.LIZ.getValue()).intValue() != 1) {
                    ServiceManager.get();
                    Set setCom_ss_android_ugc_aweme_commercialize_service_IAdPreloadViewProvider = MonsterSingleTon.com_ss_android_ugc_aweme_commercialize_service_IAdPreloadViewProvider(false);
                    if (setCom_ss_android_ugc_aweme_commercialize_service_IAdPreloadViewProvider != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : setCom_ss_android_ugc_aweme_commercialize_service_IAdPreloadViewProvider) {
                            IAdPreloadViewProvider iAdPreloadViewProvider = (IAdPreloadViewProvider) obj;
                            if (iAdPreloadViewProvider.stage() == stage && iAdPreloadViewProvider.LIZ(aweme)) {
                                arrayList.add(obj);
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            IAdPreloadViewProvider iAdPreloadViewProvider2 = (IAdPreloadViewProvider) it.next();
                            AdViewPreloadServiceImpl.LJ().LIZIZ(activity, iAdPreloadViewProvider2.LIZIZ(aweme), iAdPreloadViewProvider2.tag(), 1);
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1668730tPw
    public final void LLLLJI(Context context, Aweme aweme, long j, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        AnonymousClass1980.LJJJIL(context, aweme, j, i);
    }

    public C215181192y(IFeedViewHolder iFeedViewHolder, View view, String str, int i, Fragment fragment) {
        QLiveData qLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = iFeedViewHolder;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = fragment;
        this.LJIILIIL = new C21615119bm();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CommerceVideoDelegate_<init>_handler");
        this.LJIILLIIL = transmitHandler;
        this.LJJIII = -1L;
        this.LJJIIZ = new AObserverS238S0100000_4(this, 98);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LJIIL = context;
        this.LJIJJLI = view;
        this.LJFF = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bh4);
        this.LJI = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b3i);
        this.LJII = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ijz);
        this.LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j8a);
        this.LJIIJ = (PenetrateTouchRelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jm);
        this.LJIIIZ = new AdFeedComponentCore(true);
        if (fragment != null) {
            AutoNextViewModel.e.getClass();
            AutoNextViewModel autoNextViewModelLIZ = C1670810tTI.LIZ(context);
            if (autoNextViewModelLIZ != null && (qLiveData = (QLiveData) autoNextViewModelLIZ.a.getValue()) != null) {
                qLiveData.observe(fragment, new Observer() { // from class: X.192l
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        C215293197g.LIZIZ.LJIILIIL().LIZIZ();
                    }
                });
            }
        }
        this.LJJIIZI = new InterfaceC21402018iV() { // from class: X.192z
            @Override // X.InterfaceC21402018iV
            public final Object LIZIZ() {
                return this.LIZ.LIZ;
            }

            @Override // X.InterfaceC21402018iV
            public final C21615119bm LIZJ() {
                return this.LIZ.LJIILIIL;
            }

            @Override // X.InterfaceC21402018iV
            public final InterfaceC1564960qiZ LJ() {
                return this.LIZ.LJJIJ;
            }

            @Override // X.InterfaceC21401718iS
            public final Aweme getAweme() {
                return this.LIZ.LJ;
            }

            @Override // X.InterfaceC21402018iV
            public final String getEventType() {
                return this.LIZ.LIZIZ;
            }

            @Override // X.InterfaceC21402018iV
            public final Fragment getFragment() {
                return this.LIZ.LJIILJJIL;
            }

            @Override // X.InterfaceC21402018iV
            public final View getRootView() {
                View view2 = this.LIZ.LJIJJLI;
                if (view2 == null) {
                    return new View(this.LIZ.LJIIL);
                }
                return view2;
            }

            @Override // X.InterfaceC21402018iV
            public final String LIZ() {
                C20234413zf c20234413zf;
                C1231970i3U c1231970i3U;
                Aweme currentAweme;
                Fragment fragment2 = this.LIZ.LIZLLL;
                if (!(fragment2 instanceof C20234413zf) || (c20234413zf = (C20234413zf) fragment2) == null || (c1231970i3U = c20234413zf.v) == null || (currentAweme = c1231970i3U.getCurrentAweme()) == null) {
                    return null;
                }
                return currentAweme.getAid();
            }

            @Override // X.InterfaceC21402018iV
            public final Surface LJFF() {
                IFeedPlayerView feedPlayerView;
                IFeedViewHolder iFeedViewHolder2 = this.LIZ.LIZ;
                if (iFeedViewHolder2 != null && (feedPlayerView = iFeedViewHolder2.getFeedPlayerView()) != null) {
                    return feedPlayerView.getSurface();
                }
                return null;
            }

            @Override // X.InterfaceC21401718iS
            public final int getPageType() {
                VideoItemParams videoItemParams;
                IFeedViewHolder iFeedViewHolder2 = this.LIZ.LIZ;
                if (iFeedViewHolder2 != null && (videoItemParams = iFeedViewHolder2.getVideoItemParams()) != null) {
                    return videoItemParams.getPageType();
                }
                return 0;
            }
        };
        this.LJJIJ = new InterfaceC1564960qiZ() { // from class: X.1934
            @Override // X.InterfaceC1564960qiZ
            public final /* synthetic */ void LIZIZ() {
            }

            /* JADX WARN: Removed duplicated region for block: B:37:0x00c0  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00dd  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x0102  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x0138  */
            /* JADX WARN: Removed duplicated region for block: B:63:0x0159  */
            /* JADX WARN: Removed duplicated region for block: B:76:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
            @Override // X.InterfaceC1564960qiZ
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(int r18) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 359
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1934.LIZ(int):void");
            }
        };
        this.LJJIJIIJI = C988703n0.a;
        this.LJJIJIIJIL = new AObserverS263S0100000_33(this, 169);
    }
}
