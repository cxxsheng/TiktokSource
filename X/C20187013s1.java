package X;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent;
import com.ss.android.ugc.aweme.experiment.OfflineABConfig;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.OfflineModeCacheVideoManager;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineModeSettingDialog;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.13s1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20187013s1 extends AbsDetailFeedComponent<FeedParam> {
    public static boolean i;
    public C20188513sG b;
    public HashMap<String, Boolean> c;
    public HashMap<String, Boolean> d;
    public int e;
    public boolean f;
    public boolean g;
    public int h;

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityDestroy() {
        super.onActivityDestroy();
        EventBusWrapper.unregister(this);
        this.c = null;
        this.d = null;
        OfflineReportEvent.LJIJI();
        OfflineReportEvent.LJIIJ();
        i = false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final boolean shouldInterceptPull2Leave() {
        DmtToast.makeNegativeToast(getDetailFeedContext().getActivity(), "视频已看完，为您从头播放").show();
        getDetailFeedContext().getFeedContext().feedViewPagerContext().LJIILJJIL(0);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r5 = this;
            long r3 = com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent.LJJJLIIL
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto Le
            long r0 = android.os.SystemClock.uptimeMillis()
            com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent.LJJJLIIL = r0
        Le:
            com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext r0 = r5.getDetailFeedContext()
            X.0tB6 r0 = r0.getFeedContext()
            com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r0 = r0.feedDataContext()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getCurrentItem()
            r2 = 0
            if (r0 == 0) goto L9b
            java.lang.String r0 = r0.getAid()
            if (r0 == 0) goto L9b
            java.util.HashMap<java.lang.String, java.lang.Boolean> r1 = r5.c
            if (r1 == 0) goto L73
            com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext r0 = r5.getDetailFeedContext()
            X.0tB6 r0 = r0.getFeedContext()
            com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r0 = r0.feedDataContext()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getCurrentItem()
            if (r0 == 0) goto Lb4
            java.lang.String r0 = r0.getAid()
        L41:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r0 = r1.get(r0)
            if (r0 == 0) goto L73
            java.util.HashMap<java.lang.String, java.lang.Boolean> r1 = r5.c
            if (r1 == 0) goto L9b
            com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext r0 = r5.getDetailFeedContext()
            X.0tB6 r0 = r0.getFeedContext()
            com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r0 = r0.feedDataContext()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getCurrentItem()
            if (r0 == 0) goto L64
            java.lang.String r2 = r0.getAid()
        L64:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.Object r1 = r1.get(r2)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L9b
        L73:
            com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext r0 = r5.getDetailFeedContext()
            X.0tB6 r0 = r0.getFeedContext()
            com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r0 = r0.feedDataContext()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getCurrentItem()
            if (r0 == 0) goto L9b
            java.lang.String r2 = r0.getAid()
            if (r2 == 0) goto L9b
            java.util.HashMap<java.lang.String, java.lang.Boolean> r1 = r5.c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.put(r2, r0)
            int r0 = com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent.LIZLLL
            int r0 = r0 + 1
            com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent.LIZLLL = r0
        L9b:
            int r0 = com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent.LIZJ
            int r0 = r0 + 1
            com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent.LIZJ = r0
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            boolean r0 = com.ss.android.common.util.NetworkUtils.isNetworkAvailable(r0)
            if (r0 != 0) goto Lb3
            int r0 = com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent.LJI
            int r0 = r0 + 1
            com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent.LJI = r0
        Lb3:
            return
        Lb4:
            r0 = r2
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20187013s1.LIZ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20187013s1(IDetailFeedContext<FeedParam> detailFeedContext) {
        super(detailFeedContext);
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.c = new HashMap<>();
        this.d = new HashMap<>();
        this.e = -1;
        this.f = true;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void onActivityCreate(Bundle bundle) {
        super.onActivityCreate(bundle);
        this.b = (C20188513sG) ViewModelProviders.of(getDetailFeedContext().getActivity()).get(C20188513sG.class);
        EventBusWrapper.register(this);
        OfflineReportEvent.LJJJJLI = SystemClock.uptimeMillis();
        i = true;
    }

    @Subscribe
    public final void onNetStateChangeEvent(C1297560jlH event) {
        C20188513sG c20188513sG;
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        MutableLiveData<Integer> mutableLiveData3;
        Intrinsics.checkNotNullParameter(event, "event");
        if (OfflineModeCacheVideoManager.LIZ().LJ()) {
            if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                C20188513sG c20188513sG2 = this.b;
                if (c20188513sG2 != null && (mutableLiveData3 = c20188513sG2.d) != null) {
                    mutableLiveData3.postValue(3);
                }
            } else if (!NetworkStateManager.getInstance().LIZJ()) {
                C20188513sG c20188513sG3 = this.b;
                if (c20188513sG3 != null && (mutableLiveData2 = c20188513sG3.d) != null) {
                    mutableLiveData2.postValue(2);
                }
            } else if (NetworkStateManager.getInstance().LIZJ() && (c20188513sG = this.b) != null && (mutableLiveData = c20188513sG.d) != null) {
                mutableLiveData.postValue(4);
            }
        }
        if (AnonymousClass0178.LIZ() && !this.f && NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            OfflineModeCacheVideoManager.LIZ().LJIIIIZZ();
        }
        if (OfflineABConfig.LIZ() == 1 || OfflineABConfig.LIZ() == 2) {
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            if (NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext()) && !this.f) {
                C20187213s3.LIZ();
            }
            this.f = NetworkUtils.isNetworkAvailable(appContextManager.getApplicationContext());
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
    public final void afterOnViewCreated(View view, Bundle bundle) {
        Fragment fragmentFindFragmentByTag;
        FragmentManager childFragmentManager;
        Intrinsics.checkNotNullParameter(view, "view");
        super.afterOnViewCreated(view, bundle);
        Fragment fragmentP = getDetailFeedContext().getFeedContext().getFragmentP();
        if (fragmentP != null && (childFragmentManager = fragmentP.getChildFragmentManager()) != null) {
            fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag("top_news_dialog");
        } else {
            fragmentFindFragmentByTag = null;
        }
        OfflineModeSettingDialog offlineModeSettingDialog = (OfflineModeSettingDialog) fragmentFindFragmentByTag;
        if (offlineModeSettingDialog != null) {
            Intrinsics.checkNotNull(offlineModeSettingDialog);
            offlineModeSettingDialog.setFeedDetailContext(getDetailFeedContext());
        }
        if (OfflineReportEvent.LJIL == 1) {
            this.e = getDetailFeedContext().getFeedContext().feedDataContext().getCurrentPosition();
        }
        getDetailFeedContext().getFeedContext().feedPlayerContext().observer(getDetailFeedContext().getActivity(), new FeedPlayContextObserver() { // from class: X.13rz
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i2) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onVideoBitrateChanged(String str, IResolution iResolution, int i2) {
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
            public final long getFeedPlayerContextFlags() {
                return FeedPlayContextObserver.C0 | FeedPlayContextObserver.F0 | FeedPlayContextObserver.E0 | FeedPlayContextObserver.FLAG_PausePlay | FeedPlayContextObserver.B0 | FeedPlayContextObserver.FLAG_RenderFirstFrame;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void eN(FeedPlayingParam feedPlayingParam) {
                FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void wm(FeedResumeParam feedResumeParam) {
                FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yF(boolean z) {
                FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void I1(FeedTryPreRenderParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void In(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Ks(FeedSeekStartParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void OG(FeedPlayReadyParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void PJ(FeedSeekEndParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void SL(FeedSubtitleInfoParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void a4(FeedPlayStopParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void yD(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void LI(FeedPausePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPausePlay(this, param);
                OfflineReportEvent.LJJJJLL = SystemClock.uptimeMillis();
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Na(FeedResumePlayParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onResumePlay(this, param);
                OfflineReportEvent.LJJJJZ += SystemClock.uptimeMillis() - OfflineReportEvent.LJJJJLL;
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void j9(FeedFirstFrameParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, param);
                if (OfflineReportEvent.LJJJJZI) {
                    OfflineReportEvent.LJIJJLI = SystemClock.uptimeMillis() - OfflineReportEvent.LJJJJLI;
                    if (OfflineReportEvent.LJIL == 1) {
                        OfflineReportEvent.LJIIIIZZ();
                    }
                    OfflineReportEvent.LJJJJZI = false;
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Pz(FeedPlayProgressParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, param);
                OfflineReportEvent.LJJJJJ = this.a.getDetailFeedContext().getFeedContext().feedPlayerContext().LJIIJ().getDuration();
                OfflineReportEvent.LJJJJJL = this.a.getDetailFeedContext().getFeedContext().feedPlayerContext().LJIIJ().getWatchedDuration();
                PthreadTimer pthreadTimer = C20187213s3.LIZ;
                C20187213s3.LJIIL += this.a.getDetailFeedContext().getFeedContext().feedPlayerContext().LJIIJ().getWatchedDuration();
            }

            /* JADX WARN: Removed duplicated region for block: B:22:0x0071  */
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void ip(com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam r6) {
                /*
                    r5 = this;
                    java.lang.String r0 = "param"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver.DefaultImpls.onPlayCompleted(r5, r6)
                    long r3 = com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent.LJJJJJL
                    long r1 = com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent.LJJJJJ
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 > 0) goto Lb1
                    X.13s1 r3 = r5.a
                    com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext r0 = r3.getDetailFeedContext()
                    X.0tB6 r0 = r0.getFeedContext()
                    com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r0 = r0.feedDataContext()
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getCurrentItem()
                    r2 = 0
                    if (r0 == 0) goto L99
                    java.lang.String r0 = r0.getAid()
                    if (r0 == 0) goto L99
                    java.util.HashMap<java.lang.String, java.lang.Boolean> r1 = r3.d
                    if (r1 == 0) goto L71
                    com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext r0 = r3.getDetailFeedContext()
                    X.0tB6 r0 = r0.getFeedContext()
                    com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r0 = r0.feedDataContext()
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getCurrentItem()
                    if (r0 == 0) goto Lb2
                    java.lang.String r0 = r0.getAid()
                L45:
                    java.lang.Object r0 = r1.get(r0)
                    if (r0 == 0) goto L71
                    java.util.HashMap<java.lang.String, java.lang.Boolean> r1 = r3.d
                    if (r1 == 0) goto L99
                    com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext r0 = r3.getDetailFeedContext()
                    X.0tB6 r0 = r0.getFeedContext()
                    com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r0 = r0.feedDataContext()
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getCurrentItem()
                    if (r0 == 0) goto L65
                    java.lang.String r2 = r0.getAid()
                L65:
                    java.lang.Object r1 = r1.get(r2)
                    java.lang.Boolean r0 = java.lang.Boolean.FALSE
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L99
                L71:
                    com.ss.android.ugc.aweme.detail.extensions.IDetailFeedContext r0 = r3.getDetailFeedContext()
                    X.0tB6 r0 = r0.getFeedContext()
                    com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r0 = r0.feedDataContext()
                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getCurrentItem()
                    if (r0 == 0) goto L99
                    java.lang.String r2 = r0.getAid()
                    if (r2 == 0) goto L99
                    java.util.HashMap<java.lang.String, java.lang.Boolean> r1 = r3.d
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    r1.put(r2, r0)
                    int r0 = com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent.LJFF
                    int r0 = r0 + 1
                    com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent.LJFF = r0
                L99:
                    int r0 = com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent.LJ
                    int r0 = r0 + 1
                    com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent.LJ = r0
                    com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
                    android.content.Context r0 = r0.getApplicationContext()
                    boolean r0 = com.ss.android.common.util.NetworkUtils.isNetworkAvailable(r0)
                    if (r0 != 0) goto Lb1
                    int r0 = com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent.LJII
                    int r0 = r0 + 1
                    com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent.LJII = r0
                Lb1:
                    return
                Lb2:
                    r0 = r2
                    goto L45
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20186813rz.ip(com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam):void");
            }

            /* JADX WARN: Removed duplicated region for block: B:95:0x02b4  */
            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void qe(com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam r14) {
                /*
                    Method dump skipped, instructions count: 780
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20186813rz.qe(com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam):void");
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
            }

            @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
            public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                Intrinsics.checkNotNullParameter(param, "param");
            }
        });
    }
}
