package X;

import Y.ACListenerS64S0100000_27;
import Y.AConsumerS127S0100000_40;
import Y.AConsumerS185S0000000_27;
import Y.AObjectS120S0000000_27;
import Y.AObjectS318S0100000_27;
import Y.AObserverS256S0100000_26;
import Y.AObserverS270S0100000_40;
import Y.ARunnableS155S0000000_27;
import Y.ARunnableS20S0110000_40;
import Y.ARunnableS359S0100000_23;
import Y.ARunnableS363S0100000_27;
import Y.ARunnableS376S0100000_40;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.util.Predicate;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmPage;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.android.btm.api.viewpager.BtmViewPagerUtils;
import com.bytedance.aweme.smart_client_api.RecommendFeedAIHelper;
import com.bytedance.aweme.smart_client_api.SmartClientLog;
import com.bytedance.aweme.smart_client_api.experiment.SmartClientExperiment;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.crash.CommercializeCrashDataManagerService;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.common.presenter.InsertOutOfRangeException;
import com.ss.android.ugc.aweme.common.presenter.InsertParam;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionService;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.AntiAddictionServiceImpl;
import com.ss.android.ugc.aweme.detail.model.BatchDetailList;
import com.ss.android.ugc.aweme.dpf.scenario.FeedEventCenter;
import com.ss.android.ugc.aweme.experiment.FeedCacheCombineDrawAB;
import com.ss.android.ugc.aweme.experiment.FeedCacheDuplicatesRequestShuntExp;
import com.ss.android.ugc.aweme.experiment.FeedRefreshViewModel;
import com.ss.android.ugc.aweme.experiment.FirstFeedBindOptAB;
import com.ss.android.ugc.aweme.experiment.HpDisablePullRefreshListExp;
import com.ss.android.ugc.aweme.experiment.LiveInitOptNewAB;
import com.ss.android.ugc.aweme.experiment.NPreCreateAB;
import com.ss.android.ugc.aweme.experiment.ViewPagerPopulateOptAB;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.multitab.service.FamiliarTabServiceImpl;
import com.ss.android.ugc.aweme.feed.OfflineMode.OfflineSkylightCancelListener;
import com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.ABConfig;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.GoldenHouse;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineKevaUtils;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert.OfflineModeFeedInsertManager;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.experiment.FeedCacheDuplicatesRequestExp;
import com.ss.android.ugc.aweme.feed.experiment.LocationPermissionDialogDelayExp;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.FeedNegativeFeedbackChecker;
import com.ss.android.ugc.aweme.feed.netdetector.AwemeNetDetector;
import com.ss.android.ugc.aweme.feed.netdetector.fetchfeed.NoNetDetectHelper;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnConsumedFeedCacheSaveConfig;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.switchnet.SwitchNetTask;
import com.ss.android.ugc.aweme.feed.presenter.FeedFetchPresenter;
import com.ss.android.ugc.aweme.feed.utils.LoadMoreReportAB;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.api.data.StateSensitiveLock;
import com.ss.android.ugc.aweme.inflate.LegoInflaterRazorOpt;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.lego.preload.LegoPreloadManager;
import com.ss.android.ugc.aweme.legoImp.inflate.IMainBottomInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.MainBottomInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CBaseInflate;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CFragmentFeed;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.LiveTabRecomCacheService;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.logger.WarmBootLogger;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.main.experiment.MainPageMobHelperImpl;
import com.ss.android.ugc.aweme.mix.util.AgreePrivacyLaunchUtils;
import com.ss.android.ugc.aweme.ml.api.SmartHARService;
import com.ss.android.ugc.aweme.nonetopt.FeedNetworkStateManager;
import com.ss.android.ugc.aweme.opt.live.LiveScenesInitManager;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.video.opt.SeekBarBufferBlockTypeExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiConsumer;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

