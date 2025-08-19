package X;

import O.O;
import Y.AObjectS205S0200000_44;
import Y.AObjectS313S0100000_22;
import Y.AObjectS331S0200000_19;
import Y.AObjectS346S0200000_44;
import Y.AObjectS522S0100000_44;
import Y.ARunnableS11S0210000_44;
import Y.ARunnableS380S0100000_44;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AwemeLoginGuideService;
import com.ss.android.ugc.aweme.ad.log.AdAppendLogUtils;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.bizmodule.serviceimpl.NearbyServiceImpl;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.ReportFeedAdAction;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.IStarListApi;
import com.ss.android.ugc.aweme.discover.StarListHelper;
import com.ss.android.ugc.aweme.discover.hitrank.IHitRankService;
import com.ss.android.ugc.aweme.experiment.DiggNotCheckLoginExperiment;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.FeedExposureStatusManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.detail_page_panel.DetailPagePanelProxy;
import com.ss.android.ugc.aweme.feed.digg.InteractionLikeAlienationOptExp;
import com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter;
import com.ss.android.ugc.aweme.feed.extend.digg.DiggExtendEventHelper;
import com.ss.android.ugc.aweme.feed.fakeicon.ActionType;
import com.ss.android.ugc.aweme.feed.helper.ReportNewUserBehavior;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.DiggAlienationInfo;
import com.ss.android.ugc.aweme.feed.model.MainArchCommon;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyLifeVideoLikeCollectInfoKt;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.feed.panel.digg.DoubleClickIntervalRecord;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideTriggerEventType;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.exp.FeedTabLandingExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.experiment.LeftHandEnlargeAb;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.genre.DiggPadUISizeManager;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.FeedRightMenuEnlargeHelper;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.zoominsizemanager.DiggUISizeManager;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.feed.presenter.DiggRequestParams;
import com.ss.android.ugc.aweme.feed.quick.component.digg.GlobalDiggStateManager;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.service.INearbyService;
import com.ss.android.ugc.aweme.feed.trigger.FeedDiggTrigger;
import com.ss.android.ugc.aweme.feed.utils.BlockInteractionPopupInfo;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.feed.utils.Source;
import com.ss.android.ugc.aweme.feed.widget.DiggAnimationLayout;
import com.ss.android.ugc.aweme.feed.widget.DiggAnimationView;
import com.ss.android.ugc.aweme.feed.widget.DiggAnimationViewV2;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.hotsoon.feed.service.IHotsoonFeedMobService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.metrics.LikeVideoEvent;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.awemepushapi.DefaultHubbleIHubblePushGuideServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.ugc.aweme.JumpTabInfoStruct;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.19aU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21607119aU extends IExtendBusinessFeedAsyncPresenter<InterfaceC1401080mSF, InterfaceC1328530kZE> implements C0W3M {
    public long A;
    public int B;
    public Context C;
    public final CompositeDisposable D;
    public C0W3N E;
    public C1074380dxJ F;
    public boolean G;
    public IPinchViewModel H;
    public final C144W I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f4529J;
    public boolean K;
    public boolean L;
    public final C21611319bA M;
    public final C21610619b3 N;

    /* renamed from: O, reason: collision with root package name */
    public final ViewOnClickListenerC21607019aT f4530O;
    public final InterfaceC792720UwV x;
    public long y;
    public boolean z;

    @Override // X.C1348700l5l
    public final String LJJIJ() {
        return "FeedDiggPresenter";
    }

    @Override // X.C1348700l5l
    public final boolean LJJIJL() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
    public final Class<InterfaceC1401080mSF> LJJJJ() {
        return InterfaceC1401080mSF.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
    public final Class<InterfaceC1328530kZE> LJJJJI() {
        return InterfaceC1328530kZE.class;
    }

    public C21607119aU() {
        this(null);
    }

    @Override // X.C1348700l5l
    public final void LJJIZ() {
        this.D.dispose();
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter
    public final InterfaceC861103Hy LJJJIL() {
        return new InterfaceC1401080mSF() { // from class: X.19Zc
            @Override // X.InterfaceC1401080mSF
            public final void LLJLLL() {
                try {
                    View viewLJJIJL = this.a.b.LJIIJ(R.id.f6f).LJJIJL();
                    if (viewLJJIJL != null) {
                        viewLJJIJL.performClick();
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.q.pre.FeedDiggPresenter$10", "performDiggClick", "java/lang/Throwable", ProfileManager.VERSION);
                    C1278390jGM.LIZIZ("FeedDiggPresenter", O.C("digg ability, try digg fail, error msg: ", th.getMessage()), th);
                }
            }
        };
    }

    public String LJJJZ() {
        return this.C.getString(R.string.__res_0x7f112493);
    }

    public final String LJJLIIIIJ() {
        FeedParam feedParamLJJ = this.g.LJJ();
        if (feedParamLJJ == null || feedParamLJJ.getPreviousPage() == null) {
            return "";
        }
        return feedParamLJJ.getPreviousPage();
    }

    public final Bundle LJJLI() {
        String string;
        String aid = "";
        if (TextUtils.equals(this.i, "homepage_hot")) {
            string = "";
        } else {
            string = this.C.getString(R.string.__res_0x7f115099);
        }
        Aweme aweme = this.h;
        if (aweme != null) {
            aid = aweme.getAid();
        }
        C0VSS c0vss = new C0VSS();
        c0vss.LIZ.putString("login_title", string);
        c0vss.LIZ.putString("group_id", aid);
        c0vss.LIZ.putString("log_pb", C16EO.LJIJ(aid));
        return c0vss.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedAsyncPresenter, X.C1348700l5l, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        super.mustUnbind();
        EventBusWrapper.unregister(this);
        C144W c144w = this.I;
        c144w.getClass();
        EventBusWrapper.unregister(c144w);
        if (!C087200Eh.LIZ) {
            C21611319bA c21611319bA = this.M;
            c21611319bA.LIZ = null;
            c21611319bA.LIZIZ = null;
            WeakHashMap<InterfaceC1067880dmp, C14C3> weakHashMap = GlobalDiggStateManager.LIZ;
            GlobalDiggStateManager.LIZLLL(this.N);
        }
    }

    public final void LJJJJLL() {
        long diggCount;
        boolean z;
        float fLJIILJJIL;
        View viewLJJIJL;
        if (this.h == null) {
            return;
        }
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(this.h.getAid());
        if (awemeById != null && awemeById != this.h && awemeById.getStatistics() == this.h.getStatistics() && this.h.getStatistics() != null) {
            Aweme aweme = this.h;
            aweme.setStatistics(aweme.getStatistics().m839clone());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dig prepare, aid = ");
        sb.append(this.h.getAid());
        C1278390jGM.LIZJ("FeedDiggPresenter", StringBuilderCache.release(sb));
        if (this.h.getStatistics() == null) {
            diggCount = 0;
        } else {
            diggCount = this.h.getStatistics().getDiggCount();
        }
        this.y = diggCount;
        this.A = diggCount;
        this.B = this.h.getUserDigg();
        this.b.LJIIJ(R.id.f6f).LJFF(this.f4530O);
        this.b.LJIIJ(R.id.f6g).LJFF(this.f4530O);
        this.b.LJIIJ(R.id.f64).LJFF(this.f4530O);
        if (LeftHandEnlargeAb.LIZIZ("digg") && LeftHandEnlargeAb.LIZ(this.g) && (viewLJJIJL = this.b.LJIIJ(R.id.f64).LJIJJLI().LJJIJL()) != null) {
            ARunnableS11S0210000_44 aRunnableS11S0210000_44 = new ARunnableS11S0210000_44(this, FeedRightMenuEnlargeHelper.LIZIZ(), viewLJJIJL, 1);
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                aRunnableS11S0210000_44.run();
            } else {
                TimonTransmit.android_view_View_post(viewLJJIJL, aRunnableS11S0210000_44);
            }
        }
        TimonTransmit.android_view_View_post(this.c, new ARunnableS380S0100000_44(this, 60));
        this.b.LJIIJ(R.id.f55).LJJIJLIJ(0);
        this.b.LJIIJ(R.id.f6g).LJJIJLIJ(0);
        if (this.h.getUserDigg() == 1) {
            z = true;
        } else {
            z = false;
        }
        LJJLL(z, false, false, this.h);
        if (this.b.LJIIJ(R.id.f55).LJJIJIL() instanceof DiggAnimationLayout) {
            this.b.LJJ(new AObjectS522S0100000_44(this, 23));
        }
        if (!C2265751DfW.LIZIZ.LIZJ() && !FeedLargeScreenAdaption.LIZJ()) {
            fLJIILJJIL = DiggUISizeManager.LIZLLL();
        } else {
            fLJIILJJIL = DiggPadUISizeManager.LJIILJJIL(this.C);
        }
        this.b.LJIIJ(R.id.f6g).LJJIJ(C817430VvG.LIZ(Float.valueOf(fLJIILJJIL)), 1);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.19b3] */
    public C21607119aU(InterfaceC792720UwV interfaceC792720UwV) {
        this.D = new CompositeDisposable();
        this.E = null;
        this.F = null;
        this.G = false;
        this.H = null;
        this.I = new C144W();
        this.f4529J = false;
        this.M = new C21611319bA();
        this.N = new InterfaceC1067880dmp() { // from class: X.19b3
            @Override // X.InterfaceC1067880dmp
            public final void LIZIZ(Set set, boolean z) {
                C21607119aU.LJJJJL(this.a, set, z);
            }
        };
        this.f4530O = new ViewOnClickListenerC21607019aT(this);
        this.x = interfaceC792720UwV;
    }

    private void LJJJJLI(LikeVideoEvent likeVideoEvent) {
        MixStruct mixInfo;
        Aweme aweme = this.h;
        if (aweme != null && (mixInfo = aweme.getMixInfo()) != null && C1699130uCy.LJIIL(mixInfo)) {
            String str = mixInfo.mixId;
            if (!TextUtils.isEmpty(str)) {
                likeVideoEvent.LIZLLL("playlist_id", str);
            }
            String gameContentCollectionId = mixInfo.getGameContentCollectionId();
            if (!TextUtils.isEmpty(gameContentCollectionId)) {
                likeVideoEvent.LIZLLL("game_content_collection_id", gameContentCollectionId);
            }
        }
    }

    private void LJJLIIIJLLLLLLLZ(Aweme aweme) {
        if (aweme == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", C16EO.LIZJ(aweme));
        eventMapBuilderNewBuilder.appendParam("enter_from", this.i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_first_item_encourage", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedDiggPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedDiggPresenter", "logShowEncourage", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }

    public final String LJJJJZ(String str) {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedViewHolder currentViewHolderP;
        VideoItemParams videoItemParams;
        VideoItemParams videoItemParams2 = this.g;
        if (videoItemParams2 != null && (interfaceC1659530tB6 = videoItemParams2.mFeedContext) != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null && (videoItemParams = currentViewHolderP.getVideoItemParams()) != null && videoItemParams.isVisualSpeechShow) {
            return "ai_to_text";
        }
        if (DetailPagePanelProxy.LJFF(this.g)) {
            return "title_toast";
        }
        return str;
    }

    public final String LJJLIIIJ(Aweme aweme) {
        Fragment fragment;
        JSONObject searchParamsFromPipeline;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        VideoItemParams videoItemParams = this.g;
        if (videoItemParams == null || (fragment = videoItemParams.fragment) == null || (searchParamsFromPipeline = EventTrackingUtils.getSearchParamsFromPipeline(aweme, fragment.getActivity())) == null || searchParamsFromPipeline.length() <= 0 || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(searchParamsFromPipeline)) == null) {
            return C1994307ko.Yk1(this.C).getSearchParams();
        }
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final void LJJLJLI(String str) {
        int i;
        Context context = this.C;
        if (this.z) {
            i = R.string.__res_0x7f110dc7;
        } else {
            i = R.string.__res_0x7f110dc9;
        }
        Object[] objArr = new Object[1];
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        this.b.LJIIJ(R.id.f64).LJII(context.getString(i, objArr));
    }

    public static String LJJJLIIL(boolean z) {
        if (z) {
            if (!C1328330kYu.LIZIZ.LJ()) {
                if (AppContextManager.INSTANCE.isHotsoon()) {
                    if (!AccountProxyService.userService().isLogin()) {
                        return "unlogin_like";
                    }
                    return "like";
                }
                return DiggNotCheckLoginExperiment.LIZJ();
            }
            return "like";
        }
        if (!C1328330kYu.LIZIZ.LJ()) {
            if (AppContextManager.INSTANCE.isHotsoon()) {
                if (!AccountProxyService.userService().isLogin()) {
                    return "unlogin_like_cancel";
                }
                return "like_cancel";
            }
            return DiggNotCheckLoginExperiment.LIZIZ();
        }
        return "like_cancel";
    }

    public final void LJJLIIIJJIZ(Aweme aweme) {
        if (this.C != null && aweme != null && !this.z && aweme.getUserDigg() == 0) {
            this.y++;
            this.f3253m.bl1(5, "video_digg");
            LJJLL(true, false, false, aweme);
            if (this.b.LJIIJ(R.id.f55).LJJIJIL() instanceof DiggAnimationLayout) {
                DiggAnimationLayout diggAnimationLayout = (DiggAnimationLayout) this.b.LJIIJ(R.id.f55).LJJIJIL();
                diggAnimationLayout.getClass();
                View view = diggAnimationLayout.a.get(diggAnimationLayout.getType());
                if (view instanceof DiggAnimationViewV2) {
                    DiggAnimationViewV2 diggAnimationViewV2 = (DiggAnimationViewV2) view;
                    diggAnimationViewV2.getClass();
                    diggAnimationViewV2.getAnimController().LIZ(diggAnimationLayout, diggAnimationViewV2);
                } else if (view instanceof DiggAnimationView) {
                    ((DiggAnimationView) view).LJIIIIZZ();
                }
            }
            LJJLIIIJLJLI(aweme, "click_double_like");
            C1655810t56 c1655810t56 = this.n;
            if (c1655810t56 != null) {
                c1655810t56.f3557t.postValue(aweme);
            }
        }
    }

    public final void LJJLIIJ(Boolean bool) {
        this.G = bool.booleanValue();
        if (bool.booleanValue()) {
            C21608319ag.LIZ(50, this.h);
            if (this.C.getResources().getString(R.string.__res_0x7f111a84).equals(this.b.LJIIJ(R.id.f6g).LJIIJJI())) {
                LJJLIIIJLLLLLLLZ(this.h);
                return;
            }
            return;
        }
        C21608319ag.LIZ(150, this.h);
    }

    @Subscribe
    public void onEventDiggUpdate(C788780Uq9 c788780Uq9) {
        if (C087200Eh.LIZ && c788780Uq9 != null && TextUtils.equals(c788780Uq9.LIZ, C16EO.LIZIZ(this.h))) {
            Aweme aweme = this.h;
            LJJLL(c788780Uq9.LIZIZ, false, true, aweme);
            FeedParam feedParamLJJ = this.g.LJJ();
            String from = "";
            if (feedParamLJJ != null && feedParamLJJ.getFrom() != null) {
                from = feedParamLJJ.getFrom();
            }
            if (TextUtils.equals(from, "from_chat")) {
                aweme.setUserDigg(c788780Uq9.LIZIZ ? 1 : 0);
                aweme.setDiggClicked(1);
            }
            if (c788780Uq9.LIZIZ) {
                Lazy lazy = FeedExposureStatusManager.LIZ;
                FeedExposureStatusManager.LIZIZ(aweme, this.i);
            }
            LJJLIIIJJI(c788780Uq9.LIZIZ ? 1 : 0);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventDoDiggUpdateCmdEvent(C780380Ucb c780380Ucb) {
        if (c780380Ucb != null && TextUtils.equals(c780380Ucb.LIZ, C16EO.LIZIZ(this.h)) && !TextUtils.equals(FamiliarFeedService.INSTANCE.getFamiliarFeedStaticsService().LJII(true), c780380Ucb.LIZIZ) && TextUtils.equals(c780380Ucb.LIZJ, this.i) && this.G) {
            try {
                this.b.LJIIJ(R.id.f6f).LJJIJIL().performClick();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.q.pre.fee54", "oedodigucme", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // X.C1348700l5l
    public void LJJIJLIJ(Fragment fragment) {
        final C0V20 c0v20LIZ;
        this.C = this.a.context();
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) this.a.vmOfFragment(FeedItemFragmentVM.class, fragment);
        feedItemFragmentVM.z.observe(fragment, new AbstractC1321470kNq<Aweme>() { // from class: X.19ad
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Aweme aweme) {
                long diggCount;
                Aweme aweme2 = aweme;
                if (aweme2 != null && aweme2.isAd()) {
                    C21607119aU c21607119aU = this.a;
                    boolean z = true;
                    if (aweme2.getUserDigg() != 1) {
                        z = false;
                    }
                    Aweme aweme3 = c21607119aU.h;
                    if (aweme3 != null) {
                        c21607119aU.z = z;
                        if (aweme3.getStatistics() == null) {
                            diggCount = 0;
                        } else {
                            diggCount = c21607119aU.h.getStatistics().getDiggCount();
                        }
                        c21607119aU.y = diggCount;
                        if (diggCount < 0) {
                            c21607119aU.y = 0L;
                        }
                        long j = c21607119aU.y;
                        Aweme aweme4 = c21607119aU.h;
                        c21607119aU.b.LJIIJ(R.id.f55).LJJI(z);
                        String strLJJL = c21607119aU.LJJL(j, aweme4);
                        c21607119aU.b.LJIIJ(R.id.f6g).LJJIII(strLJJL);
                        c21607119aU.LJJLJLI(strLJJL);
                    }
                }
            }
        });
        feedItemFragmentVM.B.observe(fragment, new C21609119ao(this));
        feedItemFragmentVM.y.observe(fragment, new AbstractC1321470kNq<Aweme>() { // from class: X.19ax
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Aweme aweme) {
                this.a.LJJJJLL();
            }
        });
        feedItemFragmentVM.B4.observe(fragment, new C21608919am(this, feedItemFragmentVM));
        feedItemFragmentVM.D.observe(fragment, new AbstractC1321470kNq<VideoItemParams>() { // from class: X.19az
            @Override // X.AbstractC1321470kNq
            public final void LIZ(VideoItemParams videoItemParams) {
                this.a.LJJJJLL();
            }
        });
        C792950Uws.LIZIZ(feedItemFragmentVM.b, fragment, this.f, new AbstractC1321470kNq<Boolean>() { // from class: X.19b0
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                this.a.LJJLIIJ(bool);
            }
        });
        this.H = FeedPinchService.INSTANCE.getPinchViewModel(this.a.activity(), this.i);
        this.n = (C1655810t56) this.a.vmOfFragment(C1655810t56.class, this.g.feedItemFragment);
        if (InteractionLikeAlienationOptExp.LIZ()) {
            InterfaceC792720UwV interfaceC792720UwV = this.x;
            if (interfaceC792720UwV == null) {
                c0v20LIZ = null;
            } else {
                c0v20LIZ = interfaceC792720UwV.LIZ();
            }
            final AObjectS522S0100000_44 aObjectS522S0100000_44 = new AObjectS522S0100000_44(this, 24);
            final AObjectS522S0100000_44 aObjectS522S0100000_442 = new AObjectS522S0100000_44(this, 25);
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            InterfaceC852610XQa interfaceC852610XQaLIZLLL = C853320XSt.LIZIZ.LIZLLL("feed");
            if (interfaceC852610XQaLIZLLL != null) {
                interfaceC852610XQaLIZLLL.LJ(fragment, new C0XT1() { // from class: X.19af
                    @Override // X.C0XT1
                    public final int LIZ() {
                        return 10000;
                    }

                    @Override // X.C0XT1
                    public final void LIZIZ(C852660XQf msg) {
                        final DiggAnimationLayout diggAnimationLayout;
                        final Aweme awemeInvoke;
                        MainArchCommon mainArchCommon;
                        DiggAlienationInfo diggAlienationInfo;
                        String gaiyaToken;
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        View viewInvoke = aObjectS522S0100000_44.invoke();
                        if ((viewInvoke instanceof DiggAnimationLayout) && (diggAnimationLayout = (DiggAnimationLayout) viewInvoke) != null && (awemeInvoke = aObjectS522S0100000_442.invoke()) != null && (mainArchCommon = awemeInvoke.mainArchCommon) != null && (diggAlienationInfo = mainArchCommon.diggAlienationInfo) != null && (gaiyaToken = diggAlienationInfo.getGaiyaToken()) != null) {
                            final InterfaceC815030VrO interfaceC815030VrO = c0v20LIZ;
                            if (!Intrinsics.areEqual("common", diggAnimationLayout.getType()) && awemeInvoke.diggBtnType != null && Intrinsics.areEqual(msg.LIZLLL(), gaiyaToken)) {
                                TimonTransmit.android_view_View_post(diggAnimationLayout, new Runnable() { // from class: X.0Vqq
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        diggAnimationLayout.setType(null);
                                        diggAnimationLayout.LIZJ(awemeInvoke, interfaceC815030VrO);
                                    }
                                });
                            }
                        }
                    }
                });
            }
        }
        AwemePaasTargetUtilsKt.call(new AObjectS205S0200000_44(this, (C1025120cfr) fragment, 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJLL(Exception exc) {
        boolean z;
        C1025120cfr c1025120cfr;
        int i;
        Aweme aweme = this.h;
        ComponentActivity componentActivity = (ComponentActivity) this.a.activityNullable();
        if (!C1279540jID.LIZ(componentActivity, componentActivity, new BlockInteractionPopupInfo(Source.DIGG, exc))) {
            Context context = this.C;
            T t2 = this.E.mModel;
            if (t2 != 0 && ((AbstractC1074370dxI) t2).LJIIJJI() == 1) {
                i = R.string.__res_0x7f112497;
            } else {
                i = R.string.__res_0x7f11b4dc;
            }
            C819590Vyk.LJFF(context, exc, i);
        }
        if (this.C != null && aweme != null) {
            if (!this.z) {
                this.y++;
                z = true;
            } else {
                this.y--;
                z = false;
            }
            LJJLL(z, true, false, aweme);
            if (this.g != null && !TextUtils.isEmpty(aweme.getAid()) && (c1025120cfr = this.g.feedItemFragment) != null && c1025120cfr.getActivity() != null) {
                Iterator<InterfaceC1328530kZE> it = LJJJJIZL().iterator();
                while (it.hasNext()) {
                    it.next().onDiggFailed(this.a, this.g, this.h, this.i);
                }
                Iterator it2 = C547420LSf.LIZ(LJJJJIZL(), (FunctionReferenceImpl) DiggExtendEventHelper.LIZ(), C21609619at.LIZJ).iterator();
                while (it2.hasNext()) {
                    if (((InterfaceC1328530kZE) it2.next()).disableSendDiggUpdateFailedEvent()) {
                        return;
                    }
                }
                QLiveData<C21611919bG> qLiveData = ((FeedItemFragmentVM) this.a.vmOfFragment(FeedItemFragmentVM.class, this.g.feedItemFragment)).D4;
                aweme.getAid();
                qLiveData.postValue(new Object() { // from class: X.19bG
                });
            }
        }
    }

    public final void LJJLIIIJJI(int i) {
        Activity activity;
        if (i == 0) {
            this.K = true;
        }
        if (TextUtils.equals(this.g.getEventType(), "homepage_familiar") && i == 1 && (activity = (Activity) this.C) != null && activity.getIntent() != null && activity.getIntent().getExtras() != null && activity.getIntent().getExtras().getString("uri_string") != null && GoldBoosterDowngradeImpl.LIZ().getDiggTaskRequestStatus() && !this.K && !this.L) {
            Uri uri = Uri.parse(activity.getIntent().getExtras().getString("uri_string"));
            String queryParameter = uri.getQueryParameter("digg_task");
            String queryParameter2 = uri.getQueryParameter("token");
            if (queryParameter != null && queryParameter2 != null) {
                Context currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity == null) {
                    currentActivity = this.C;
                }
                GoldBoosterDowngradeImpl.LIZ().requestDiggTask(this.h, queryParameter2, currentActivity, new AObjectS313S0100000_22(this, 4));
            }
        }
    }

    @Override // X.C0W3M
    public final void onItemDiggFailed(Exception exc) {
        Activity currentActivity;
        int awemeType;
        Context context = this.C;
        if (context instanceof Activity) {
            currentActivity = (Activity) context;
        } else if ((context instanceof ContextThemeWrapper) && (((ContextWrapper) context).getBaseContext() instanceof Activity)) {
            currentActivity = (Activity) ((ContextWrapper) this.C).getBaseContext();
        } else {
            currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        }
        if (currentActivity == null || !this.z || ((!TextUtils.equals(this.i, "homepage_hot") && !TextUtils.equals(this.i, "homepage_familiar")) || !C813750VpK.LIZ(currentActivity, exc, new C21607619aZ(this, exc)))) {
            LJJJLL(exc);
        }
        Aweme aweme = this.h;
        if (aweme != null) {
            awemeType = aweme.getAwemeType();
        } else {
            awemeType = -1;
        }
        String strLIZ = C2178271A6s.LIZ(exc);
        String strLJFF = C21629519e6.LJFF(this.h);
        boolean z = this.z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("视频 ");
        sb.append(strLJFF);
        sb.append(' ');
        sb.append(C14CW.LIZ(z));
        sb.append(" 请求失败, logId ");
        sb.append(strLIZ);
        sb.append(' ');
        C21611019b7 c21611019b7LIZ = C2178261A6r.LIZ(exc);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("errorType：");
        sb2.append(c21611019b7LIZ.LIZ);
        sb2.append(" errorCode：");
        sb2.append(c21611019b7LIZ.LIZIZ);
        sb2.append(" errorMsg：");
        sb2.append(c21611019b7LIZ.LIZJ);
        sb.append(StringBuilderCache.release(sb2));
        ALog.i("TAGFeedDiggLogger", StringBuilderCache.release(sb));
        String strLJFF2 = C21629519e6.LJFF(this.h);
        String str = this.i;
        if (strLJFF2 != null) {
            C21611019b7 c21611019b7LIZ2 = C2178261A6r.LIZ(exc);
            Pair[] pairArr = new Pair[5];
            String strLIZ2 = C2178271A6s.LIZ(exc);
            if (strLIZ2 == null) {
                strLIZ2 = "";
            }
            pairArr[0] = TuplesKt.to("log_id", strLIZ2);
            pairArr[1] = TuplesKt.to("enter_from", str);
            pairArr[2] = TuplesKt.to("error_code", String.valueOf(c21611019b7LIZ2.LIZIZ));
            pairArr[3] = TuplesKt.to("error_desc", c21611019b7LIZ2.LIZJ);
            pairArr[4] = TuplesKt.to("group_id", strLJFF2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_digg_error_monitor", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.feed.utils.FeedDiggLogger", "com.ss.android.ugc.aweme.feed.utils.FeedDiggLogger", "reportDiggFailed", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V", ProfileManager.VERSION);
        }
        C2178271A6s.LIZJ(awemeType, "feed_digg_api_monitor", strLIZ, this.i, exc);
    }

    public void onItemDiggSuccess(androidx.core.util.Pair<String, Integer> pair) throws JSONException {
        Aweme aweme;
        String str;
        int awemeType;
        VideoItemParams videoItemParams;
        Aweme aweme2;
        Integer num;
        Aweme aweme3;
        NearbyBubbleStruct nearbyBubbleStruct;
        Integer num2;
        Integer num3;
        int iIntValue;
        String str2;
        Aweme aweme4;
        C1025120cfr c1025120cfr;
        String str3 = pair.first;
        int iIntValue2 = pair.second.intValue();
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(str3);
        Aweme aweme5 = this.h;
        if (aweme5 != null && TextUtils.equals(aweme5.getAid(), str3) && aweme5 != awemeById) {
            aweme5.setUserDigg(iIntValue2);
            AwemeStatistics statistics = aweme5.getStatistics();
            if (statistics != null) {
                if (iIntValue2 == 1) {
                    statistics.setDiggCount(statistics.getDiggCount() + 1);
                } else {
                    statistics.setDiggCount(statistics.getDiggCount() - 1);
                }
            }
        }
        DefaultHubbleIHubblePushGuideServiceImpl.LIZJ().LIZ();
        Iterator<InterfaceC1328530kZE> it = LJJJJIZL().iterator();
        while (it.hasNext()) {
            it.next().onDiggSuccess(this.a, this.g, this.h, this.i, pair);
        }
        String str4 = pair.first;
        boolean zLIZ = C709902j8.LIZ(pair.second, 1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("视频 ");
        sb.append(str4);
        sb.append(' ');
        sb.append(C14CW.LIZ(zLIZ));
        sb.append(" 请求成功");
        ALog.i("TAGFeedDiggLogger", StringBuilderCache.release(sb));
        if (C709902j8.LIZ(pair.second, 1)) {
            ReportFeedAdAction.RetrofitApi retrofitApi = ReportFeedAdAction.LIZ;
            ReportFeedAdAction.LIZIZ(this.i, this.h, 2);
            C0I7C.a.LIZ(this.C, ActionType.DIGG);
        }
        try {
            if ("xtab_homepage_video".equals(this.g.getEventType()) || "order_center_video".equals(this.g.getEventType()) || SettingsManager.getInstance().getBooleanValue("digg_event_to_jsb_switch", true)) {
                JSONObject jSONObject = new JSONObject();
                if (pair.second.intValue() != 1) {
                    jSONObject.put("like_state", Boolean.FALSE);
                } else {
                    jSONObject.put("like_state", Boolean.TRUE);
                }
                Aweme aweme6 = this.h;
                if (aweme6 != null && aweme6.getStatistics() != null) {
                    jSONObject.put("number", this.h.getStatistics().getDiggCount());
                }
                Aweme aweme7 = this.h;
                if (aweme7 != null && aweme7.getAid() != null) {
                    jSONObject.put("video_id", this.h.getAid());
                }
                EventCenter.enqueueEvent(new Event("aweme.like.state.change", System.currentTimeMillis(), new DefaultXReadableMapImpl(jSONObject)));
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee54", "oitdigsu", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.f3253m.bl1(pair, "digg_success");
        VideoItemParams videoItemParams2 = this.g;
        if (videoItemParams2 != null && (c1025120cfr = videoItemParams2.feedItemFragment) != null && c1025120cfr.getActivity() != null) {
            ((C1655810t56) this.a.vmOfFragment(C1655810t56.class, this.g.feedItemFragment)).o.setValue(pair);
            ((FeedItemFragmentVM) this.a.vmOfFragment(FeedItemFragmentVM.class, this.g.feedItemFragment)).G.setValue(pair.first);
        }
        C21629419e5 c21629419e5 = new C21629419e5(13, pair.first);
        c21629419e5.LJJIJIIJI = pair.second;
        EventBusWrapper.post(c21629419e5);
        C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
        if (!c2401111IsM.LJLILLLLZI() && (aweme4 = this.h) != null && aweme4.getCity() != null && TextUtils.equals(this.h.getCity(), C1006140cBF.LIZJ()) && TextUtils.equals(this.i, "homepage_hot") && C0W1N.LIZIZ.LIZIZ().booleanValue() && C709902j8.LIZ(pair.second, 1) && C0HUT.LIZJ.LIZ(AccountProxyService.userService().getCurUser().getUid()).booleanValue()) {
            DmtToast.makeNeutralToast(this.C, R.string.__res_0x7f1183aa).show();
        }
        if ((this.i.equals("from_topic_detail") || this.i.equals("challenge")) && (aweme = this.h) != null && (str = pair.first) != null && pair.second != null && str.equals(aweme.getAid())) {
            aweme.setUserDigg(pair.second.intValue());
        }
        IHitRankService.LIZ.getClass();
        C194868115r.LIZ();
        C421970GZs.LIZ.LIZ(4, this.h);
        Aweme aweme8 = this.h;
        if (aweme8 != null) {
            awemeType = aweme8.getAwemeType();
        } else {
            awemeType = -1;
        }
        C2178271A6s.LIZJ(awemeType, "feed_digg_api_monitor", null, this.i, null);
        if (this.h != null) {
            if (this.z) {
                str2 = "video_digg";
            } else {
                str2 = "video_digg_cancel";
            }
            HashMap map = new HashMap();
            map.put("is_digged", Integer.valueOf(this.z ? 1 : 0));
            EventBusWrapper.post(new C889680YoV(this.h.getAid(), str2, this.i, new JSONObject(map)));
            List<JumpTabInfoStruct> list = this.h.jumpTabInfoList;
            if (list != null && list.size() > 0 && this.z) {
                EventBusWrapper.post(new C1073040dv9(this.h.getAid(), TabLandGuideTriggerEventType.Digg));
            }
            if (!FeedTabLandingExperiment.LIZJ) {
                Lazy lazy = TabLandGuideStrategy.LIZ;
                if (!TabLandGuideStrategy.LJIILJJIL(this.h.getAid()) && this.z) {
                    EventBusWrapper.post(TabLandGuideTriggerEventType.Digg);
                }
            }
        }
        if (!c2401111IsM.LJLILLLLZI()) {
            if ("homepage_hot".equals(this.i) && (aweme3 = this.h) != null && (nearbyBubbleStruct = aweme3.nearbyTabBubble) != null && (((num2 = nearbyBubbleStruct.nearbyTabBubbleType) == null || (iIntValue = num2.intValue()) == 0 || iIntValue == 1) && (num3 = pair.second) != null && num3.intValue() == 1)) {
                c2401111IsM.LJJJJI(this.a.activity(), this.h.getAid(), "digg", 1);
            }
            if ("homepage_hot".equals(this.i) && this.h != null && (num = pair.second) != null && num.intValue() == 1) {
                c2401111IsM.LLJLLL(this.k, this.a.activity(), this.h, this.i, "like_video");
            }
        }
        if (this.C != null && (videoItemParams = this.g) != null && videoItemParams.feedItemFragment != null && (aweme2 = this.h) != null && TextUtils.equals(pair.first, aweme2.getAid())) {
            C1025120cfr c1025120cfr2 = this.g.feedItemFragment;
            FeedDiggTrigger feedDiggTrigger = FeedDiggTrigger.LIZ;
            feedDiggTrigger.getClass();
            PopViewManager.LJIIIIZZ(c1025120cfr2, new String[]{C0LNW.LIZ(feedDiggTrigger)}, new AObjectS331S0200000_19(this, pair, 1));
            PopViewManager.LJIIJJI(C112J.LIZIZ(this.C, this.g.feedItemFragment), feedDiggTrigger);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [int] */
    /* JADX WARN: Type inference failed for: r7v5 */
    public final void LJJLIIIJILLIZJL(Aweme aweme) {
        boolean z;
        boolean z2;
        boolean z3;
        String vsResultId;
        ?? Eg1;
        String creationId;
        HashMap<String, String> logExtra;
        C1025120cfr c1025120cfr;
        String strLJJJJZ = null;
        if (this.C != null && aweme != null) {
            this.f3253m.bl1(aweme, "handle_digg_click");
            String strLIZIZ = C16EO.LIZIZ(aweme);
            boolean z4 = this.z;
            int userDigg = aweme.getUserDigg();
            int i = this.B;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("视频 ");
            sb.append(strLIZIZ);
            sb.append(" 被 ");
            sb.append(C14CW.LIZ(!z4));
            sb.append(", aweme digg: ");
            if (userDigg == 1) {
                z = true;
            } else {
                z = false;
            }
            sb.append(C14CW.LIZ(z));
            sb.append(", origin digg: ");
            if (i == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb.append(C14CW.LIZ(z2));
            ALog.i("TAGFeedDiggLogger", StringBuilderCache.release(sb));
            if (!this.z) {
                C12L3.LIZ(aweme, "like");
            }
            if (!this.z && aweme.getUserDigg() == 0) {
                this.f3253m.bl1(5, "video_digg");
                this.y++;
                LJJLL(true, true, false, aweme);
                C202371140g.LIZIZ("like", null);
                aweme.setDiggSelected(1);
                LJJLIIIJLJLI(aweme, "click_like");
                C1655810t56 c1655810t56 = this.n;
                if (c1655810t56 != null) {
                    c1655810t56.f3557t.postValue(aweme);
                    return;
                }
                return;
            }
            if (this.z && aweme.getUserDigg() != 0) {
                this.f3253m.bl1(6, "video_digg");
                this.y--;
                LJJLL(false, true, false, aweme);
                aweme.setDiggSelected(0);
                C202371140g.LIZJ(C202371140g.LIZ, "like", 0L, null, 6);
                if (!NetworkStateManager.getInstance().LIZ()) {
                    DmtToast.makeNegativeToast(this.C, R.string.network_unavailable).show();
                    return;
                }
                this.K = true;
                LikeVideoEvent likeVideoEvent = new LikeVideoEvent(LJJJLIIL(false));
                if (TextUtils.isEmpty(C1994307ko.Yk1(this.C).getVsResultId())) {
                    vsResultId = C16EO.LIZIZ(aweme);
                } else {
                    vsResultId = C1994307ko.Yk1(this.C).getVsResultId();
                }
                if (TextUtils.equals(this.i, "others_homepage") || TextUtils.equals(this.i, "personal_homepage")) {
                    if (!TextUtils.isEmpty(C1994307ko.Yk1(this.C).getSearchPage())) {
                        likeVideoEvent.LIZLLL("search_page", C1994307ko.Yk1(this.C).getSearchPage());
                    }
                    likeVideoEvent.LIZLLL("search_result_id", C16EO.LIZIZ(aweme));
                }
                IPinchViewModel iPinchViewModel = this.H;
                if (iPinchViewModel != null) {
                    Eg1 = iPinchViewModel.Eg1();
                } else {
                    Eg1 = 0;
                }
                if (this.g != null && !TextUtils.isEmpty(aweme.getAid()) && (c1025120cfr = this.g.feedItemFragment) != null && c1025120cfr.getActivity() != null && !C1328330kYu.LIZIZ.LJ()) {
                    Iterator<InterfaceC1328530kZE> it = LJJJJIZL().iterator();
                    while (it.hasNext()) {
                        it.next().onUnDiggClick(aweme, this.i);
                    }
                    Iterator it2 = C547420LSf.LIZ(LJJJJIZL(), (FunctionReferenceImpl) DiggExtendEventHelper.LIZIZ(), C21609619at.LIZLLL).iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (((InterfaceC1328530kZE) it2.next()).disableSendDiggViewClickEvent()) {
                                break;
                            }
                        } else {
                            ((FeedItemFragmentVM) this.a.vmOfFragment(FeedItemFragmentVM.class, this.g.feedItemFragment)).z4.postValue(new C1074500dxV(this.z, aweme.getAid()));
                            break;
                        }
                    }
                }
                if (aweme.getStatistics() != null && aweme.getAwemeType() == 122) {
                    likeVideoEvent.LIZLLL("like_cnt", String.valueOf(aweme.getStatistics().getDiggCount()));
                }
                likeVideoEvent.LIZLLL("search_params", LJJLIIIJ(aweme));
                if (C1994307ko.Yk1(this.C).getIsInMentionFeed()) {
                    String mentionPlayMethod = C1994307ko.Yk1(this.C).getMentionPlayMethod();
                    String accountType = C1994307ko.Yk1(this.C).getAccountType();
                    if (!TextUtils.isEmpty(mentionPlayMethod)) {
                        likeVideoEvent.LIZLLL("mention_play_method", mentionPlayMethod);
                    }
                    likeVideoEvent.LIZLLL("account_type", accountType);
                }
                likeVideoEvent.LIZLLL("log_pb", C1972707hK.LIZ.LIZIZ(aweme.getRequestId()));
                if (aweme.getAuthorUid() != null) {
                    AccountProxyService.userService().isMe(aweme.getAuthorUid());
                }
                LJJJJLI(likeVideoEvent);
                for (Map.Entry entry : ((IHotsoonFeedMobService) ServiceManager.get().getService(IHotsoonFeedMobService.class)).LIZ(this.i).entrySet()) {
                    likeVideoEvent.LIZLLL((String) entry.getKey(), (String) entry.getValue());
                }
                if (aweme.getDcmInfo() != null) {
                    aweme.getDcmInfo().getDcm();
                }
                String str = this.i;
                if ("homepage_video_hotsoon".equals(str)) {
                    str = "homepage_hot";
                }
                if (this.i.equals("related_video_page") && (logExtra = C1994307ko.Yk1(this.C).getLogExtra()) != null) {
                    for (String str2 : logExtra.keySet()) {
                        likeVideoEvent.LIZLLL(str2, logExtra.get(str2));
                    }
                }
                if (aweme.isCopyRightLongVideo()) {
                    ILongVideoPlusService.CC.get().LJJIJIIJI(aweme, likeVideoEvent, this.i);
                }
                if (C1073000dv5.LIZJ(aweme)) {
                    likeVideoEvent.appendExtraParams(C03BK.LIZ(aweme));
                }
                if (!IMProxy.get().getExperimentService().LLIIIL()) {
                    likeVideoEvent.LIZLLL("share_id", C16EO.LJIILJJIL(aweme, C1994307ko.Yk1(this.C)));
                } else {
                    likeVideoEvent.LIZ(new C21611119b8(aweme, this.C));
                }
                if (TextUtils.isEmpty(null)) {
                    strLJJJJZ = LJJJJZ("click_like");
                }
                likeVideoEvent.LIZJ = str;
                likeVideoEvent.LJJLIIIJ = strLJJJJZ;
                likeVideoEvent.LJJJJJ = C14BS.LIZIZ.getMobService().LIZLLL(this.g.fragment);
                likeVideoEvent.LJJL = LJJLIIIIJ();
                likeVideoEvent.LJJJLZIJ = this.k;
                likeVideoEvent.LJJIIZI = C16EO.LIZIZ(aweme);
                likeVideoEvent.LJJJJIZL(aweme);
                likeVideoEvent.LJJJJI(C1994307ko.Yk1(this.C));
                FeedParam feedParamLJJ = this.g.LJJ();
                String aid = "";
                if (feedParamLJJ == null || feedParamLJJ.getCreationId() == null) {
                    creationId = "";
                } else {
                    creationId = feedParamLJJ.getCreationId();
                }
                likeVideoEvent.LJIIIZ = creationId;
                likeVideoEvent.LJLILLLLZI = Eg1;
                likeVideoEvent.LJJIL = C1994307ko.Yk1(this.C).getSearchId();
                likeVideoEvent.LJJIZ = C1994307ko.Yk1(this.C).getVsEnterFrom();
                likeVideoEvent.LJJJ = C1994307ko.Yk1(this.C).getVsEntranceType();
                likeVideoEvent.LJJJI = C1994307ko.Yk1(this.C).getVsSessionId();
                likeVideoEvent.LJJJIL = vsResultId;
                likeVideoEvent.LJJZZIII = C1994307ko.Yk1(this.C).getFromGroupId();
                C21629519e6.LJI(this.h);
                likeVideoEvent.appendExtraParams(C0YR2.LIZLLL(this.h, LJJJLIIL(false), this.i));
                C1067490dmC c1067490dmC = InterfaceC1067480dmB.h1;
                VideoItemParams videoItemParams = this.g;
                c1067490dmC.getClass();
                likeVideoEvent.LJIJJ(C1067490dmC.LIZIZ(videoItemParams), new String[0]);
                likeVideoEvent.LIZLLL("enable_hdr", C19897512mQ.LIZ(aweme));
                EventTrackingUtils.mergeBtmReportParams(likeVideoEvent, "c70244.d87179", this.b.LJIIJ(R.id.f55).LJJIJL());
                likeVideoEvent.post();
                MobClickHelper.onEvent(this.C, LJJJLIIL(false), this.i, aweme.getAid(), 0L, C09EF.LIZ(this.l, this.k, this.h, this.i));
                if (aweme.getAwemeType() != 34) {
                    if (!C08EC.LIZ()) {
                        if (aweme.getAid() != null) {
                            aid = aweme.getAid();
                        }
                        LJJLIL(aid, aweme, 0);
                    } else {
                        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                        if (aweme.getAid() != null) {
                            aid = aweme.getAid();
                        }
                        iAwemeServiceLJIJI.LIZJ(0, aid);
                    }
                } else {
                    FeedRawAdLogServiceImpl.LJLLI().LJLJLJ(this.C, aweme);
                }
                C21608319ag.LIZ(100, this.h);
                return;
            }
            if (aweme.getUserDigg() == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.z = z3;
            LJJLL(z3, true, false, aweme);
            if (this.z) {
                this.y++;
                return;
            } else {
                this.y--;
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("handleDiggClick:");
        sb2.append(this.C);
        sb2.append(",aweme:");
        sb2.append(aweme);
        C1278390jGM.LIZIZ("FeedDiggPresenter", StringBuilderCache.release(sb2), null);
    }

    public final String LJJL(long j, Aweme aweme) {
        if (C2026907q4.LIZIZ(aweme)) {
            return String.valueOf(0);
        }
        if (j <= 0) {
            return LJJJZ();
        }
        if (!C1ISK.LIZIZ.LJIIL(aweme)) {
            if (this.z) {
                return this.C.getString(R.string.__res_0x7f11507d);
            }
            return LJJJZ();
        }
        return C1077650e2a.LIZ.LIZ(j, LJJJZ());
    }

    @Override // X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams videoItemParams) {
        this.E = new C0W3N();
        C1074380dxJ c1074380dxJ = new C1074380dxJ();
        this.F = c1074380dxJ;
        this.E.bindModel(c1074380dxJ);
        this.E.LJJ(this);
        EventBusWrapper.register(this);
        C144W c144w = this.I;
        c144w.getClass();
        EventBusWrapper.register(c144w);
        if (!C087200Eh.LIZ) {
            WeakHashMap<InterfaceC1067880dmp, C14C3> weakHashMap = GlobalDiggStateManager.LIZ;
            GlobalDiggStateManager.LIZIZ(this.N, getQContext().lifecycleOwner());
        }
        LJJJJLL();
        this.b.LJJ(new AObjectS346S0200000_44(this, view, 9));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void LJJLIIIJLJLI(Aweme aweme, String str) {
        String vsResultId;
        boolean z;
        String str2;
        int type;
        HashMap<String, String> logExtra;
        String previousPagePosition;
        String creationId;
        String tabName;
        String str3;
        JSONObject jSONObject;
        IPinchViewModel pinchViewModel;
        C1025120cfr c1025120cfr;
        String str4 = str;
        int iEg1 = 0;
        if (this.g != null && !TextUtils.isEmpty(aweme.getAid()) && (c1025120cfr = this.g.feedItemFragment) != null && c1025120cfr.getActivity() != null && !C1328330kYu.LIZIZ.LJ()) {
            Iterator<InterfaceC1328530kZE> it = LJJJJIZL().iterator();
            while (it.hasNext()) {
                it.next().onDiggClick(aweme, this.i);
            }
            Iterator it2 = C547420LSf.LIZ(LJJJJIZL(), (FunctionReferenceImpl) DiggExtendEventHelper.LIZIZ(), C21609619at.LIZLLL).iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((InterfaceC1328530kZE) it2.next()).disableSendDiggViewClickEvent()) {
                        break;
                    }
                } else {
                    ((FeedItemFragmentVM) this.a.vmOfFragment(FeedItemFragmentVM.class, this.g.feedItemFragment)).z4.postValue(new C1074500dxV(this.z, aweme.getAid()));
                    break;
                }
            }
        }
        EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
        eventJsonBuilder.addValuePair("log_pb", C1972707hK.LIZ.LIZIZ(aweme.getRequestId()));
        eventJsonBuilder.addValuePair("author_id", C16EO.LIZJ(aweme));
        eventJsonBuilder.addValuePair("request_id", C16EO.LJJIIZ(this.k, aweme));
        eventJsonBuilder.addValuePair("is_photo", C16EO.LJIILLIIL(aweme));
        eventJsonBuilder.addValuePair("g_duration", C16EO.LJ(aweme));
        if (!TextUtils.isEmpty(C16EO.LJJIFFI(aweme))) {
            eventJsonBuilder.addValuePair("poi_id", C16EO.LJJIFFI(aweme));
        }
        String aid = "";
        if (C16EO.LJJJJJ(this.i)) {
            eventJsonBuilder.addValuePair("poi_type", C16EO.LJJII(aweme));
            eventJsonBuilder.addValuePair("poi_channel", "");
            eventJsonBuilder.addValuePair("city_info", C16EO.LJI());
            eventJsonBuilder.addValuePair("distance_info", C16EO.LJIIIZ(aweme));
        }
        if (aweme.commonBarInfo != null || aweme.seriesInfo != null || aweme.getMixId() != null) {
            AdAppendLogUtils.LJIIIIZZ().LJI(this.h, eventJsonBuilder);
        }
        if (!TextUtils.isEmpty(aweme.getSeriesId())) {
            eventJsonBuilder.addValuePair("playlet_id", aweme.getSeriesId());
        }
        if (!TextUtils.isEmpty(aweme.getMixId())) {
            eventJsonBuilder.addValuePair("compilation_id", aweme.getMixId());
        }
        eventJsonBuilder.addValuePair("search_params", LJJLIIIJ(aweme));
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName(LJJJLIIL(true));
        mobClickObtain.setLabelName(this.i);
        mobClickObtain.setValue(C16EO.LIZIZ(aweme));
        mobClickObtain.setJsonObject(eventJsonBuilder.build());
        MobClickHelper.onEvent(mobClickObtain);
        if (TextUtils.isEmpty(C1994307ko.Yk1(this.C).getVsResultId())) {
            vsResultId = C16EO.LIZIZ(aweme);
        } else {
            vsResultId = C1994307ko.Yk1(this.C).getVsResultId();
        }
        final LikeVideoEvent likeVideoEvent = new LikeVideoEvent(LJJJLIIL(true));
        C1067490dmC c1067490dmC = InterfaceC1067480dmB.h1;
        VideoItemParams videoItemParams = this.g;
        c1067490dmC.getClass();
        likeVideoEvent.LJIJJ(C1067490dmC.LIZIZ(videoItemParams), new String[0]);
        likeVideoEvent.LJJJJIZL(aweme);
        if (this.h.isForwardAweme() && TextUtils.isEmpty(this.h.getDesc())) {
            z = true;
        } else {
            z = false;
        }
        if (!TextUtils.isEmpty(aweme.shootWay)) {
            likeVideoEvent.LIZLLL("shoot_way", aweme.shootWay);
        }
        if (C1667410tNo.LIZLLL(aweme)) {
            likeVideoEvent.LJLIIIL = C1667410tNo.LIZIZ(aweme);
            likeVideoEvent.LJLI = "trailer_prop_like";
        }
        INearbyService iNearbyServiceLIZIZ = NearbyServiceImpl.LIZIZ();
        boolean isForcePlaced = aweme.getIsForcePlaced();
        String str5 = ProfileManager.VERSION;
        if (!isForcePlaced) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        IPinchViewModel iPinchViewModel = this.H;
        if (iPinchViewModel != null) {
            iEg1 = iPinchViewModel.Eg1();
        }
        AdAppendLogUtils.LJIIIIZZ().LIZIZ(aweme, likeVideoEvent);
        if (TextUtils.equals(this.i, "others_homepage") || TextUtils.equals(this.i, "personal_homepage")) {
            if (!TextUtils.isEmpty(C1994307ko.Yk1(this.C).getSearchPage())) {
                likeVideoEvent.LIZLLL("search_page", C1994307ko.Yk1(this.C).getSearchPage());
            }
            likeVideoEvent.LIZLLL("search_result_id", C16EO.LIZIZ(aweme));
        }
        if (aweme.isMeteor()) {
            likeVideoEvent.LIZLLL("is_meteormode", ProfileManager.VERSION);
        } else {
            likeVideoEvent.LIZLLL("is_meteormode", "0");
        }
        C0YWG.LIZIZ(this.C).installToMetrics(likeVideoEvent);
        if (aweme.fromNearbyBar != null && C2401111IsM.LIZIZ.LLILII(aweme)) {
            type = 31;
        } else if (aweme.getRelationLabel() == null) {
            type = -1;
        } else {
            type = aweme.getRelationLabel().getType();
        }
        likeVideoEvent.LJLIL = type;
        if ((C16EO.LJJJ(this.i) || C16EO.LJJJIL(this.i, C1994307ko.Yk1(this.C).getPreviousPage()) || this.i.equals("related_video_page")) && (logExtra = C1994307ko.Yk1(this.C).getLogExtra()) != null) {
            for (String str6 : logExtra.keySet()) {
                likeVideoEvent.LIZLLL(str6, logExtra.get(str6));
            }
        }
        Fragment fragment = this.g.fragment;
        if (fragment != null && fragment.getActivity() != null && (pinchViewModel = FeedPinchService.INSTANCE.getPinchViewModel(this.g.fragment.getActivity(), this.i)) != null) {
            likeVideoEvent.LJLILLLLZI = pinchViewModel.Eg1() ? 1 : 0;
        }
        if (aweme.getStatus() != null) {
            likeVideoEvent.LIZLLL("is_video_close_friend_visible", String.valueOf(C1ISK.LIZIZ.LJIIIIZZ(aweme) ? 1 : 0));
        }
        likeVideoEvent.LIZLLL("video_visible_status", PrivacyPermissionService.LIZIZ.LIZLLL(aweme));
        likeVideoEvent.LIZLLL("search_params", LJJLIIIJ(aweme));
        LJJJJLI(likeVideoEvent);
        if (this.I.LIZJ.equals(this.h.getAid())) {
            C23583095u c23583095u = C144W.LIZLLL;
            C144W c144w = this.I;
            boolean z2 = c144w.LIZIZ;
            double d = c144w.LIZ;
            c23583095u.getClass();
            likeVideoEvent.LIZLLL("click_moment", C23583095u.LIZ(d, z2));
        }
        VideoItemParams videoItemParams2 = this.g;
        if (videoItemParams2 != null && videoItemParams2.LJJ() != null && this.g.LJJ().logExtra != null) {
            likeVideoEvent.LJJLIIJ = this.g.LJJ().logExtra.get("sort_method");
        }
        C1994307ko.Yk1(this.C);
        if (C1994307ko.Yk1(this.C).getTracker() != null) {
            String tracker = C1994307ko.Yk1(this.C).getTracker();
            if (C1027220cjF.LIZIZ().isCommerceVideo(tracker)) {
                try {
                    JSONObject jSONObject2 = new JSONObject(tracker);
                    Iterator<String> itKeys = jSONObject2.keys();
                    if (aweme.getCommerceTracker() != null) {
                        jSONObject = new JSONObject(aweme.getCommerceTracker());
                    } else {
                        jSONObject = new JSONObject();
                    }
                    Iterator<String> itKeys2 = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String strOptString = jSONObject2.optString(next);
                        if ("similar_card_type".equals(next) && !"trend_card".equals(strOptString)) {
                            strOptString = aweme.getPromotion() != null ? UGCMonitor.TYPE_VIDEO : "nontaken_video";
                        }
                        likeVideoEvent.LIZLLL(next, strOptString);
                        if ("previous_page".equals(next)) {
                            likeVideoEvent.LJJL = strOptString;
                        }
                    }
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        likeVideoEvent.LIZLLL(next2, jSONObject.optString(next2));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee54", "hvidig", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e.getMessage());
                }
            }
        }
        if (AppContextManager.INSTANCE.isHotsoon()) {
            for (Map.Entry entry : ((IHotsoonFeedMobService) ServiceManager.get().getService(IHotsoonFeedMobService.class)).LIZ(this.i).entrySet()) {
                likeVideoEvent.LIZLLL((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (aweme.getAuthorUid() != null) {
            AccountProxyService.userService().isMe(aweme.getAuthorUid());
        }
        if (aweme.getDcmInfo() != null) {
            aweme.getDcmInfo().getDcm();
        }
        String str7 = this.i;
        if ("homepage_video_hotsoon".equals(str7) && !AppContextManager.INSTANCE.isHotsoon()) {
            str7 = "homepage_hot";
        }
        if (aweme.isCopyRightLongVideo()) {
            ILongVideoPlusService.CC.get().LJJIJIIJI(aweme, likeVideoEvent, this.i);
        }
        if (!IMProxy.get().getExperimentService().LLIIIL()) {
            likeVideoEvent.LIZLLL("share_id", C16EO.LJIILJJIL(aweme, C1994307ko.Yk1(this.C)));
        } else {
            likeVideoEvent.LIZ(new C21611119b8(aweme, this.C));
        }
        likeVideoEvent.LIZJ = str7;
        likeVideoEvent.LJJJJIZL = SearchAdDataService.LJI().getAdExtraData(aweme.getAid());
        likeVideoEvent.LJJL = LJJLIIIIJ();
        FeedParam feedParamLJJ = this.g.LJJ();
        if (feedParamLJJ == null || (previousPagePosition = feedParamLJJ.getPreviousPagePosition()) == null) {
            previousPagePosition = "";
        }
        likeVideoEvent.LJJLI = previousPagePosition;
        likeVideoEvent.LJJJJJ = C14BS.LIZIZ.getMobService().LIZLLL(this.g.fragment);
        likeVideoEvent.LJJJLZIJ = this.k;
        likeVideoEvent.LJJJJIZL(aweme);
        likeVideoEvent.LJJLIL = z;
        likeVideoEvent.LJJLIIIJ = LJJJJZ(str4);
        likeVideoEvent.LJLILLLLZI = iEg1;
        likeVideoEvent.LJJJJI(C1994307ko.Yk1(this.C));
        likeVideoEvent.LJJZ = System.currentTimeMillis() - this.g.LJJIJLIJ();
        likeVideoEvent.LJLJI = DoubleClickIntervalRecord.LIZIZ;
        FeedParam feedParamLJJ2 = this.g.LJJ();
        if (feedParamLJJ2 == null || feedParamLJJ2.getCreationId() == null) {
            creationId = "";
        } else {
            creationId = feedParamLJJ2.getCreationId();
        }
        likeVideoEvent.LJIIIZ = creationId;
        likeVideoEvent.LJJIIZI = C16EO.LIZIZ(aweme);
        C21629519e6.LJJJJLI(aweme);
        likeVideoEvent.LJJIL = C1994307ko.Yk1(this.C).getSearchId();
        likeVideoEvent.LJJIZ = C1994307ko.Yk1(this.C).getVsEnterFrom();
        likeVideoEvent.LJJJ = C1994307ko.Yk1(this.C).getVsEntranceType();
        likeVideoEvent.LJJJI = C1994307ko.Yk1(this.C).getVsSessionId();
        if (aweme.isOgcAweme()) {
            tabName = "ogc_video";
        } else {
            tabName = C1994307ko.Yk1(this.C).getTabName();
        }
        likeVideoEvent.LJIJJLI = tabName;
        likeVideoEvent.LJJJIL = vsResultId;
        likeVideoEvent.LJJZZIII = C1994307ko.Yk1(this.C).getFromGroupId();
        likeVideoEvent.LJJJJI = C1994307ko.Yk1(this.C).getScene();
        if (!iNearbyServiceLIZIZ.LLLLLILLIL().LIZ(aweme)) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        likeVideoEvent.LJJJJLI = str3;
        likeVideoEvent.LJJJJJL = iNearbyServiceLIZIZ.LLLLLILLIL().LIZLLL(aweme, TokenCert.with("bpea-nearby_feed_digger_presenter_handle_digg_like_get_mob_distance_from_cache"));
        likeVideoEvent.LJJJJL = iNearbyServiceLIZIZ.getCurrentCityCode();
        likeVideoEvent.LJJJJZ = str2;
        likeVideoEvent.LJJLJ = CommonAdDataBaseUtils.LJIIIZ(aweme);
        C21629519e6.LJI(this.h);
        if (!C1994307ko.Yk1(this.C).getAtVideo()) {
            str5 = "0";
        }
        likeVideoEvent.LJLIIL = str5;
        likeVideoEvent.appendExtraParams(C0YR2.LIZLLL(this.h, LJJJLIIL(true), this.i));
        EventTrackingUtils.mergeBtmReportParams(likeVideoEvent, "c70244.d87179", this.b.LJIIJ(R.id.f55).LJJIJL());
        NearbyServiceImpl.LIZIZ().LJIJJLI().LIZIZ(aweme, this.i, LJJJLIIL(true), new Function2<String, String, Unit>() { // from class: X.19aw
            @Override // kotlin.jvm.functions.Function2
            public final Unit invoke(String str8, String str9) {
                likeVideoEvent.LIZLLL(str8, str9);
                return null;
            }
        });
        likeVideoEvent.LIZLLL("enable_hdr", C19897512mQ.LIZ(aweme));
        if (C1073000dv5.LIZJ(aweme)) {
            likeVideoEvent.appendExtraParams(C03BK.LIZ(aweme));
        }
        likeVideoEvent.post();
        IStarListApi iStarListApi = StarListHelper.LIZ;
        StarListHelper.LIZ(C1994307ko.Yk1(this.C), aweme, new C20846816b9(1, C1994307ko.Yk1(this.C).getChallengeId(), "", aweme.getAid(), aweme.getAuthorUid(), ""));
        if (aweme.getAwemeType() != 34) {
            if (!C08EC.LIZ()) {
                if (aweme.getAid() != null) {
                    aid = aweme.getAid();
                }
                LJJLIL(aid, aweme, 1);
            } else {
                if (AppContextManager.INSTANCE.isHotsoon() && AwemeService.LJIJI().getAwemeById(aweme.getAid()) == null) {
                    AwemeService.LJIJI().LLIIIZ(aweme);
                }
                IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
                if (aweme.getAid() != null) {
                    aid = aweme.getAid();
                }
                iAwemeServiceLJIJI.LIZJ(1, aid);
            }
        } else {
            FeedRawAdLogServiceImpl.LJLLI().LJJLIIJ(this.C, aweme);
        }
        if (!C1328330kYu.LIZIZ.LJ()) {
            if (this.z) {
                Bundle bundle = new Bundle();
                bundle.putString("enter_from", this.g.getEventType());
                bundle.putString("enter_method", "like_guide");
            }
            if (TextUtils.equals(str4, "click_double_like")) {
                str4 = "double_click";
            }
            AwemeLoginGuideService awemeLoginGuideService = C0VU2.LIZ;
            C0VU2.LIZ((Activity) this.C, LJJLI(), this.i, str4);
        }
        C21608319ag.LIZ(100, this.h);
    }

    public static void LJJJJL(C21607119aU c21607119aU, Set set, boolean z) {
        Aweme aweme = c21607119aU.h;
        if (set != null && aweme != null && set.contains(C16EO.LIZIZ(aweme))) {
            C21611319bA c21611319bA = c21607119aU.M;
            String aid = C16EO.LIZIZ(aweme);
            c21611319bA.getClass();
            Intrinsics.checkNotNullParameter(aid, "aid");
            if (Intrinsics.areEqual(c21611319bA.LIZ, aid) && Intrinsics.areEqual(c21611319bA.LIZIZ, Boolean.valueOf(z))) {
                return;
            }
            c21611319bA.LIZ = aid;
            c21611319bA.LIZIZ = Boolean.valueOf(z);
            Aweme awemeById = AwemeService.LJIJI().getAwemeById(C16EO.LIZIZ(aweme));
            if (awemeById != null) {
                aweme.setUserDigg(awemeById.getUserDigg());
                AwemeStatistics statistics = aweme.getStatistics();
                AwemeStatistics statistics2 = awemeById.getStatistics();
                if (statistics != null && statistics2 != null) {
                    statistics.setDiggCount(statistics2.getDiggCount());
                }
            }
            c21607119aU.LJJLL(z, false, true, aweme);
            if (C1328330kYu.LIZIZ.LJ()) {
                return;
            }
            FeedParam feedParamLJJ = c21607119aU.g.LJJ();
            String from = "";
            if (feedParamLJJ != null && feedParamLJJ.getFrom() != null) {
                from = feedParamLJJ.getFrom();
            }
            if (TextUtils.equals(from, "from_chat")) {
                aweme.setUserDigg(z ? 1 : 0);
                aweme.setDiggClicked(1);
            }
            if (z) {
                Lazy lazy = FeedExposureStatusManager.LIZ;
                FeedExposureStatusManager.LIZIZ(aweme, c21607119aU.i);
            }
            c21607119aU.LJJLIIIJJI(z ? 1 : 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LJJLIL(String str, final Aweme aweme, int i) {
        final boolean z;
        boolean z2;
        String aid;
        String tabName;
        int iIntValue;
        int iIntValue2;
        Integer num = 0;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        Iterator it = C547420LSf.LIZ(LJJJJIZL(), (FunctionReferenceImpl) DiggExtendEventHelper.LIZLLL(), C21609619at.LIZIZ).iterator();
        while (it.hasNext()) {
            if (((InterfaceC1328530kZE) it.next()).sendCustomDiggRequest(this.a, this.g, aweme, z, new Function1() { // from class: X.19ap
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2;
                    C21607119aU c21607119aU = this.a;
                    boolean z3 = z;
                    Aweme aweme2 = aweme;
                    Throwable th = (Throwable) obj;
                    if (th != null) {
                        Context context = c21607119aU.C;
                        if (z3) {
                            i2 = R.string.__res_0x7f112497;
                        } else {
                            i2 = R.string.__res_0x7f11b4dc;
                        }
                        C819590Vyk.LJFF(context, th, i2);
                        Aweme aweme3 = c21607119aU.h;
                        if (aweme2 == aweme3) {
                            c21607119aU.LJJLL(!c21607119aU.z, false, false, aweme3);
                            return null;
                        }
                        return null;
                    }
                    c21607119aU.getClass();
                    return null;
                }
            })) {
                return;
            }
        }
        Iterator<InterfaceC1328530kZE> it2 = LJJJJIZL().iterator();
        while (it2.hasNext()) {
            it2.next().onDiggRequest(i, this.a, this.g, aweme, this.i);
        }
        if (!C2374909Ce.LIZ()) {
            C2374909Ce.LIZIZ();
        }
        if (!TextUtils.isEmpty(this.i) && ReportNewUserBehavior.LIZJ() && i == 1) {
            ReportNewUserBehavior.LIZ(new C1987207jf(str, 1, System.currentTimeMillis(), this.i));
        }
        String str2 = this.i;
        if (C1994307ko.Yk1(this.C).getIsInMentionFeed()) {
            str2 = "mention_feed";
        } else if (C1994307ko.Yk1(this.C).getMsgTypeFromNoticePage() == 45) {
            str2 = "message_mention ";
        }
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("视频 ");
        sb.append(str);
        sb.append(" 开始发送 ");
        sb.append(C14CW.LIZ(z2));
        sb.append(" 请求");
        ALog.i("TAGFeedDiggLogger", StringBuilderCache.release(sb));
        androidx.core.util.Pair pairLJJJJ = C2253641D2p.LIZIZ.LJJJJ(i, this.h);
        String aid2 = aweme.getAid();
        IIMAwemeIdProvider.ImDiggInfo imDiggInfoFromAweme = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMiscService().getImDiggInfoFromAweme(aweme, str2);
        C0W3N c0w3n = this.E;
        if (c0w3n != null) {
            Aweme aweme2 = this.h;
            VideoHighLightIds videoHighLightIdsLIZ = VideoHighLightIdsKt.LIZ(aweme2);
            if (aweme2 != null && c0w3n.LJJJJL()) {
                Aweme forwardItem = aweme2.getForwardItem();
                String toUserId = null;
                if (forwardItem == null) {
                    aid = null;
                } else {
                    aid = forwardItem.getAid();
                }
                VideoItemParams videoItemParams = this.g;
                if (videoItemParams != null && videoItemParams.LJJ() != null) {
                    toUserId = this.g.LJJ().getToUserId();
                    tabName = this.g.LJJ().getTabName();
                } else {
                    tabName = null;
                }
                String strLIZIZ = NearbyLifeVideoLikeCollectInfoKt.LIZIZ(aweme2, str2);
                String strLIZIZ2 = C13E4.LIZIZ(aweme2.getAid());
                boolean zIsAwemeFromXiGua = aweme2.isAwemeFromXiGua();
                Integer num2 = (Integer) pairLJJJJ.first;
                String str3 = (String) pairLJJJJ.second;
                String strLJJLIIIIJ = LJJLIIIIJ();
                Object[] objArr = new Object[1];
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                objArr[0] = new DiggRequestParams(aid2, zIsAwemeFromXiGua, i, str2, aid, iIntValue, iIntValue2, str3, false, videoHighLightIdsLIZ, strLJJLIIIIJ, toUserId, tabName, imDiggInfoFromAweme, strLIZIZ, strLIZIZ2);
                c0w3n.sendRequest(objArr);
                return;
            }
            Aweme aweme3 = this.h;
            if (aweme3 != null && aweme3.isForwardAweme() && this.h.getForwardItem() != null) {
                c0w3n.sendRequest(aid2, this.h.getForwardItem().getAid(), Integer.valueOf(i), str2, num, pairLJJJJ.first, pairLJJJJ.second, num, videoHighLightIdsLIZ);
            } else {
                c0w3n.sendRequest(aid2, Integer.valueOf(i), str2, num, pairLJJJJ.first, pairLJJJJ.second, num, videoHighLightIdsLIZ);
            }
        }
    }

    public String LJJLJ(long j, Aweme aweme, boolean z, boolean z2) {
        int i = C234400od.LIZ;
        if (aweme != null && aweme.isDelete() && !aweme.isSoftDelete() && j == 0) {
            this.b.LJIIJ(R.id.f6g).LJJIJLIJ(4);
            return "";
        }
        this.b.LJIIJ(R.id.f6g).LJJIJLIJ(0);
        if (aweme != null && !C21629519e6.LJJJJLL(aweme) && j <= i && aweme.isFirstVideo() && !z && (TextUtils.equals(this.i, "homepage_familiar") || TextUtils.equals(this.i, "homepage_hot") || TextUtils.equals(this.i, "homepage_follow") || TextUtils.equals(this.i, "homepage_friends") || TextUtils.equals(this.i, "homepage_fresh"))) {
            if (z2) {
                LJJLIIIJLLLLLLLZ(aweme);
            }
            this.b.LJIIJ(R.id.f6g).LJJII(R.string.__res_0x7f111a84);
            return ApplicationUtil.INSTANCE.getApplication().getString(R.string.__res_0x7f111a84);
        }
        String strLJJL = LJJL(j, aweme);
        this.b.LJIIJ(R.id.f6g).LJJIII(strLJJL);
        return strLJJL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJLL(boolean z, boolean z2, boolean z3, Aweme aweme) {
        long j;
        C1025120cfr c1025120cfr;
        int i;
        Aweme aweme2 = this.h;
        if (aweme2 != null) {
            this.z = z;
            if (z) {
                if (this.B == 1) {
                    if (this.A < 1 && !aweme2.isDelete()) {
                        this.A = 1L;
                    }
                    j = this.A;
                } else {
                    j = 1 + this.A;
                }
            } else if (this.B == 1 && !aweme2.isDelete()) {
                j = this.A - 1;
            } else {
                j = this.A;
            }
            aweme2.setDiggSelected(z ? 1 : 0);
        } else {
            C1278390jGM.LIZIZ("FeedDiggPresenter", "updateDiggView when aweme is null:", new Throwable());
            j = 0;
        }
        if (aweme != null) {
            if (z3 && C2264731Dds.LIZJ()) {
                try {
                    View viewLJJIJIL = this.b.LJIIJ(R.id.f55).LJJIJIL();
                    viewLJJIJIL.setImportantForAccessibility(1);
                    Context context = this.C;
                    if (z) {
                        i = R.string.__res_0x7f110dc8;
                    } else {
                        i = R.string.__res_0x7f110dca;
                    }
                    String string = context.getString(i);
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(16384);
                    accessibilityEventObtain.setPackageName(viewLJJIJIL.getContext().getPackageName());
                    accessibilityEventObtain.setClassName(viewLJJIJIL.getClass().getName());
                    accessibilityEventObtain.setSource(viewLJJIJIL);
                    accessibilityEventObtain.getText().add(string);
                    viewLJJIJIL.getParent().requestSendAccessibilityEvent(viewLJJIJIL, accessibilityEventObtain);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee54", "redigacce", "java/lang/Exception", ProfileManager.VERSION);
                    C1278390jGM.LIZIZ("FeedDiggPresenter", e.getMessage(), e);
                }
            }
            this.b.LJIIJ(R.id.f55).LJJI(z);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aid: ");
            sb.append(aweme.getAid());
            sb.append(", digg: ");
            sb.append(z);
            sb.append(" Feed digg Presenter");
            C1278390jGM.LIZJ("FeedDiggPresenter", StringBuilderCache.release(sb));
            this.f3253m.bl1(Boolean.valueOf(z), "update_diig_view");
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateDiggView when aweme is null:");
            sb2.append(Log.getStackTraceString(new Throwable()));
            C1278390jGM.LIZIZ("FeedDiggPresenter", StringBuilderCache.release(sb2), null);
        }
        if (j < 0) {
            j = 0;
        }
        try {
            VideoItemParams videoItemParams = this.g;
            if (videoItemParams != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && c1025120cfr.getActivity() != null && aweme != null) {
                LJJLJLI(LJJLJ(j, aweme, z, z2));
                QLiveData<C21611819bF> qLiveData = ((FeedItemFragmentVM) this.a.vmOfFragment(FeedItemFragmentVM.class, this.g.feedItemFragment)).E4;
                aweme.getAid();
                qLiveData.postValue(new Object() { // from class: X.19bF
                });
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.q.pre.fee54", "udigv", "java/lang/Exception", ProfileManager.VERSION);
            this.b.LJIIJ(R.id.f6g).LJJIII(LJJL(0L, aweme));
            FeedCommonLogger.LIZ.e("FeedDiggPresenter", e2.getMessage(), e2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }
}