@BtmPage(auto = false, singleton = true, value = "a1128.b0438")
/* renamed from: X.13zf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20234413zf extends C140Z<FeedFetchPresenter> implements InterfaceC994480bsR, InterfaceC21013084y<Aweme>, LazyFragmentPagerAdapter.Laziable, InterfaceC1226140hu5, InterfaceC1972907hM, InterfaceC1024720cfD, InterfaceC1676750tcs, InterfaceC20168913p6, InterfaceC410620Fwf, InterfaceC1079350e5K, OfflineSkylightCancelListener {
    public static final /* synthetic */ int Z = 0;
    public InterfaceC202449143g A;
    public final List<InterfaceC202449143g> B;
    public int C;
    public boolean D;
    public C20234113zc E;
    public FeedNegativeFeedbackChecker F;
    public final AnonymousClass1408 G;
    public C1235000i8N H;
    public final TransmitHandler I;

    /* renamed from: J, reason: collision with root package name */
    public InterfaceC1657860t8P f4121J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final String N;

    /* renamed from: O, reason: collision with root package name */
    public FeedItemList f4122O;
    public final RunnableC20192013sp P;
    public final RunnableC1236330iAW Q;
    public final C13WN R;
    public Disposable S;
    public boolean T;
    public boolean U;
    public final C20235713zs V;
    public View W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f4123X;

    /* renamed from: Y, reason: collision with root package name */
    public Drawable f4124Y;
    public final C1231970i3U v;
    public C1022650cbs w;
    public C1318760kJT x;
    public final CompositeDisposable y;
    public C20234713zi z;

    @Override // X.C140Z
    public final boolean FV() {
        return true;
    }

    @Override // X.InterfaceC994480bsR
    public final String f1() {
        return "FeedRecommendFragment";
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/ui/FeedRecommendFragment";
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FeedRecommendFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.C140Z
    public final BaseListFragmentPanel HV() {
        return this.v;
    }

    @Override // X.C140Z, X.InterfaceC1681770tky
    public final IBaseListFragmentPanel Ll() {
        return this.v;
    }

    public C20234413zf() {
        this(false);
    }

    @Override // X.InterfaceC1676750tcs
    public final void Fj() {
        C1231970i3U c1231970i3U = this.v;
        if (c1231970i3U != null) {
            c1231970i3U.hideAllGuide();
        }
    }

    @Override // X.C140Z
    public final BaseListPresenter GV() {
        return new C20208413vT(this);
    }

    @Override // X.InterfaceC1676750tcs
    public final InterfaceC1659530tB6 Ie() {
        C1231970i3U c1231970i3U = this.v;
        c1231970i3U.getFeedContext();
        return c1231970i3U;
    }

    @Override // androidx.fragment.app.Fragment
    public final View getView() {
        return super.getView();
    }

    @Override // X.InterfaceC1681770tky
    public final IFeedViewHolder getViewHolder() {
        return this.v.getCurFeedViewHolder();
    }

    @Override // X.InterfaceC1676750tcs
    public final void oJ() {
        this.l.LIZJ();
    }

    @Override // X.InterfaceC1700890uFo
    public final void onHide() {
        if (this.f4127m) {
            this.f4127m = false;
        }
    }

    @Override // X.InterfaceC1676750tcs
    public final void onRefreshFinish() {
        InterfaceC202449143g interfaceC202449143g = this.A;
        if (interfaceC202449143g != null) {
            interfaceC202449143g.onRefreshFinish();
        }
    }

    @Override // X.InterfaceC1676750tcs
    public final void onRefreshStartManually() {
        InterfaceC202449143g interfaceC202449143g = this.A;
        if (interfaceC202449143g != null) {
            interfaceC202449143g.onRefreshStartManually();
        }
    }

    static {
        BtmSDK.INSTANCE.registerPageClass(C20234413zf.class, "a1128.b0438", false, true);
    }

    @Override // X.InterfaceC1676750tcs
    public final void rE() {
        ((FeedFetchPresenter) this.r).f = true;
        eW(12);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.ss.android.ugc.common.component.ComponentProvidor
    public final SparseArray<InterfaceC1403770mWa> registerComponents() {
        SparseArray<InterfaceC1403770mWa> sparseArrayRegisterComponents = super.registerComponents();
        sparseArrayRegisterComponents.append(C1012910cMA.LIZJ, this.v);
        return sparseArrayRegisterComponents;
    }

    @Override // X.C140Z
    public final boolean BV() {
        if (!super.BV()) {
            return false;
        }
        T t2 = this.r.mModel;
        if (t2 != 0 && !((AbstractC1022640cbr) t2).LJJIJL()) {
            return false;
        }
        return true;
    }

    @Override // X.C140Z
    public final boolean NV() {
        boolean zPush = SceneContextTracker.push(this, "sendPreLoadRequest", "fragment");
        ((FeedFetchPresenter) this.r).f = true;
        boolean zEW = eW(0);
        SceneContextTracker.pop(zPush);
        return zEW;
    }

    public final List<Aweme> VV() {
        T t2 = this.r;
        if (t2 != 0 && t2.getModel() != null) {
            return ((AbstractC1023460cdB) this.r.getModel()).getItems();
        }
        return null;
    }

    public final void gW() {
        if (!SmartClientExperiment.isOpenRecommendFeedLoadMoreAI()) {
            return;
        }
        QmiHandler.removeCallbacks2(this.I, this.P);
        this.I.postDelayed(this.P, SmartClientExperiment.INSTANCE.getRecommendDecisionPointDelayTime() * 1000);
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        SplashAdServices.LJFF().LJIIJ(this);
        EventBusWrapper.unregister(this);
        C2158808Rb.a = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.OfflineMode.OfflineSkylightCancelListener
    public final void onOfflineCancelClick() {
        ThreadUtils.runOnUiThread(new ARunnableS376S0100000_40(this, 3));
        OfflineReportEvent.LJJLIIIJLJLI = "click_pop";
        OfflineReportEvent.LJJLIL = "offline_mode_feed";
        OfflineReportEvent.LJIILL("enter");
        OfflineReportEvent.LJJZZI = false;
    }

    @Override // X.C140Z, X.InterfaceC1700890uFo
    public final void onShow() {
        super.onShow();
        if (!this.f4127m) {
            this.f4127m = true;
            C1289380jY5.LJIIJJI(0, 2, "feed", "hot");
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ((C202392141b) ViewModelProviders.of(activity).get(C202392141b.class)).d.LIZIZ("leave_tab");
        }
    }

    @Override // X.C1B2O
    public final boolean uV() {
        if (SettingsManager.getInstance().getIntValue("check_scroll_state_on_main_top_tab_click", 1) != C20236413zz.LIZ || this.v.g == 0) {
            return true;
        }
        return false;
    }

    public final boolean YV() {
        IMFPageAbility iMFPageAbility;
        if (!JV() || !(((IMainActivity) getActivity()).getCurFragment() instanceof InterfaceC2209291BSa) || (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) == null || !iMFPageAbility.onFeedPage()) {
            return false;
        }
        return true;
    }

    public final boolean ZV() {
        if (this.r.getModel() != null && this.r.getModel().getData() != null && ((FeedItemList) this.r.getModel().getData()).isRefreshClear()) {
            return true;
        }
        return false;
    }

    public static boolean XV() {
        Lazy lazy = LocationPermissionDialogDelayExp.LIZ;
        ALog.i("LocationPermissionDialogDelayExp", "isHitControlGroup try");
        Lazy lazy2 = LocationPermissionDialogDelayExp.LIZ;
        if (((Number) lazy2.getValue()).intValue() == 0) {
            return true;
        }
        if (!AgreePrivacyLaunchUtils.LIZIZ) {
            ALog.i("LocationPermissionDialogDelayExp", "isHitNextLaunch try");
            if (((Number) lazy2.getValue()).intValue() == 2) {
                ALog.i("FeedRecommendFragment", "isHitNextLaunch getFirstLaunchTime is ${getFirstAgreePrivacyLaunchTime()}");
                return true;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Object value = AgreePrivacyLaunchUtils.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (Math.abs(jCurrentTimeMillis - ((Keva) value).getLong("ug_agree_privacy_first_Launch", -1L)) >= 86400000) {
            ALog.i("LocationPermissionDialogDelayExp", "isHitDelayOneDay try");
            if (((Number) lazy2.getValue()).intValue() == 1) {
                ALog.i("FeedRecommendFragment", "isHitDelayOneDay getFirstLaunchTime is ${getFirstAgreePrivacyLaunchTime()}, cur time is ${System.currentTimeMillis()}");
                return true;
            }
        }
        return false;
    }

    public final void TV() {
        FeedItemList feedItemListLJI = C20187213s3.LJI();
        this.f4122O = feedItemListLJI;
        if (feedItemListLJI != null && feedItemListLJI.getItems() != null) {
            int i = -1;
            for (int i2 = 0; i2 < this.f4122O.getItems().size(); i2++) {
                if (this.v.getCurrentAwemeId().equalsIgnoreCase(this.f4122O.getItems().get(i2).getAid())) {
                    ((Keva) OfflineKevaUtils.LIZ.getValue()).storeInt("current_position", i2);
                    i = i2;
                }
                if (i != -1 && i2 > i) {
                    PU(this.f4122O.getItems().get(i2));
                }
            }
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        LiveScenesInitManager.LIZIZ(7, null);
        C20234113zc c20234113zc = this.E;
        if (c20234113zc != null) {
            c20234113zc.b = false;
        }
        if (UnConsumedFeedCacheSaveConfig.LIZ(16)) {
            ThreadPoolHelper.getBackgroundExecutor().execute(new ARunnableS155S0000000_27(37));
        }
        if (SmartClientExperiment.isOpenRecommendFeedLoadMoreAI()) {
            QmiHandler.removeCallbacks2(this.I, this.P);
        }
        CommercializeCrashDataManagerService.INSTANCE.onPagePause("feed");
        if (C19909912oQ.LIZIZ) {
            C19909912oQ.LIZ = false;
            C19909912oQ.LIZIZ = false;
        }
        C19353610gt.LIZIZ("homepage_hot");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.List] */
    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        IAntiAddictionService iAntiAddictionServiceLIZIZ;
        ?? EmptyList;
        Predicate<Aweme> predicateLJJJJLI;
        List listListOf;
        super.onStart();
        AnonymousClass1408 anonymousClass1408 = this.G;
        List<Aweme> listVV = VV();
        anonymousClass1408.getClass();
        if (listVV != null && (iAntiAddictionServiceLIZIZ = AntiAddictionServiceImpl.LIZIZ()) != null && (predicateLJJJJLI = iAntiAddictionServiceLIZIZ.LJJJJLI()) != null && (listListOf = CollectionsKt__CollectionsJVMKt.listOf(predicateLJJJJLI)) != null) {
            EmptyList = new ArrayList();
            for (Object obj : listVV) {
                if (!(listListOf instanceof Collection) || !listListOf.isEmpty()) {
                    Iterator it = listListOf.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((Predicate) it.next()).test(obj)) {
                                EmptyList.add(obj);
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator it2 = EmptyList.iterator();
        while (it2.hasNext()) {
            PU((Aweme) it2.next());
        }
    }

    @Override // X.InterfaceC928370a9o
    public final void onLoadMore() {
        SimpleLocationHelper.Companion.getINSTANCE().tryToLocate(TokenCert.with("bpea-feed_loadmore_refresh_location_trytolocate"), null);
        final C20235713zs c20235713zs = this.V;
        String str = this.d;
        int i = this.C;
        c20235713zs.getClass();
        if (((Boolean) LoadMoreReportAB.LIZ.getValue()).booleanValue()) {
            c20235713zs.LJ = C13Q3.LIZIZ();
            c20235713zs.LJFF = TTNetInit.getEffectiveConnectionType();
            c20235713zs.LJIIIIZZ = i - c20235713zs.LJI;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = c20235713zs.LJII;
            final long j2 = jCurrentTimeMillis - j;
            c20235713zs.LIZ = str;
            if (j > 0) {
                c20235713zs.LJII = -1L;
                final int i2 = c20235713zs.LIZIZ;
                final int i3 = c20235713zs.LIZJ;
                final int i4 = c20235713zs.LIZLLL;
                final int i5 = c20235713zs.LJ;
                final int i6 = c20235713zs.LJFF;
                final int i7 = c20235713zs.LJIIIIZZ;
                final int i8 = c20235713zs.LJI;
                Task.callInBackground(new Callable() { // from class: X.108l
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        int i9 = Calendar.getInstance().get(11);
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, c20235713zs.LIZ);
                        eventMapBuilderNewBuilder.appendParam("request_net_speed", i2);
                        eventMapBuilderNewBuilder.appendParam("request_net_type", i3);
                        eventMapBuilderNewBuilder.appendParam("request_action_status", i4);
                        eventMapBuilderNewBuilder.appendParam("request_position", i8);
                        eventMapBuilderNewBuilder.appendParam("loading_net_speed", i5);
                        eventMapBuilderNewBuilder.appendParam("loading_net_type", i6);
                        eventMapBuilderNewBuilder.appendParam("time_gap", j2);
                        eventMapBuilderNewBuilder.appendParam("position_gap", i7);
                        eventMapBuilderNewBuilder.appendParam("hour", i9);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("load_more_statistics", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.utils.LoadMoreReporter", "com.ss.android.ugc.aweme.feed.utils.LoadMoreReporter$report$1", "call", "()Ljava/lang/Object;", "0");
                        return null;
                    }
                });
            }
        }
        eW(0);
        C1235000i8N c1235000i8N = this.H;
        if (c1235000i8N != null) {
            c1235000i8N.LIZJ = 4;
        }
        AwemeNetDetector.LIZ.getClass();
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "AwemeNetDetector_tryToCheckFetchFeedNoNet");
        transmitHandler.postDelayed(RunnableC1234990i8M.a, 5000L);
        GoldenHouse.LIZ().LJJIIZ().LJI();
        Lazy<InterfaceC19892912lg> lazy = SwitchNetTask.c;
        C19873212iV.LIZ().LJI();
        OfflineModeFeedInsertManager.LIZIZ().LJI();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        C1259950imc c1259950imc = C997103oM.LIZ;
        if (c1259950imc.LJ) {
            c1259950imc.LIZLLL("feed_recommend_fragment_resume_duration", false);
        }
        super.onResume();
        if (this.v.getScrollSwitchStateManager(getActivity()).isCurrentPager("page_feed") && this.v.isPageResumed() && SmartClientExperiment.isOpenRecommendFeedLoadMoreAI()) {
            RecommendFeedAIHelper recommendFeedAIHelper = RecommendFeedAIHelper.LIZ;
            int i = this.C;
            Aweme item = this.v.getItem(i);
            List<Aweme> listVV = VV();
            C13WN callback = this.R;
            recommendFeedAIHelper.getClass();
            Intrinsics.checkNotNullParameter(callback, "callback");
            if (item != null && listVV != null && i >= 0) {
                System.out.print((Object) "SmartClientHelper - onResumeDecisionPoint：runPackage");
                RecommendFeedAIHelper.LIZ(i, item, listVV, callback);
            }
            gW();
        }
        CommercializeCrashDataManagerService.INSTANCE.onPageResume("feed");
        if (c1259950imc.LJ) {
            c1259950imc.LJI("feed_recommend_fragment_resume_duration", false);
        }
        C1024930cfY c1024930cfY = C1024930cfY.LIZ;
        C1231970i3U c1231970i3U = this.v;
        c1231970i3U.getFeedContext();
        c1024930cfY.getClass();
        C1024930cfY.LIZ(c1231970i3U, "on_resume");
        C20234113zc c20234113zc = this.E;
        if (c20234113zc != null) {
            c20234113zc.b = true;
            Runnable runnable = c20234113zc.c;
            if (runnable != null) {
                Intrinsics.checkNotNull(runnable);
                runnable.run();
                c20234113zc.c = null;
            }
            c20234113zc.LIZIZ();
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (((Number) FeedCacheCombineDrawAB.LIZ.getValue()).intValue() & 1) == 1) {
            C1020530cYS c1020530cYS = (C1020530cYS) ViewModelProviders.of(activity).get(C1020530cYS.class);
            Runnable runnable2 = c1020530cYS.a;
            if (runnable2 != null) {
                runnable2.run();
            }
            c1020530cYS.a = null;
        }
    }

    @Override // X.InterfaceC410620Fwf
    public final void onSuccess() {
        if (C428901eu.LIZ()) {
            if (this.M) {
                DuxToastV2.INSTANCE.LJI(getActivity(), new DuxToastContent.DuxToastTextContent("网络恢复，为你推荐最新内容"), new C954403hT(UV(32, getContext())), new DuxToastTopLocation(0, UV(64, getContext())));
                OfflineReportEvent.LJJLIIIJLJLI = "return_online";
            } else {
                FR(this.N);
            }
        }
        T t2 = this.r;
        if (t2 != 0 && t2.getModel() != null) {
            T t3 = this.r;
            int i = ((C20208413vT) t3).j;
            if (this.U && ((AbstractC1023460cdB) t3.getModel()).getListQueryType() == 1) {
                if (C20208713vW.LIZ() >= 0 && i == 5) {
                    TimonTransmit.android_view_View_postDelayed(super.getView(), new ARunnableS20S0110000_40(this, true, 0), 500L);
                }
                this.U = false;
            }
            C20175513qA.LIZ().LIZIZ(1);
            if (this.f4123X) {
                this.f4123X = false;
                C1231970i3U c1231970i3U = this.v;
                if (c1231970i3U != null) {
                    c1231970i3U.getItemCount();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a0  */
    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroyView() {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20234413zf.onDestroyView():void");
    }

    @Override // X.C140Z, X.InterfaceC202384140t
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
        this.A = interfaceC202449143g;
    }

    @Subscribe
    public void onFeedShareEvent(C140B c140b) {
        throw null;
    }

    @Override // X.InterfaceC1676750tcs
    public final void addOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.v.addOnPageChangeListener(onPageChangeListener);
    }

    @Override // X.InterfaceC1676750tcs
    public final void removeOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        this.v.removeOnPageChangeListener(onPageChangeListener);
    }

    @Override // X.InterfaceC21013084y
    public final InsertResult Ja(InsertParam<Aweme> insertParam) {
        T t2 = this.r.mModel;
        if (t2 != 0) {
            return ((AbstractC1022640cbr) t2).LJJJJJL(insertParam, false);
        }
        return null;
    }

    @Override // X.InterfaceC21013084y
    public final void LLZZLLIL(InsertParam<Aweme> insertParam) {
        T t2 = this.r.mModel;
        if (t2 != 0) {
            ((AbstractC1022640cbr) t2).LJJJJJ(insertParam, false);
        }
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
        OV("onAttach");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("saveInstance_auto_refresh", true);
    }

    @Override // X.C140Z
    public final DmtStatusView IV(boolean z) {
        DmtStatusView dmtStatusViewIV = super.IV(z);
        if (dmtStatusViewIV != null) {
            dmtStatusViewIV.setId(R.id.vli);
            SceneContextHookUtil.setViewInvokePoint(dmtStatusViewIV, "com.ss.android.ugc.aweme.feed.ui.FeedRecommendFragment.getStatusViewSafely()");
        }
        return dmtStatusViewIV;
    }

    @Override // X.C140Z, X.InterfaceC1964307fy
    public final C083V Q7(DeleteParams deleteParams) {
        T t2;
        T t3 = this.r;
        if (t3 == 0 || (t2 = t3.mModel) == 0) {
            return null;
        }
        return ((AbstractC1022640cbr) t2).LJJIZ(deleteParams);
    }

    public final void RV(int i) {
        if (getActivity() == null) {
            return;
        }
        C2401111IsM.LIZIZ.LJIILL(getActivity()).h.setValue(this.v.getItem(i));
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            SV(c1690660tzJ);
        } else {
            C822060W6n.LIZ(C20234413zf.class.getSimpleName());
            SV(c1690660tzJ);
        }
    }

    @Subscribe
    public void onDislikeUserEvent(C1232390i4A c1232390i4A) {
        User user;
        T t2 = this.r;
        if (t2 != 0 && (user = c1232390i4A.LIZ) != null) {
            ((FeedFetchPresenter) t2).deleteItemByUid(user.getUid());
            this.v.LLLILZLLLI(c1232390i4A);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onPartialRefreshEvent(C20208913vY c20208913vY) {
        if (c20208913vY != null) {
            ((FeedFetchPresenter) this.r).f = true;
            lM(c20208913vY.LIZJ, c20208913vY.LIZ, c20208913vY.LIZIZ, c20208913vY.LIZLLL);
        }
    }

    @Subscribe
    public void onRecommendFollowEvent(AnonymousClass1404 anonymousClass1404) {
        User user;
        T t2 = this.r;
        if (t2 != 0 && (user = anonymousClass1404.LIZ) != null) {
            ((FeedFetchPresenter) t2).deleteItemByUid(user.getUid());
            this.v.LLLLLJLJLL(anonymousClass1404.LIZ.getUid());
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0cZC, X.0cZE] */
    @Override // X.C140Z, X.InterfaceC1968107ga
    public final boolean Bq(InterfaceC1021000cZD listener) {
        if (!BV()) {
            return false;
        }
        ((FeedFetchPresenter) this.r).f = true;
        ?? r3 = new AbstractC1020990cZC() { // from class: X.0cZE
            @Override // X.AbstractC1020990cZC
            public final int LIZ() {
                return 0;
            }
        };
        Intrinsics.checkNotNullParameter(listener, "listener");
        r3.LIZ = listener;
        return ((C20208413vT) ((FeedFetchPresenter) this.r)).LJJLI(4, new C1020620cYb(r3));
    }

    @Override // X.C140Z
    public final DmtStatusView EV(Context context) {
        IMainBottomInflate mainBottomInflate;
        if (LegoInflaterRazorOpt.LIZ()) {
            mainBottomInflate = new MainBottomInflate();
        } else {
            mainBottomInflate = (IMainBottomInflate) Lego.INSTANCE.getComponent(new MainBottomInflate());
        }
        return mainBottomInflate.LIZIZ(context, new ACListenerS64S0100000_27(this, 2));
    }

    @Override // X.C140Z, X.InterfaceC1964307fy
    public final C083V FR(String str) {
        C2127808Fd c2127808Fd = new C2127808Fd();
        c2127808Fd.LIZ.LIZJ = this.v.getCurrentIndexP();
        String currentAwemeId = this.v.getCurrentAwemeId();
        DeleteParams deleteParams = c2127808Fd.LIZ;
        deleteParams.LIZLLL = currentAwemeId;
        deleteParams.LIZ = 1;
        deleteParams.LIZIZ = 4;
        c2127808Fd.LIZIZ(str);
        return Q7(c2127808Fd.LIZ());
    }

    @Override // X.C140Z, X.InterfaceC1964307fy
    public final C083V N6(String str) {
        C2127808Fd c2127808Fd = new C2127808Fd();
        c2127808Fd.LIZ.LIZJ = this.v.getCurrentIndexP();
        String currentAwemeId = this.v.getCurrentAwemeId();
        DeleteParams deleteParams = c2127808Fd.LIZ;
        deleteParams.LIZLLL = currentAwemeId;
        deleteParams.LIZ = 2;
        deleteParams.LIZIZ = 4;
        c2127808Fd.LIZJ(str);
        return Q7(c2127808Fd.LIZ());
    }

    public final void SV(C1690660tzJ c1690660tzJ) {
        SceneContextTracker.pop(SceneContextTracker.push(this, "handlePauseP", "fragment"));
        C202371140g.LIZJ(C202371140g.LIZ, "refresh", 5000L, null, 4);
        C1231970i3U c1231970i3U = this.v;
        if (c1231970i3U != null) {
            c1231970i3U.handlePauseP(c1690660tzJ);
        }
        C20234113zc c20234113zc = this.E;
        if (c20234113zc != null) {
            c20234113zc.b = false;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ((C202392141b) ViewModelProviders.of(activity).get(C202392141b.class)).d.LIZIZ("leave_tab");
        }
    }

    public final boolean cW(boolean z) {
        C1231970i3U c1231970i3U = this.v;
        int i = this.w.LIZ + 1;
        if (i >= c1231970i3U.getItemCount()) {
            return false;
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.o;
        if (feedSwipeRefreshLayout != null && feedSwipeRefreshLayout.u) {
            return false;
        }
        c1231970i3U.setCurrentItem(i, z);
        C1022650cbs c1022650cbs = this.w;
        if (i > c1022650cbs.LIZ) {
            c1022650cbs.LIZ = i;
        }
        return true;
    }

    public final boolean dW(boolean z) {
        C1231970i3U c1231970i3U = this.v;
        int currentIndex = c1231970i3U.getCurrentIndex() + 1;
        if (currentIndex >= c1231970i3U.getItemCount()) {
            return false;
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.o;
        if (feedSwipeRefreshLayout != null && feedSwipeRefreshLayout.u) {
            return false;
        }
        c1231970i3U.setCurrentItem(currentIndex, z);
        C1022650cbs c1022650cbs = this.w;
        if (currentIndex > c1022650cbs.LIZ) {
            c1022650cbs.LIZ = currentIndex;
        }
        return true;
    }

    @Subscribe
    public void onDeleteAwemeEvent(DeleteAwemeEvent deleteAwemeEvent) {
        if (!TextUtils.equals(deleteAwemeEvent.LIZIZ, "homepage_hot") && !TextUtils.equals(deleteAwemeEvent.LIZIZ, "general_search")) {
            return;
        }
        FeedNegativeFeedbackChecker feedNegativeFeedbackChecker = this.F;
        if (feedNegativeFeedbackChecker != null) {
            feedNegativeFeedbackChecker.LIZIZ(deleteAwemeEvent.LIZ);
        }
        C1022650cbs c1022650cbs = this.w;
        if (c1022650cbs != null) {
            int currentIndex = this.v.getCurrentIndex();
            int i = c1022650cbs.LIZ;
            if (i > currentIndex) {
                c1022650cbs.LIZ = i - 1;
            }
        }
    }

    @Subscribe
    public void onFeedFetchEvent(C1351430lAA c1351430lAA) {
        if (TextUtils.equals(c1351430lAA.LIZ, "from_full_recommend")) {
            int i = 99;
            if (99 != c1351430lAA.LIZIZ) {
                i = 0;
            }
            boolean zPush = SceneContextTracker.push(this, "sendPreLoadRequest", "fragment");
            ((FeedFetchPresenter) this.r).f = true;
            eW(i);
            SceneContextTracker.pop(zPush);
        }
    }

    @Subscribe
    public void onFollowPublishVideoEvent(C1024710cfC c1024710cfC) {
        if (getUserVisibleHint() && c1024710cfC.LIZ != null && !c1024710cfC.LJ.equals("FAMILIAR")) {
            if (getParentFragment() != null && !getParentFragment().isVisible()) {
                return;
            }
            this.v.LLLFFI();
            C1024700cfB.LIZIZ(this, c1024710cfC, 0);
        }
    }

    @Subscribe
    public void onNetStateChangeEvent(C459680Htb c459680Htb) {
        if (!C428901eu.LIZ()) {
            return;
        }
        if (NetworkStateManager.getInstance().LIZ()) {
            ThreadUtils.runOnUiThread(new ARunnableS376S0100000_40(this, 2));
            if (this.v.getCurrentAwemeId().equalsIgnoreCase(this.N)) {
                onLoadMore();
                return;
            }
            return;
        }
        if (this.C == -1) {
            return;
        }
        ThreadUtils.runOnUiThread(new ARunnableS359S0100000_23(this, 1));
    }

    @Subscribe
    public void onPrivacyControlEvent(C806602yj c806602yj) {
        List<String> list = c806602yj.LIZ;
        if (list != null && !list.isEmpty()) {
            for (final String str : list) {
                C978530bSi c978530bSi = C978530bSi.LIZ;
                Function0 function0 = new Function0() { // from class: X.08Ff
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        C20234413zf c20234413zf = this.a;
                        String str2 = str;
                        Aweme currentAweme = c20234413zf.v.getCurrentAweme();
                        if (currentAweme != null) {
                            if (TextUtils.equals(str2, currentAweme.getAid())) {
                                FeedRecallHelper.LIZ.getClass();
                                FeedRecallHelper.LJIIIIZZ(str2);
                                return null;
                            }
                            c20234413zf.deleteItem(str2);
                            return null;
                        }
                        return null;
                    }
                };
                c978530bSi.getClass();
                C978530bSi.LIZJ(function0);
            }
        }
    }

    @Subscribe
    public void onReduceRecommendEvent(AnonymousClass1070 anonymousClass1070) {
        for (Aweme aweme : AnonymousClass1164.LIZIZ.LJIIIIZZ().check(VV())) {
            if (aweme != null) {
                PU(aweme);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1408] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.13sp] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.08Fe] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.13WN] */
    public C20234413zf(boolean z) {
        this.y = new CompositeDisposable();
        this.B = new CopyOnWriteArrayList();
        this.C = -1;
        this.D = false;
        this.G = new Object() { // from class: X.1408
        };
        this.H = null;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedRecommendFragment_<init>_mHandler");
        this.I = transmitHandler;
        this.K = false;
        this.L = false;
        this.M = false;
        this.N = "8712345678";
        this.P = new Runnable() { // from class: X.13sp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (SmartClientExperiment.isOpenRecommendFeedLoadMoreAI() && this.a.v.isPageResumed()) {
                    RecommendFeedAIHelper recommendFeedAIHelper = RecommendFeedAIHelper.LIZ;
                    C20234413zf c20234413zf = this.a;
                    int i = c20234413zf.C;
                    Aweme item = c20234413zf.v.getItem(i);
                    List<Aweme> listVV = this.a.VV();
                    C13WN callback = this.a.R;
                    recommendFeedAIHelper.getClass();
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    if (item != null && listVV != null && i >= 0) {
                        System.out.print((Object) "SmartClientHelper - onTimeDecisionPoint：runPackage");
                        RecommendFeedAIHelper.LIZ(i, item, listVV, callback);
                    }
                    this.a.gW();
                }
            }
        };
        this.Q = new RunnableC1236330iAW(new InterfaceC2128108Fg() { // from class: X.08Fe
            @Override // X.InterfaceC2128108Fg
            public final boolean LIZ(ArrayList<Aweme> arrayList) {
                if (arrayList.size() > 0) {
                    HashSet<String> hashSet = new HashSet<>();
                    for (int i = 0; i < arrayList.size(); i++) {
                        hashSet.add(arrayList.get(i).getAid());
                    }
                    C20234413zf c20234413zf = this.LIZ;
                    C2127808Fd c2127808Fd = new C2127808Fd();
                    c2127808Fd.LIZ.LIZJ = this.LIZ.v.getCurrentIndexP();
                    String currentAwemeId = this.LIZ.v.getCurrentAwemeId();
                    DeleteParams deleteParams = c2127808Fd.LIZ;
                    deleteParams.LIZLLL = currentAwemeId;
                    deleteParams.LIZ = 3;
                    deleteParams.LIZIZ = 2;
                    deleteParams.LJFF = hashSet;
                    C083V c083vQ7 = c20234413zf.Q7(c2127808Fd.LIZ());
                    if (c083vQ7 != null && c083vQ7.LIZJ == 0) {
                        return true;
                    }
                }
                return false;
            }
        });
        this.R = new InterfaceC19894312lu() { // from class: X.13WN
            @Override // X.InterfaceC19894312lu
            public final void LIZ() {
                this.LIZ.eW(2);
            }

            @Override // X.InterfaceC19894312lu
            public final void LIZJ() {
                this.LIZ.eW(1);
            }

            @Override // X.InterfaceC19894312lu
            public final void LIZIZ(List<String> list) {
                ArrayList arrayList = (ArrayList) list;
                if (arrayList.size() > 0) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        boolean zDeleteItem = this.LIZ.deleteItem((String) arrayList.get(i));
                        SmartClientLog smartClientLog = SmartClientLog.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("mRecommendFeedAIResultCallback - delete aid = ");
                        sb.append((String) arrayList.get(i));
                        sb.append(" ,deleteStatus = ");
                        sb.append(zDeleteItem);
                        sb.append(" ,desc = ");
                        sb.append((String) null);
                        smartClientLog.i("FeedRecommendFragment", StringBuilderCache.release(sb));
                    }
                }
            }
        };
        this.S = null;
        this.T = true;
        this.U = false;
        this.V = new C20235713zs();
        this.f4123X = true;
        this.v = new C1231970i3U(z);
    }

    @Override // X.InterfaceC1676750tcs
    public final void GH(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRecommendFeedBgColor, show: ");
        sb.append(z);
        ALog.i("FeedRecommendFragment", StringBuilderCache.release(sb));
        if (getContext() != null && super.getView() != null) {
            if (z) {
                this.f4124Y = super.getView().getBackground();
                super.getView().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstBGInverse));
            } else {
                super.getView().setBackground(this.f4124Y);
                this.f4124Y = null;
            }
        }
    }

    public final boolean eW(final int i) {
        FeedEventCenter.LIZ.LIZ(i);
        boolean zLJJLI = ((C20208413vT) ((FeedFetchPresenter) this.r)).LJJLI(4, new AbstractC1020580cYX(i) { // from class: X.0cYY
        });
        if (zLJJLI) {
            C20235713zs c20235713zs = this.V;
            int i2 = this.C;
            c20235713zs.getClass();
            if (((Boolean) LoadMoreReportAB.LIZ.getValue()).booleanValue()) {
                c20235713zs.LIZIZ = C13Q3.LIZIZ();
                c20235713zs.LIZJ = TTNetInit.getEffectiveConnectionType();
                SmartHARService.Companion.getClass();
                c20235713zs.LIZLLL = C135L.LIZ.getRecentlyStatus();
                c20235713zs.LJI = i2;
                c20235713zs.LJII = System.currentTimeMillis();
            }
        }
        return zLJJLI;
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            SceneContextTracker.pop(SceneContextTracker.push(this, "handleResumeP", "fragment"));
            C1231970i3U c1231970i3U = this.v;
            if (c1231970i3U != null) {
                c1231970i3U.handleResumeP(c1690660tzJ);
            }
            C20234113zc c20234113zc = this.E;
            if (c20234113zc != null) {
                c20234113zc.b = true;
                Runnable runnable = c20234113zc.c;
                if (runnable != null) {
                    Intrinsics.checkNotNull(runnable);
                    runnable.run();
                    c20234113zc.c = null;
                }
                c20234113zc.LIZIZ();
                return;
            }
            return;
        }
        C822060W6n.LIZIZ(C20234413zf.class.getSimpleName());
        SceneContextTracker.pop(SceneContextTracker.push(this, "handleResumeP", "fragment"));
        C1231970i3U c1231970i3U2 = this.v;
        if (c1231970i3U2 != null) {
            c1231970i3U2.handleResumeP(c1690660tzJ);
        }
        C20234113zc c20234113zc2 = this.E;
        if (c20234113zc2 == null) {
            return;
        }
        c20234113zc2.b = true;
        Runnable runnable2 = c20234113zc2.c;
        if (runnable2 != null) {
            Intrinsics.checkNotNull(runnable2);
            runnable2.run();
            c20234113zc2.c = null;
        }
        c20234113zc2.LIZIZ();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onAwemeCollectSuccessEvent(C999690c0q c999690c0q) {
        IFeedViewHolder viewHolder;
        Aweme aweme;
        NearbyBubbleStruct nearbyBubbleStruct;
        int iIntValue;
        if (c999690c0q == null || !YV() || !isActive() || (viewHolder = getViewHolder()) == null || (aweme = viewHolder.getAweme()) == null || aweme.getAid() == null || !TextUtils.equals(aweme.getAid(), c999690c0q.LIZ) || !"homepage_hot".equals(this.d) || (nearbyBubbleStruct = aweme.nearbyTabBubble) == null) {
            return;
        }
        Integer num = nearbyBubbleStruct.nearbyTabBubbleType;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        FragmentActivity activity = getActivity();
        if (iIntValue == 1 && activity != null) {
            C2401111IsM.LIZIZ.LJJJJI(activity, aweme.getAid(), "collect", 3);
        }
    }

    @Subscribe
    public void onVideoPublishEvent(C21629419e5 c21629419e5) {
        Aweme awemeLLIIIZ;
        if (c21629419e5.LIZ != 15 || (awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ((Aweme) c21629419e5.LIZIZ)) == null || PrivacyPermissionService.LIZIZ.LIZ(awemeLLIIIZ) || !YV() || AccountProxyService.userService().getCurUser().getPublishLandingTab() != 2) {
            return;
        }
        int currentIndex = this.v.getCurrentIndex() + 1;
        T t2 = this.r;
        InsertParam<Aweme> insertParam = new InsertParam<>(Collections.singletonList(awemeLLIIIZ), currentIndex, true, 1);
        T t3 = t2.mModel;
        if (t3 != 0) {
            ((AbstractC1022640cbr) t3).LJJJJJ(insertParam, false);
        }
        this.v.setCurrentItem(currentIndex, true);
        DmtStatusView dmtStatusViewIV = IV(true);
        if (dmtStatusViewIV != null) {
            dmtStatusViewIV.reset();
        }
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        this.v.setUserVisibleHint(z);
        if (!z) {
            if (isResumed()) {
                C1259950imc c1259950imc = C997103oM.LIZ;
                c1259950imc.LJ = false;
                c1259950imc.LJII = false;
                WarmBootLogger.LIZ = false;
                C1289400jY7.LIZ();
                if (C19909912oQ.LIZIZ) {
                    C19909912oQ.LIZ = false;
                    C19909912oQ.LIZIZ = false;
                }
            }
            C1289380jY5.LJ(0, "feed", "hot");
            if (isViewValid()) {
                C19353610gt.LIZIZ("homepage_hot");
            }
        } else {
            EventBusWrapper.post(new C2209551BTa(true, "FeedRecommendFragment"));
            if (this.T) {
                this.T = false;
                PageShowParams pageShowParams = new PageShowParams();
                pageShowParams.setReuse(true);
                BtmViewPagerUtils.INSTANCE.setUserVisibleHint(this, true, pageShowParams);
            }
        }
        if (this.T) {
            LegoPreloadManager.handlePreload("feed_recommend_fragment_visible");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void WV(int i) {
        try {
            if (!this.L && !this.v.getCurrentAwemeId().equalsIgnoreCase(this.N)) {
                if (((AbstractC1022640cbr) ((FeedFetchPresenter) this.r).getModel()).getItems() != null && ((AbstractC1022640cbr) ((FeedFetchPresenter) this.r).getModel()).getItems().get(((AbstractC1022640cbr) ((FeedFetchPresenter) this.r).getModel()).getItems().size() - 1).getAid().equalsIgnoreCase(this.N)) {
                    return;
                }
                this.L = true;
                this.l.LIZJ();
                Aweme aweme = new Aweme();
                aweme.setAwemeType(2001);
                aweme.setAid(this.N);
                ArrayList arrayList = new ArrayList();
                arrayList.add(aweme);
                InsertParam<Aweme> insertParam = new InsertParam<>(arrayList, i, true, arrayList.size());
                T t2 = ((FeedFetchPresenter) this.r).mModel;
                if (t2 != 0) {
                    ((AbstractC1022640cbr) t2).LJJJJJ(insertParam, true);
                }
                if (this.C == -1) {
                    this.C = 0;
                }
                this.L = false;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.fee21", "intconoffset", "java/lang/Exception", ProfileManager.VERSION);
            this.L = false;
            CrashlyticsWrapper.catchException(e);
        }
    }

    @Override // X.InterfaceC1024720cfD
    public final void XS(Aweme aweme) {
        if (aweme == null) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f113041, 1).show();
            return;
        }
        C1231970i3U c1231970i3U = this.v;
        if (c1231970i3U.getAdapter() != null) {
            List<Aweme> items = c1231970i3U.getAdapter().getItems();
            int currentIndex = c1231970i3U.getCurrentIndex();
            int i = 0;
            while (true) {
                if (i >= items.size()) {
                    break;
                }
                if (items.get(i) != null && items.get(i).getAid() != null && items.get(i).getAid().equals(aweme.getAid())) {
                    if (i == -1) {
                        break;
                    }
                    if (i != currentIndex) {
                        if (i > currentIndex) {
                            c1231970i3U.deleteAwemeAtPos(i, aweme);
                        } else {
                            c1231970i3U.deleteAwemeAtPos(i, aweme);
                        }
                    } else {
                        return;
                    }
                } else {
                    i++;
                }
            }
            currentIndex++;
            if (currentIndex != -1) {
                try {
                    c1231970i3U.insertItem(aweme, currentIndex);
                } catch (InsertOutOfRangeException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pa.ful1", "han12folpubvi", "com/ss/android/ugc/aweme/common/presenter/InsertOutOfRangeException", ProfileManager.VERSION);
                    CrashlyticsWrapper.catchException(e);
                }
                c1231970i3U.setCurrentItem(currentIndex, true);
            }
        }
    }

    @Override // X.C1B2O
    public final void handlePageStop(boolean z) {
        super.handlePageStop(z);
        if (SmartClientExperiment.isOpenRecommendFeedLoadMoreAI()) {
            QmiHandler.removeCallbacks2(this.I, this.P);
        }
        CommercializeCrashDataManagerService.INSTANCE.onPagePause("feed");
        EventBusWrapper.post(new C1679660thZ(2, this.v.getCurrentAweme(), this.v));
        EventBusWrapper.post(new C1384070m0o(2, this.v.getCurrentAweme()));
        this.v.handlePageStop(z);
        NoNetDetectHelper.LIZJ.set(false);
        this.v.LLLJ();
        IFeedViewHolder viewHolder = getViewHolder();
        if (viewHolder != null) {
            InterfaceC1668730tPw commerceDelegate = viewHolder.getCommerceDelegate();
            if (commerceDelegate != null) {
                commerceDelegate.LLLLIILLL();
            }
            if (viewHolder.getVideoItemParams() != null && viewHolder.getVideoItemParams().commonVideoDelegate != null) {
                viewHolder.getVideoItemParams().commonVideoDelegate.LLJ();
            }
        }
        if (UnConsumedFeedCacheSaveConfig.LIZ(16)) {
            ThreadPoolHelper.getBackgroundExecutor().execute(new ARunnableS155S0000000_27(37));
        }
        BtmSDK.INSTANCE.onPageHide((Fragment) this, Boolean.TRUE);
    }

    @Override // X.C140Z, X.C1B2O
    public final boolean nf(boolean z) {
        T t2 = this.r;
        if (t2 == 0) {
            return false;
        }
        FeedFetchPresenter feedFetchPresenter = (FeedFetchPresenter) t2;
        boolean z2 = feedFetchPresenter.f;
        if (feedFetchPresenter.getModel() != 0) {
            Lazy lazy = FeedCacheDuplicatesRequestExp.LIZ;
            if (FeedCacheDuplicatesRequestExp.LIZ(((AbstractC1023460cdB) this.r.getModel()).getItems())) {
                Lazy lazy2 = FeedCacheDuplicatesRequestShuntExp.LIZ;
                if (C709802j7.LIZIZ()) {
                    Keva.getRepo("cache_duplicates_request_shunt").storeString("vid", (String) FeedCacheDuplicatesRequestShuntExp.LIZ.getValue());
                }
            }
        }
        if (!super.nf(z) && !z2) {
            return false;
        }
        FeedFetchPresenter feedFetchPresenter2 = (FeedFetchPresenter) this.r;
        T t3 = feedFetchPresenter2.mModel;
        if (t3 != 0) {
            ((AbstractC1022640cbr) t3).LJJJJL(z);
        }
        feedFetchPresenter2.a = z;
        if (z2) {
            this.s.setRefreshing(false);
            EventBusWrapper.post(new C20222813xn());
            return true;
        }
        EventBusWrapper.post(new Object() { // from class: X.1407
        });
        if (ZV()) {
            if (!z) {
                String str = this.j;
                if (!TextUtils.isEmpty(str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("requestMethod:");
                    sb.append(str);
                    CrashlyticsWrapper.log(2, "FeedRecommendFragment", StringBuilderCache.release(sb));
                    if ("press_back".equals(str)) {
                        return fW(5);
                    }
                    if ("interest_select".equals(str)) {
                        this.v.L1 = true;
                        return fW(6);
                    }
                    this.j = "";
                }
            }
            LiveOuterService.LLLLLLIL().LLL().getClass();
            return fW(1);
        }
        CrashlyticsWrapper.log(4, "FeedRecommendFragment", "try refresh from load_latest?");
        return ((C20208413vT) ((FeedFetchPresenter) this.r)).LJJLI(4, new C1020600cYZ());
    }

    @Override // X.C140Z, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        InterfaceC20123613hn interfaceC20123613hnLIZLLL;
        super.onCreate(bundle);
        AwemePaasTargetUtilsKt.call(new AObjectS318S0100000_27(this, 9));
        String name = C20234413zf.class.getSimpleName();
        Intrinsics.checkNotNullParameter(name, "name");
        C822060W6n.LIZJ.put(name, Boolean.TRUE);
        super.Pf(new InterfaceC202449143g() { // from class: X.140C
            @Override // X.InterfaceC202449143g
            public final void onRefreshFinish() {
                InterfaceC202449143g interfaceC202449143g = this.LIZ.A;
                if (interfaceC202449143g != null) {
                    interfaceC202449143g.onRefreshFinish();
                }
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.B).iterator();
                while (it.hasNext()) {
                    ((InterfaceC202449143g) it.next()).onRefreshFinish();
                }
            }

            @Override // X.InterfaceC202449143g
            public final void onRefreshStartManually() {
                InterfaceC202449143g interfaceC202449143g = this.LIZ.A;
                if (interfaceC202449143g != null) {
                    interfaceC202449143g.onRefreshStartManually();
                }
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.B).iterator();
                while (it.hasNext()) {
                    ((InterfaceC202449143g) it.next()).onRefreshStartManually();
                }
            }

            @Override // X.InterfaceC202449143g
            public final void onReleaseAndRefresh() {
                InterfaceC202449143g interfaceC202449143g = this.LIZ.A;
                if (interfaceC202449143g != null) {
                    interfaceC202449143g.onReleaseAndRefresh();
                }
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.B).iterator();
                while (it.hasNext()) {
                    ((InterfaceC202449143g) it.next()).onReleaseAndRefresh();
                }
            }

            @Override // X.InterfaceC202449143g
            public final void onReleaseAndScrollBack() {
                InterfaceC202449143g interfaceC202449143g = this.LIZ.A;
                if (interfaceC202449143g != null) {
                    interfaceC202449143g.onReleaseAndScrollBack();
                }
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.B).iterator();
                while (it.hasNext()) {
                    ((InterfaceC202449143g) it.next()).onReleaseAndScrollBack();
                }
            }

            @Override // X.InterfaceC202449143g
            public final void LIZ(boolean z) {
                InterfaceC202449143g interfaceC202449143g = this.LIZ.A;
                if (interfaceC202449143g != null) {
                    interfaceC202449143g.LIZ(z);
                }
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.B).iterator();
                while (it.hasNext()) {
                    ((InterfaceC202449143g) it.next()).LIZ(z);
                }
            }

            @Override // X.InterfaceC202449143g
            public final void onOverScroll(float f, float f2) {
                InterfaceC202449143g interfaceC202449143g = this.LIZ.A;
                if (interfaceC202449143g != null) {
                    interfaceC202449143g.onOverScroll(f, f2);
                }
                Iterator it = ((CopyOnWriteArrayList) this.LIZ.B).iterator();
                while (it.hasNext()) {
                    ((InterfaceC202449143g) it.next()).onOverScroll(f, f2);
                }
            }
        });
        if (!C19353610gt.LIZJ("homepage_hot").isValid() && (interfaceC20123613hnLIZLLL = C19353610gt.LIZLLL(C985403mT.LIZ("homepage_hot"), "homepage_hot")) != null) {
            interfaceC20123613hnLIZLLL.LIZJ(1, "is_on_create");
        }
        OV("onCreate");
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        C0UWR c0uwr = new C0UWR() { // from class: X.13zx
            @Override // X.C0UWR
            public final IFeedViewHolder getCurrentViewHolder() {
                return this.a.getViewHolder();
            }
        };
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        C788130Up6.LIZ(C0UWR.class, c0uwr, activity);
        C0XS2 c0xs2 = new C0XS2() { // from class: X.14EC
            @Override // X.C0XS2
            public final void dismissShareDialog() {
                C20234413zf c20234413zf = this.a;
                if (c20234413zf.v.isShareDialogShowing()) {
                    c20234413zf.v.dismissShareDialog();
                }
            }

            @Override // X.C0XS2
            public final boolean hasDialogShowing() {
                if (!this.a.v.isShareDialogShowing() && !CommercializeGlueService.LJJIFFI().LJIILJJIL(this.a.getFragmentManager())) {
                    return false;
                }
                return true;
            }
        };
        FragmentActivity activity2 = getActivity();
        c788130Up6.getClass();
        C788130Up6.LIZ(C0XS2.class, c0xs2, activity2);
        SplashAdServices.LJFF().LJFF(this);
        C2158808Rb.a = this;
        EventBusWrapper.register(this);
        if (LiveInitOptNewAB.LJFF()) {
            try {
                C2209221BRt c2209221BRtLIZ = C2209211BRs.LIZ(getActivity());
                if (c2209221BRtLIZ != null) {
                    c2209221BRtLIZ.c.LIZIZ(getActivity(), new Observer<C1016980cSj>() { // from class: X.13zt
                        @Override // androidx.lifecycle.Observer
                        public final void onChanged(Object obj) {
                            if (!"IFeedListType.RECOMMEND".equals(((C1016980cSj) obj).LIZIZ)) {
                                LiveScenesInitManager.LIZIZ(7, null);
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ui.fee21", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        EventBusWrapper.post(new C1679660thZ(1, this.v.getCurrentAweme(), this.v));
    }

    @Override // X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        int i = 0;
        if (this.f4123X) {
            this.f4123X = false;
        }
        if (C428901eu.LIZ() && !this.K && this.r.getModel() != null) {
            ThreadUtils.runOnUiThread(new ARunnableS359S0100000_23(this, 0));
        }
        if (!NetworkStateManager.getInstance().LIZ() && !AccountProxyService.userService().getCurUserId().equalsIgnoreCase("") && !AccountProxyService.userService().getCurUserId().equals("0")) {
            if (this.C == -1) {
                OfflineReportEvent.LJJLIL = "launch";
            } else {
                OfflineReportEvent.LJJLIL = "feed";
            }
            if (AppLog.getCurrentSessionId() != null) {
                if (OfflineReportEvent.LJJLIIIJLLLLLLLZ.equals(AppLog.getCurrentSessionId())) {
                    OfflineReportEvent.LJJLIIJ++;
                } else {
                    String currentSessionId = AppLog.getCurrentSessionId();
                    Intrinsics.checkNotNullExpressionValue(currentSessionId, "getCurrentSessionId(...)");
                    OfflineReportEvent.LJJLIIIJLLLLLLLZ = currentSessionId;
                    OfflineReportEvent.LJJLIIJ = 1;
                }
            }
            if (OfflineKevaUtils.LJIIIIZZ() > 0) {
                i = 1;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("order", OfflineReportEvent.LJJLIIJ);
            eventMapBuilderNewBuilder.appendParam("enter_from", OfflineReportEvent.LJJLIL);
            eventMapBuilderNewBuilder.appendParam("network_status", OfflineReportEvent.LIZ());
            eventMapBuilderNewBuilder.appendParam("has_cache", i);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("offline_mode_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineReportEvent", "reportOfflineModeStatus", "()V", "0");
        }
    }

    @Override // X.C1B2O
    public final void handlePageResume(boolean z) {
        PageShowParams pageShowParams = new PageShowParams();
        pageShowParams.setReuse(true);
        BtmSDK.INSTANCE.onPageShow((Fragment) this, (Boolean) null, pageShowParams);
        if (SmartClientExperiment.isOpenRecommendFeedLoadMoreAI()) {
            RecommendFeedAIHelper recommendFeedAIHelper = RecommendFeedAIHelper.LIZ;
            int i = this.C;
            Aweme item = this.v.getItem(i);
            List<Aweme> listVV = VV();
            C13WN callback = this.R;
            recommendFeedAIHelper.getClass();
            Intrinsics.checkNotNullParameter(callback, "callback");
            if (item != null && listVV != null && i >= 0) {
                System.out.print((Object) "SmartClientHelper - onResumeDecisionPoint：runPackage");
                RecommendFeedAIHelper.LIZ(i, item, listVV, callback);
            }
            gW();
        }
        NoNetDetectHelper.LIZJ.set(true);
        if (getUserVisibleHint() && isViewValid()) {
            super.handlePageResume(z);
            CommercializeCrashDataManagerService.INSTANCE.onPageResume("feed");
            EventBusWrapper.post(new C1679660thZ(1, this.v.getCurrentAweme(), this.v));
            EventBusWrapper.post(new C1384070m0o(1, this.v.getCurrentAweme()));
            if (z) {
                if (this.x != null) {
                    this.v.tryResumePlay();
                }
                this.v.hideIvPlay();
            } else {
                this.v.handlePageResume();
            }
            xV();
            IFeedViewHolder viewHolder = getViewHolder();
            if (viewHolder != null) {
                viewHolder.onPanelHandlePageResume();
                Aweme aweme = viewHolder.getAweme();
                if (aweme.isLive() && aweme.isAd()) {
                    viewHolder.onHolderResume(2);
                }
                InterfaceC1668730tPw commerceDelegate = viewHolder.getCommerceDelegate();
                if (commerceDelegate != null) {
                    commerceDelegate.LLLL();
                    commerceDelegate.LLLLII();
                    getChildFragmentManager();
                    viewHolder.getVideoPlayerView();
                    commerceDelegate.LLLLIL();
                }
            }
            C1023950cdy.LIZ.getClass();
            if (ABManager.getInstance().getBooleanValue(true, "enable_recommend_filter_follow", 31744, false) && (!C1023950cdy.LIZJ.isEmpty()) && C1023950cdy.LIZIZ) {
                List<Aweme> listLJJJJI = ((AbstractC1022640cbr) this.r.getModel()).LJJJJI(this.v.getCurrentAweme());
                if (!CollectionUtils.isEmpty(listLJJJJI)) {
                    this.v.LLLLLLLZIL(listLJJJJI, false);
                }
            }
            int currentIndex = this.v.getCurrentIndex();
            List<? extends Aweme> items = ((AbstractC1023460cdB) this.r.getModel()).getItems();
            FamiliarTabServiceImpl.LIZ().repetitionService().LJIILJJIL(currentIndex, items);
            if (!CollectionUtils.isEmpty(items)) {
                this.v.LLLLLLLZIL(items, false);
            }
            this.v.LLLIZZ();
            C1024930cfY c1024930cfY = C1024930cfY.LIZ;
            C1231970i3U c1231970i3U = this.v;
            c1231970i3U.getFeedContext();
            c1024930cfY.getClass();
            C1024930cfY.LIZ(c1231970i3U, "page_resume");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0040, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean fW(int r11) {
        /*
            Method dump skipped, instructions count: 600
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20234413zf.fW(int):boolean");
    }

    public static int UV(int i, Context context) {
        return (int) (i * context.getResources().getDisplayMetrics().density);
    }

    @Override // X.InterfaceC1079350e5K
    public final InterfaceC1067450dm8 hQ0(String str, String str2) {
        IFeedViewHolder viewHolderByAwemeId;
        if (!TextUtils.equals(this.v.getEventType(), str) || (viewHolderByAwemeId = this.v.getViewHolderByAwemeId(str2)) == null) {
            return null;
        }
        return viewHolderByAwemeId.getTrackNode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v55, types: [X.14KM] */
    /* JADX WARN: Type inference failed for: r1v16, types: [X.13so] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.13zi, com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout$OnRefreshListener] */
    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws JSONException {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        StateSensitiveLock stateSensitiveLock;
        MutableLiveData<Integer> mutableLiveData;
        final boolean z;
        boolean z2;
        AwemePaasTargetUtilsKt.call(new AObjectS120S0000000_27(6));
        super.onViewCreated(view, bundle);
        this.f4121J = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIL(this, this, "homepage_hot");
        this.v.onViewCreated(view, bundle);
        this.v.LLLLLLZ(this);
        this.v.setCheckLoadMoreListener(this);
        this.v.setDeleteItemListener(this);
        this.v.setInsertItemListener(this);
        C1231970i3U c1231970i3U = this.v;
        boolean zLIZ = C1674100tYb.LIZ("homepage_hot");
        VerticalViewPager verticalViewPager = c1231970i3U.mViewPager;
        if (verticalViewPager != null) {
            verticalViewPager.setEnablePrefetchView(zLIZ);
        }
        ?? r2 = new SwipeRefreshLayout.OnRefreshListener() { // from class: X.13zi
            @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                String strRelease;
                if (this.a.getActivity() != null && this.a.getActivity().getWindow() != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.a.getActivity().getWindow()).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getActivity().getResources(), R.color.ConstBGInverse));
                }
                if (!NetworkUtils.isNetworkAvailable(this.a.getActivity())) {
                    if (SeekBarBufferBlockTypeExperiment.LIZ()) {
                        DuxToastV2.INSTANCE.LJI(this.a.getActivity(), new DuxToastContent.DuxToastTextContent(this.a.getResources().getString(R.string.network_unavailable)), new C954403hT(DuxUnitExtensionKt.dp2px(56)), new DuxToastTopLocation(0, DuxUnitExtensionKt.dp2px(86)));
                    } else {
                        DmtToast.makeNegativeToast(this.a.getActivity(), R.string.network_unavailable).show();
                    }
                    this.a.s.setRefreshing(false);
                    return;
                }
                if (this.a.getViewHolder() != null && this.a.getViewHolder().getAweme() != null) {
                    Aweme aweme = this.a.getViewHolder().getAweme();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" desc: ");
                    sb.append(aweme.getDesc());
                    sb.append(" aid: ");
                    sb.append(aweme.getAid());
                    sb.append(" awemeType: ");
                    sb.append(aweme.getAwemeType());
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = "";
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mCurrentPosition: ");
                sb2.append(this.a.C);
                sb2.append(strRelease);
                CrashlyticsWrapper.log(6, "FeedRecommendFragment", StringBuilderCache.release(sb2));
                EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                eventJsonBuilderNewBuilder.addValuePair("pos", Integer.valueOf(this.a.C));
                eventJsonBuilderNewBuilder.addValuePair("info", strRelease);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_no_reason_refresh", eventJsonBuilderNewBuilder.build(), "com.ss.android.ugc.aweme.feed.ui.FeedRecommendFragment", "com.ss.android.ugc.aweme.feed.ui.FeedRecommendFragment$9", "onRefresh", "()V", "0");
                C20234413zf c20234413zf = this.a;
                if (c20234413zf.C > 0) {
                    c20234413zf.s.setRefreshing(false);
                    return;
                }
                if (c20234413zf.ZV()) {
                    this.a.getClass();
                    this.a.fW(2);
                } else {
                    ((C20208413vT) ((FeedFetchPresenter) this.a.r)).LJJLI(4, new C1020600cYZ());
                }
                C20234413zf c20234413zf2 = this.a;
                if (c20234413zf2.getActivity() != null) {
                    FragmentActivity activity = c20234413zf2.getActivity();
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    ((LiveData) ((FeedRefreshViewModel) ViewModelProviders.of(activity).get(FeedRefreshViewModel.class)).a.getValue()).setValue(0);
                }
                C202371140g.LIZJ(C202371140g.LIZ, "refresh", 5000L, null, 4);
                MainPageMobHelperImpl.LIZIZ().LIZ(this.a.v.getCurrentAweme(), 0);
                LiveOuterService.LLLLLLIL().LLL().getClass();
                C1235000i8N c1235000i8N = this.a.H;
                if (c1235000i8N != null) {
                    c1235000i8N.LIZJ = 1;
                }
                AwemeNetDetector.LIZ.getClass();
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "AwemeNetDetector_tryToCheckFetchFeedNoNet");
                transmitHandler.postDelayed(RunnableC1234990i8M.a, 5000L);
            }
        };
        this.z = r2;
        this.o.setOnRefreshListener(r2);
        C1318760kJT c1318760kJTYk1 = C1318760kJT.Yk1(ViewModelProviders.of(getActivity()), this);
        this.x = c1318760kJTYk1;
        c1318760kJTYk1.al1("onNewIntent", new AObserverS256S0100000_26(this, 32), false);
        GoldenHouse.LIZ().LJIIZILJ(this, new C0UZY() { // from class: X.13so
            @Override // X.C0UZY
            public final boolean LIZ(List list) {
                int itemCount;
                C20234413zf c20234413zf = this.LIZ;
                int i = C20234413zf.Z;
                c20234413zf.getClass();
                try {
                    ABConfig.LIZ.getClass();
                    if (((Boolean) ABConfig.LJJIJ.getValue()).booleanValue()) {
                        List<Aweme> listVV = c20234413zf.VV();
                        ArrayList arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            Aweme aweme = (Aweme) it.next();
                            if (aweme != null) {
                                for (Aweme aweme2 : listVV) {
                                    if (aweme2 != null && TextUtils.equals(aweme2.getAid(), aweme.getAid())) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("GoldHouseCache found insert duplicate aid:");
                                        sb.append(aweme.getAid());
                                        ALog.i("FeedRecommendFragment", StringBuilderCache.release(sb));
                                        arrayList.add(aweme);
                                    }
                                }
                            }
                        }
                        if (arrayList.size() > 0) {
                            list.removeAll(arrayList);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("GoldHouseCache after delete duplicate aweme, remain insert aweme size:");
                            sb2.append(list.size());
                            ALog.i("FeedRecommendFragment", StringBuilderCache.release(sb2));
                        }
                        if (list.size() == 0) {
                            return false;
                        }
                    }
                    int i2 = c20234413zf.C + 1;
                    C1231970i3U c1231970i3U2 = c20234413zf.v;
                    if (c1231970i3U2 != null) {
                        itemCount = c1231970i3U2.getItemCount();
                    } else {
                        itemCount = 0;
                    }
                    if (c20234413zf.C == -1 && itemCount > 0) {
                        i2 = 1;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("GoldHouseCache: observeHouseOpen release, currentPosition:");
                    sb3.append(c20234413zf.C);
                    sb3.append(",insert position: ");
                    sb3.append(i2);
                    sb3.append(",insert size:");
                    sb3.append(list.size());
                    ALog.i("FeedRecommendFragment", StringBuilderCache.release(sb3));
                    c20234413zf.LLZZLLIL(new InsertParam<>(list, i2, true, list.size()));
                    if (c20234413zf.l == null) {
                        return true;
                    }
                    ABConfig.LIZ.getClass();
                    if (!((Boolean) ABConfig.LJJII.getValue()).booleanValue()) {
                        return true;
                    }
                    if (c20234413zf.l.l == 0) {
                        ALog.i("FeedRecommendFragment", "GoldHouseCache: set mLoadMoreLayout reset after goldenhouse insert when loading");
                        c20234413zf.l.LJIIIZ();
                        return true;
                    }
                    if (((Number) ABConfig.LJJIJIIJI.getValue()).intValue() != 1 || itemCount != i2) {
                        return true;
                    }
                    ALog.i("FeedRecommendFragment", "GoldHouseCache: set mLoadMoreLayout reset after goldenhouse insert last index");
                    c20234413zf.l.LJIIIZ();
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.fee21", "lamvcre6", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.catchException(e);
                    return true;
                }
            }
        });
        C1231970i3U c1231970i3U2 = this.v;
        boolean zLIZ2 = ViewPagerPopulateOptAB.LIZ("homepage_hot");
        VerticalViewPager verticalViewPager2 = c1231970i3U2.mViewPager;
        if (verticalViewPager2 != null) {
            verticalViewPager2.setEnablePrepopulate(zLIZ2);
        }
        this.v.addOnPageChangeListener(new C20192113sq(this));
        this.r.LJJ(this.v);
        ((FeedFetchPresenter) this.r).b = this.v;
        C1020630cYc c1020630cYc = new C1020630cYc(this);
        if (FirstFeedBindOptAB.LIZLLL && C1269800j2V.LIZIZ && C1269800j2V.LIZLLL) {
            C1269800j2V.LIZIZ = false;
            C1269800j2V.LIZJ = new C1020710cYk(c1020630cYc);
        }
        this.r.bindModel(c1020630cYc);
        this.r.LJJJJL(this.v);
        this.r.LJJJJLI(this.v);
        FeedFetchPresenter feedFetchPresenter = (FeedFetchPresenter) this.r;
        C1231970i3U c1231970i3U3 = this.v;
        feedFetchPresenter.c = c1231970i3U3;
        feedFetchPresenter.d = c1231970i3U3;
        if (LiveTabRecomCacheService.LJ() != null) {
            LiveTabRecomCacheService.LJ().LIZJ();
        }
        this.w = new C1022650cbs((FeedFetchPresenter) this.r);
        c1020630cYc.addNotifyListener(this);
        if (C1232200i3r.LIZ == null) {
            if (ABManager.getInstance().getIntValue(true, "feed_repeat_optimize", 31744, 0) > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            C1232200i3r.LIZ = Boolean.valueOf(z2);
        }
        Boolean bool = C1232200i3r.LIZ;
        Intrinsics.checkNotNull(bool, "null cannot be cast to non-null type kotlin.Boolean");
        if (bool.booleanValue()) {
            this.v.getAdapter().LJIIJ(new InterfaceC1673940tYL() { // from class: X.0iAX
                @Override // X.InterfaceC1673940tYL
                public final void notifyDataSetChanged() {
                    C20234413zf c20234413zf = this.LIZ;
                    QmiHandler.removeCallbacks2(c20234413zf.I, c20234413zf.Q);
                    if (this.LIZ.v.getAdapter() != null) {
                        C20234413zf c20234413zf2 = this.LIZ;
                        TransmitHandler transmitHandler = c20234413zf2.I;
                        RunnableC1236330iAW runnableC1236330iAW = c20234413zf2.Q;
                        List<Aweme> listVV = c20234413zf2.VV();
                        List<Aweme> items = this.LIZ.v.getAdapter().getItems();
                        int currentIndex = this.LIZ.v.getCurrentIndex();
                        int i = this.LIZ.v.f;
                        ((ArrayList) runnableC1236330iAW.c).clear();
                        if (listVV != null) {
                            ((ArrayList) runnableC1236330iAW.c).addAll(listVV);
                        }
                        ((ArrayList) runnableC1236330iAW.d).clear();
                        if (items != null) {
                            ((ArrayList) runnableC1236330iAW.d).addAll(items);
                        }
                        runnableC1236330iAW.e = currentIndex;
                        runnableC1236330iAW.f = i;
                        runnableC1236330iAW.g = null;
                        transmitHandler.postDelayed(runnableC1236330iAW, 500L);
                    }
                }
            });
        }
        String stringExtra = null;
        if (getActivity() instanceof IMainActivity) {
            C21626919dg c21626919dgLIZ = C0M4G.LIZ(getActivity());
            C1021910cag c1021910cag = c21626919dgLIZ.b;
            str = c1021910cag.LIZ;
            c1021910cag.LIZ = null;
            String str6 = c1021910cag.LIZIZ;
            c1021910cag.LIZIZ = null;
            str2 = c1021910cag.LIZLLL;
            c1021910cag.LIZLLL = null;
            str4 = c1021910cag.LJFF;
            c1021910cag.LJFF = null;
            str5 = c1021910cag.LJ;
            c1021910cag.LJ = null;
            C1231970i3U c1231970i3U4 = this.v;
            c1231970i3U4.f3105m = str;
            c1231970i3U4.n = str5;
            stateSensitiveLock = c21626919dgLIZ.c;
            C788280UpL.LIZ.getClass();
            if (StringUtilsKt.isNonNullOrEmpty(str)) {
                List<String> list = C788280UpL.LJFF;
                Intrinsics.checkNotNull(str);
                ((ArrayList) list).add(str);
            }
            if (StringUtilsKt.isNonNullOrEmpty(str6) && str6 != null) {
                str3 = str6;
                ((ArrayList) C788280UpL.LJFF).addAll(StringsKt__StringsKt.split$default((CharSequence) str6, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
            } else {
                str3 = str6;
            }
            mutableLiveData = c21626919dgLIZ.f4534m;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            stateSensitiveLock = null;
            mutableLiveData = null;
        }
        if (bundle != null && bundle.getBoolean("saveInstance_auto_refresh", false)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("saveInstance_auto_refresh", true);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.fee21", "ovcr", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            TerminalMonitor.monitorCommonLog("feed_auto_refresh", jSONObject);
        }
        SplashAdServices.LJFF().LJII(this);
        C1255200iex c1255200iex = C1255200iex.LIZ;
        FragmentActivity activity = getActivity();
        c1255200iex.getClass();
        C1255200iex.LIZ(activity, "recommend_fragment_pre_request");
        if (getActivity() != null && getActivity().getIntent() != null) {
            stringExtra = getActivity().getIntent().getStringExtra("ug_lh");
        }
        C773750UGs.LIZ = false;
        C1289380jY5.LJIIJJI(1, 0, "feed", "hot");
        C19353610gt.LIZJ("homepage_hot").LJIIZILJ();
        C1267060iy5.LIZIZ("start get feed data");
        FeedFetchPresenter feedFetchPresenter2 = (FeedFetchPresenter) this.r;
        LegouBizServiceDefault.LJJIJLIJ().LJIJI();
        C0UFE c0ufe = new C0UFE(stringExtra);
        C1022820cc9.LIZIZ("feed_cache_request_duration");
        ((C20208413vT) feedFetchPresenter2).LJJLI(3, new C1020510cYQ(str, str3, str2, str4, str5, stateSensitiveLock, mutableLiveData, c0ufe));
        xV();
        if (!C20150713mA.LIZIZ) {
            C20150713mA.LIZIZ = true;
            TeaAgent.addSessionHook(new InterfaceC21655219iF() { // from class: X.13m9
                @Override // X.InterfaceC21655219iF
                public final void LIZ(long j, String str7, JSONObject jSONObject2) {
                }

                @Override // X.InterfaceC21655219iF
                public void onLogSessionBatchEvent(long j, String str7, JSONObject jSONObject2) {
                }

                @Override // X.InterfaceC21655219iF
                public final void LIZIZ(long j) {
                    String currentSessionId = AppLog.getCurrentSessionId();
                    if (!AppMonitor.INSTANCE.isAppBackground() && C20150713mA.LIZ != 0 && SystemClock.uptimeMillis() - C20150713mA.LIZ >= 20000) {
                        C1289540jYL c1289540jYL = new C1289540jYL();
                        c1289540jYL.LIZIZ("0vv_session_id", currentSessionId);
                        JSONObject jSONObjectLIZJ = c1289540jYL.LIZJ();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ);
                        MobClick mobClickObtain = MobClick.obtain();
                        mobClickObtain.setEventName("0vv_hot_launch");
                        mobClickObtain.setLabelName("perf_monitor");
                        mobClickObtain.setJsonObject(jSONObjectLIZJ);
                        MobClickHelper.onEvent(mobClickObtain);
                        TrackerAttributionWrapper.LJ("0vv_hot_launch", "com.ss.android.ugc.aweme.feed.Feed0VVSessionMonitor", "com.ss.android.ugc.aweme.feed.Feed0VVSessionMonitor", "statHotLaunch", "(Ljava/lang/String;)V", ProfileManager.VERSION, jSONObjectLIZJ);
                    }
                }
            });
        }
        C20150713mA.LIZ = SystemClock.uptimeMillis();
        try {
            final InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ("homepage_hot");
            if (interfaceC20123613hnLIZJ.isValid()) {
                final ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.0cSl
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public final boolean onPreDraw() {
                        if (viewTreeObserver.isAlive()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this);
                        }
                        interfaceC20123613hnLIZJ.LIZLLL();
                        if (!this.c.getUserVisibleHint()) {
                            interfaceC20123613hnLIZJ.LIZJ(1, "is_preload");
                        }
                        OnPreDrawLancet.cancelCount = 0;
                        return true;
                    }
                });
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.ui.fee21", "obsfirdra", "java/lang/Exception", ProfileManager.VERSION);
            C19353610gt.LIZIZ("homepage_hot");
        }
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNullParameter(activity2, "activity");
        ((LiveData) ((FeedRefreshViewModel) ViewModelProviders.of(activity2).get(FeedRefreshViewModel.class)).b.getValue()).observe(this, new AObserverS270S0100000_40(this, 9));
        if (str == null && str3 == null && str2 == null) {
            z = false;
        } else {
            z = true;
        }
        FragmentActivity activity3 = getActivity();
        Intrinsics.checkNotNullParameter(activity3, "activity");
        ((LiveData) ((FeedRefreshViewModel) ViewModelProviders.of(activity3).get(FeedRefreshViewModel.class)).c.getValue()).observe(this, new androidx.lifecycle.Observer() { // from class: X.13zH
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                final C20234413zf c20234413zf = this.a;
                boolean z3 = z;
                Boolean bool2 = (Boolean) obj;
                int i = C20234413zf.Z;
                c20234413zf.getClass();
                if (bool2 != null && bool2.booleanValue() && c20234413zf.getActivity() != null && !z3 && !c20234413zf.v.e.booleanValue()) {
                    Keva keva = C777550UVi.LIZ;
                    if (keva.getBoolean("keva_has_insert_clean_guide_show_key", false) && C20232113zI.LIZ.getBoolean("keva_meet_storage_threshold_show_key", false)) {
                        FragmentActivity activity4 = c20234413zf.getActivity();
                        Intrinsics.checkNotNullParameter(activity4, "activity");
                        List<String> listLIZ = C3100011z.LIZ();
                        if (listLIZ != null) {
                            final String str7 = listLIZ.get(new Random().nextInt(listLIZ.size()));
                            if (!TextUtils.isEmpty(str7)) {
                                Task.callInBackground(new Callable() { // from class: X.0FWY
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        BatchDetailList batchDetailListQueryBatchAweme = null;
                                        try {
                                            String str8 = "[" + str7 + ']';
                                            DetailFeedManager.LIZ.getClass();
                                            batchDetailListQueryBatchAweme = DetailFeedManager.LIZ().queryBatchAweme(str8, null, null, null);
                                            return batchDetailListQueryBatchAweme;
                                        } catch (Exception e3) {
                                            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.ui.HotSearchInsertToFeed$checkCleanGuideVideo$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                                            return batchDetailListQueryBatchAweme;
                                        }
                                    }
                                }).continueWithTask(new Continuation() { // from class: X.0hu3
                                    public final /* synthetic */ boolean b = true;
                                    public final /* synthetic */ boolean c = false;

                                    @Override // bolts.Continuation
                                    public final Object then(Task task) {
                                        BatchDetailList batchDetailList;
                                        InterfaceC1226140hu5 interfaceC1226140hu5 = c20234413zf;
                                        if (task != null) {
                                            batchDetailList = (BatchDetailList) task.getResult();
                                        } else {
                                            batchDetailList = null;
                                        }
                                        ((C20234413zf) interfaceC1226140hu5).aW(batchDetailList, this.b, this.c);
                                        return task;
                                    }
                                }, Task.UI_THREAD_EXECUTOR);
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("if_insert", 1);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("space_clean_video_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.FeedRecommendFragment", "com.ss.android.ugc.aweme.feed.ui.FeedRecommendFragment", "lambda$onViewCreated$10", "(ZLjava/lang/Boolean;)V", "0");
                                keva.storeBoolean("keva_has_insert_clean_guide_show_key", false);
                                FeedSwipeRefreshLayout feedSwipeRefreshLayout = c20234413zf.o;
                                if (feedSwipeRefreshLayout != null) {
                                    feedSwipeRefreshLayout.setOnRefreshListener(null);
                                    c20234413zf.o.setRefreshing(true);
                                }
                            }
                        }
                    }
                }
            }
        });
        if (this.H == null) {
            this.H = new C1235000i8N(getActivity(), this.n);
        }
        NoNetDetectHelper.LIZJ.set(true);
        FeedNetworkStateManager feedNetworkStateManager = FeedNetworkStateManager.LIZ;
        ARunnableS363S0100000_27 aRunnableS363S0100000_27 = new ARunnableS363S0100000_27(this, 48);
        feedNetworkStateManager.getClass();
        if (C1155400g3z.LIZ()) {
            C1155380g3x c1155380g3x = FeedNetworkStateManager.LIZJ;
            if (c1155380g3x != null) {
                c1155380g3x.c = aRunnableS363S0100000_27;
            } else {
                FeedNetworkStateManager.LIZLLL = new WeakReference<>(aRunnableS363S0100000_27);
            }
        }
        if (SmartClientExperiment.isOpenRecommendFeedLoadMoreAI()) {
            RecommendFeedAIHelper recommendFeedAIHelper = RecommendFeedAIHelper.LIZ;
            InterfaceC19897412mP interfaceC19897412mP = new InterfaceC19897412mP() { // from class: X.1406
            };
            recommendFeedAIHelper.getClass();
            RecommendFeedAIHelper.LJIIIZ = interfaceC19897412mP;
        }
        DeviceidManager deviceidManager = DeviceidManager.INSTANCE;
        if (TextUtils.isEmpty(deviceidManager.tryGetDeviceId())) {
            this.v.s = true;
            this.S = deviceidManager.getRemoteRegisterInfoChangedOb().filter(new io.reactivex.functions.Predicate() { // from class: X.0cbv
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    int i = C20234413zf.Z;
                    return !TextUtils.isEmpty(DeviceidManager.INSTANCE.tryGetDeviceId());
                }
            }).take(1L).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40(this, 48), new AConsumerS185S0000000_27(5));
        }
        this.E = new C20234113zc(this);
        if (this.F == null) {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C0UOU c0uou = C0UOO.LIZ;
            C0UOU c0uou2 = (C0UOU) settingsManager.getValueSafely("recommend_feed_negative_feedback_config", C0UOU.class, c0uou);
            if (c0uou2 != null) {
                c0uou = c0uou2;
            }
            final C20234113zc c20234113zc = this.E;
            Objects.requireNonNull(c20234113zc);
            this.F = new FeedNegativeFeedbackChecker(c0uou, new BiConsumer() { // from class: X.14KM
                /* JADX WARN: Removed duplicated region for block: B:15:0x00bf  */
                @Override // io.reactivex.functions.BiConsumer
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void accept(java.lang.Object r31, java.lang.Object r32) {
                    /*
                        Method dump skipped, instructions count: 276
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C14KM.accept(java.lang.Object, java.lang.Object):void");
                }
            });
        }
        C20234113zc c20234113zc2 = this.E;
        c20234113zc2.getClass();
        if (!EventBusWrapper.isRegistered(c20234113zc2)) {
            EventBusWrapper.register(c20234113zc2);
        }
        if (!AccountProxyService.userService().isLogin()) {
            AccountProxyService.userService().addUserChangeListener(c20234113zc2);
        }
        if (ABManager.getInstance().getIntValue(true, "remove_locate_feed_exp", 31744, 0) <= 0) {
            boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-recommend_feed_monitor_location_district_change", "");
            try {
                SimpleLocationHelper.Companion.getINSTANCE().registeNotificationListener(TokenCert.Companion.with("bpea-recommend_feed_monitor_location_district_change"), c20234113zc2);
            } finally {
                if (zTransmitTokenInfo) {
                    BPEATransmit.restore();
                }
            }
        }
        C2248551Css.LIZIZ.LIZIZ(this);
        OV("onViewCreated");
        AwemePaasTargetUtilsKt.call(new AObjectS120S0000000_27(7));
        this.o.setInterceptPredicate(new InterfaceC1313910kBe() { // from class: X.01hn
            @Override // X.InterfaceC1313910kBe
            public final boolean enableIntercept() {
                boolean z3;
                Lazy lazy = HpDisablePullRefreshListExp.LIZ;
                C446701hm c446701hm = (C446701hm) HpDisablePullRefreshListExp.LIZ.getValue();
                if (c446701hm != null && c446701hm.LIZ()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                return !z3;
            }
        });
        AccountService.LIZLLL().addLoginOrLogoutListener(C20235913zu.a);
    }

    @Override // X.C140Z, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View view;
        C1259950imc c1259950imc = C997103oM.LIZ;
        if (c1259950imc.LJ) {
            c1259950imc.LIZLLL("feed_recommend_fragment_create_view_duration", false);
        }
        CommercializeCrashDataManagerService.INSTANCE.registerPage("feed", new AbstractC21379218ep() { // from class: X.18en
            @Override // com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataRecorder
            public final void LIZ(int i, Object obj) {
                long jLongValue;
                String logExtra;
                Object objCreateFailure;
                long jValueOf;
                AwemeSplashInfo splashInfo;
                Long creativeId;
                if (obj == null || !(obj instanceof Aweme) || i != 1) {
                    return;
                }
                Aweme aweme = (Aweme) obj;
                if (C193I.LJFF(aweme)) {
                    C21379118eo c21379118eo = this.LIZIZ;
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
                        jLongValue = creativeId.longValue();
                    } else {
                        jLongValue = -1;
                    }
                    c21379118eo.LIZIZ = jLongValue;
                    C21379118eo c21379118eo2 = this.LIZIZ;
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ2 != null) {
                        logExtra = awemeRawAdLIZIZ2.getLogExtra();
                    } else {
                        logExtra = null;
                    }
                    c21379118eo2.LIZJ = logExtra;
                    C21379118eo c21379118eo3 = this.LIZIZ;
                    c21379118eo3.LIZLLL = true;
                    try {
                        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ((Aweme) obj);
                        if (awemeRawAdLIZIZ3 != null && (splashInfo = awemeRawAdLIZIZ3.getSplashInfo()) != null) {
                            jValueOf = Long.valueOf(splashInfo.splashCreateId);
                        } else {
                            jValueOf = -1L;
                        }
                        c21379118eo3.LJ = jValueOf;
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.cr.rec1.awe72", "rec", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                        this.LIZIZ.LJ = -1L;
                    }
                    Result.m1865boximpl(objCreateFailure);
                    return;
                }
                this.LIZIZ.LIZLLL = false;
            }
        });
        PV("onCreateView");
        if (NPreCreateAB.LIZ()) {
            view = ((AbsGlobalNitaView) Nita.INSTANCE.getNitaView("FeedFragmentNitaView")).getReuseViewWithActvity(C3196015r.LIZ(), (Activity) getContext(), true);
        } else {
            System.currentTimeMillis();
            view = ((X2CBaseInflate) Lego.INSTANCE.getInflate(X2CFragmentFeed.class)).getView(getContext(), C3196015r.LIZ());
        }
        OV("onCreateView");
        if (c1259950imc.LJ) {
            c1259950imc.LJI("feed_recommend_fragment_create_view_duration", false);
        }
        return view;
    }

    public final void aW(BatchDetailList batchDetailList, boolean z, boolean z2) {
        if (batchDetailList != null && batchDetailList.getItems() != null) {
            C1231970i3U c1231970i3U = this.v;
            List<Aweme> items = batchDetailList.getItems();
            int curIndex = c1231970i3U.getCurIndex();
            if (!z && items.size() <= 1) {
                if (items.size() == 1) {
                    if (StringUtils.equal(c1231970i3U.getCurrentAwemeId(), items.get(0).getAid())) {
                        items.clear();
                    } else {
                        String aid = items.get(0).getAid();
                        ArrayList arrayList = new ArrayList(c1231970i3U.getAdapter().getItems());
                        int size = arrayList.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                if (StringUtils.equal(((Aweme) arrayList.get(i)).getAid(), aid)) {
                                    Aweme aweme = (Aweme) arrayList.get(i);
                                    if (i != -1 && aweme != null) {
                                        c1231970i3U.deleteAwemeAtPosNew(i, aweme);
                                    }
                                } else {
                                    i++;
                                }
                            } else {
                                i = -1;
                                break;
                            }
                        }
                        if (z2 && (i == -1 || i > curIndex)) {
                            curIndex++;
                        }
                    }
                }
            } else {
                C788280UpL.LIZ.getClass();
                if (ABManager.getInstance().getBooleanValue(true, "enable_feed_duplicate_filter", 31744, false)) {
                    items = C788280UpL.LIZ(batchDetailList.getItems());
                    if (items != null) {
                    }
                } else if (items != null) {
                    int size2 = items.size();
                    List<Aweme> items2 = c1231970i3U.getAdapter().getItems();
                    for (int i2 = size2 - 1; i2 >= 0; i2--) {
                        int i3 = 0;
                        while (true) {
                            if (i3 > curIndex + 2) {
                                break;
                            }
                            if (i3 < items2.size() && items.get(i2).getAid().equals(items2.get(i3).getAid())) {
                                items.remove(i2);
                                break;
                            }
                            i3++;
                        }
                    }
                }
            }
            if (items.size() > 0) {
                C1259460ilp.LIZJ(0, batchDetailList.getRequestId(), items);
                c1231970i3U.insertItemList(items, curIndex);
                c1231970i3U.setCurrentItem(curIndex, true);
            }
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.o;
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setRefreshing(false);
            this.o.setOnRefreshListener(this.z);
        }
    }

    @Override // X.InterfaceC1972907hM
    public final ReplaceResult replaceItems(List<? extends Aweme> list, int i, int i2, InterfaceC999670c0o interfaceC999670c0o) {
        Object obj = (AbstractC1022640cbr) this.r.getModel();
        if (obj instanceof InterfaceC1972907hM) {
            return ((InterfaceC1972907hM) obj).replaceItems(list, i, i2, interfaceC999670c0o);
        }
        interfaceC999670c0o.LIZ(null, "unsupported");
        return null;
    }

    @Override // X.InterfaceC20168913p6
    public final void lM(final String str, final int i, final int i2, final Map map) {
        if (ABManager.getInstance().getIntValue(true, "partial_refresh_send_request_on_main", 31744, 0) > 0) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0cbu
                @Override // java.lang.Runnable
                public final void run() {
                    C20234413zf c20234413zf = this.a;
                    int i3 = i;
                    int i4 = i2;
                    String str2 = str;
                    Map map2 = map;
                    int i5 = C20234413zf.Z;
                    C1022660cbt.LIZ((FeedFetchPresenter) c20234413zf.r, i3, i4, str2, map2);
                }
            });
        } else {
            C1022660cbt.LIZ((FeedFetchPresenter) this.r, i, i2, str, map);
        }
    }
}
