package Y;

import O.O;
import X.C0IJF;
import X.C1000400c1z;
import X.C1000950c2s;
import X.C1006000cB1;
import X.C1019130cWC;
import X.C1019150cWE;
import X.C1023210ccm;
import X.C1023550cdK;
import X.C1532150pre;
import X.C19353610gt;
import X.C2208331BOi;
import X.C635702Tg;
import X.C970430bFe;
import X.C971320bH5;
import X.C983070ba2;
import X.C983510bak;
import X.C984160bbn;
import X.C988500bin;
import X.InterfaceC1148090fsC;
import X.InterfaceC970420bFd;
import X.InterfaceC973680bKt;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieImageAsset;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.locallife.aweme.groupon.api.ISubPagePreProcess;
import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.MsgUploadManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbyOpenSubPageHandler;
import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2LocateComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.basicmodule.selectcity.SelectNearbyActivity;
import com.ss.android.ugc.aweme.basicmodule.selectcity.backup.CityListCache;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.module.shopcard.FeedShopCardPresenter;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils.gecko.GeckoResourceLoader;
import com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedDoubleHomepageRefreshGuideComponent;
import com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedLongPressHomepageRefreshComponent;
import com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedRecommendRefreshGuideComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.launch.MARelationComponent;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.preload.refactor.FamiliarFeedStashType;
import com.ss.android.ugc.aweme.feed.statistics.FeedDrawStatistics;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleFrequencyBean;
import com.ss.android.ugc.aweme.homepage.tab.util.GsonUtil;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class ACallableS410S0100000_23 implements Callable {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object call$18(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        return ((Function0) aCallableS410S0100000_23.l0).invoke();
    }

    public static final /* synthetic */ Object call$29(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        return ((Function0) aCallableS410S0100000_23.l0).invoke();
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            case 16:
                return call$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return call$17(this);
            case 18:
                return call$18(this);
            case 19:
                return call$19(this);
            case 20:
                return call$20(this);
            case 21:
                return call$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return call$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return call$23(this);
            case 24:
                return call$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return call$25(this);
            case 26:
                return call$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return call$27(this);
            case 28:
                return call$28(this);
            case 29:
                return call$29(this);
            case 30:
                return call$30(this);
            case 31:
                return call$31(this);
            case 32:
                return call$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return call$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return call$34(this);
            default:
                return null;
        }
    }

    public static final Object call$23(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        ((C1019130cWC) aCallableS410S0100000_23.l0).LIZ.LIZIZ();
        return Unit.INSTANCE;
    }

    public static final Object call$24(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        return CityListCache.getCacheNode(((SelectNearbyActivity) aCallableS410S0100000_23.l0).p);
    }

    public static final Object call$25(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        ((C1019150cWE) aCallableS410S0100000_23.l0).LIZ.LIZIZ();
        return Unit.INSTANCE;
    }

    public static final Object call$26(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        ((C1019150cWE) aCallableS410S0100000_23.l0).LIZ.LIZ();
        return Unit.INSTANCE;
    }

    public static final Object call$30(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        ((C988500bin) aCallableS410S0100000_23.l0).g.LJIIIIZZ();
        return Unit.INSTANCE;
    }

    public static final Object call$31(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        C1000950c2s.LIZJ((NearbyPageType) aCallableS410S0100000_23.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$32(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        ((Runnable) aCallableS410S0100000_23.l0).run();
        return null;
    }

    public static final Object call$1(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        SimpleLocationHelper.Companion.getINSTANCE().tryToLocate(C1000400c1z.LIZJ, ((NearbyC2LocateComponent) aCallableS410S0100000_23.l0).p);
        return Unit.INSTANCE;
    }

    public static final Object call$16(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        C19353610gt.LIZJ("homepage_familiar").LJFF();
        FeedDrawStatistics feedDrawStatistics = FeedDrawStatistics.LIZ;
        FeedDrawStatistics.LJIIIZ();
        return C1023550cdK.LIZLLL((FamiliarFeedStashType) aCallableS410S0100000_23.l0);
    }

    public static final Object call$17(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        GsonUtil gsonUtil = GsonUtil.LIZ;
        List list = (List) aCallableS410S0100000_23.l0;
        gsonUtil.getClass();
        C2208331BOi.LIZ.storeStringJustDisk("tab_stay_time_list", GsonUtil.LIZIZ(list));
        return Unit.INSTANCE;
    }

    public static final Object call$27(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        C635702Tg.LIZ(C983510bak.LIZ(((InterfaceC973680bKt) aCallableS410S0100000_23.l0).getFragment()).a, new Pair(Boolean.FALSE, null));
        return Unit.INSTANCE;
    }

    public static final Object call$28(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        return C0IJF.LJIIL().LIZLLL(((C1006000cB1) aCallableS410S0100000_23.l0).getContext(), "nearby_aweme", FeedItemList.class);
    }

    public static final Object call$34(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        C19353610gt.LIZJ("homepage_familiar").LJFF();
        FeedDrawStatistics feedDrawStatistics = FeedDrawStatistics.LIZ;
        FeedDrawStatistics.LJIIIZ();
        return C1023550cdK.LIZLLL((FamiliarFeedStashType) aCallableS410S0100000_23.l0);
    }

    public static final Object call$6(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        MsgUploadManager.LIZ.LIZIZ(AppContextManager.INSTANCE.getApplicationContext(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(((C984160bbn) aCallableS410S0100000_23.l0).LIZ));
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        List<ISubPagePreProcess> listLIZIZ = ((NearbyOpenSubPageHandler) aCallableS410S0100000_23.l0).LIZIZ();
        if (listLIZIZ != null) {
            NearbyOpenSubPageHandler nearbyOpenSubPageHandler = (NearbyOpenSubPageHandler) aCallableS410S0100000_23.l0;
            for (ISubPagePreProcess iSubPagePreProcess : listLIZIZ) {
                if (iSubPagePreProcess.isMatch(nearbyOpenSubPageHandler.LIZIZ, nearbyOpenSubPageHandler.LIZ.getSubPageURL())) {
                    iSubPagePreProcess.LIZ(nearbyOpenSubPageHandler.LIZIZ, nearbyOpenSubPageHandler.LIZ);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$10(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", ((FeedDoubleHomepageRefreshGuideComponent) aCallableS410S0100000_23.l0).getEventType());
        eventMapBuilderNewBuilder.appendParam("guide_type", "double_click_icon");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_hot_guide_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedDoubleHomepageRefreshGuideComponent", "com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedDoubleHomepageRefreshGuideComponent$onClickEvent$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$11(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", ((FeedLongPressHomepageRefreshComponent) aCallableS410S0100000_23.l0).getEventType());
        eventMapBuilderNewBuilder.appendParam("guide_type", "press_button_icon");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_hot_guide_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedLongPressHomepageRefreshComponent", "com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedLongPressHomepageRefreshComponent$onClickEvent$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$12(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        String strCurrentShowTab;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        FeedRecommendRefreshGuideComponent feedRecommendRefreshGuideComponent = (FeedRecommendRefreshGuideComponent) aCallableS410S0100000_23.l0;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null || (strCurrentShowTab = topTabAbility.currentShowTab(true)) == null) {
            strCurrentShowTab = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", strCurrentShowTab);
        feedRecommendRefreshGuideComponent.getClass();
        eventMapBuilderNewBuilder.appendParam("guide_type", "click_hot_tab");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_hot_guide_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedRecommendRefreshGuideComponent", "com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedRecommendRefreshGuideComponent$onClickEvent$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$13(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        ((MARelationComponent) aCallableS410S0100000_23.l0).getClass();
        AFLambdaS321S0000000_23 callback = AFLambdaS321S0000000_23.get$arr$(427);
        Intrinsics.checkNotNullParameter(callback, "callback");
        AtomicBoolean atomicBoolean = C971320bH5.a;
        if (!atomicBoolean.get()) {
            atomicBoolean.set(true);
            callback.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$14(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        ApmAgent.monitorEvent("feed_error", ((C1023210ccm) aCallableS410S0100000_23.l0).LIZIZ(), null, null);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_error", ((C1023210ccm) aCallableS410S0100000_23.l0).LIZ(), "com.ss.android.ugc.aweme.feed.presenter.FeedMonitorEntry", "com.ss.android.ugc.aweme.feed.presenter.FeedMonitorEntry$monitorFeedError$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$15(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        ApmAgent.monitorEvent("feed_hasmore", ((C1023210ccm) aCallableS410S0100000_23.l0).LIZIZ(), null, null);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_hasmore", ((C1023210ccm) aCallableS410S0100000_23.l0).LIZ(), "com.ss.android.ugc.aweme.feed.presenter.FeedMonitorEntry", "com.ss.android.ugc.aweme.feed.presenter.FeedMonitorEntry$monitorFeedHasMore$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$19(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        try {
            ((InterfaceC970420bFd) aCallableS410S0100000_23.l0).LIZ(false, null, -1, null);
            return Unit.INSTANCE;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.rib.ECSearchFeelGoodUtils$getFeelGood$1$onError$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resultCallBackError: ");
            sb.append(e);
            StringBuilderCache.release(sb);
            return 0;
        }
    }

    public static final Object call$2(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("adcode", ((NearbyCities.CityBean) aCallableS410S0100000_23.l0).getAdCode());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("get_adcode", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.basic.component.MPFPoiSameCityComponent", "com.ss.android.ugc.aweme.basic.component.MPFPoiSameCityComponent$onPoiSameCityActiveRequestSuccess$1", "call", "()Ljava/lang/Object;", "0");
        return null;
    }

    public static final Object call$20(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        try {
            ((InterfaceC970420bFd) aCallableS410S0100000_23.l0).LIZ(false, null, -1, null);
            return Unit.INSTANCE;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.rib.ECSearchFeelGoodUtils$getFeelGood$1$onSuccess$1$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resultCallBackError: ");
            sb.append(e);
            StringBuilderCache.release(sb);
            return 0;
        }
    }

    public static final Object call$21(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        try {
            InterfaceC970420bFd interfaceC970420bFd = (InterfaceC970420bFd) aCallableS410S0100000_23.l0;
            Boolean bool = Boolean.FALSE;
            interfaceC970420bFd.LIZ(false, null, -1, new C970430bFe(bool, null, -1, null, bool));
            return Unit.INSTANCE;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ut.SearchFeelGoodUtils$getFeelGood$1$onError$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resultCallBackError: ");
            sb.append(e);
            StringBuilderCache.release(sb);
            return 0;
        }
    }

    public static final Object call$22(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        try {
            InterfaceC970420bFd interfaceC970420bFd = (InterfaceC970420bFd) aCallableS410S0100000_23.l0;
            Boolean bool = Boolean.FALSE;
            interfaceC970420bFd.LIZ(false, null, -1, new C970430bFe(bool, null, -1, null, bool));
            return Unit.INSTANCE;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ut.SearchFeelGoodUtils$getFeelGood$1$onSuccess$1$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resultCallBackError: ");
            sb.append(e);
            StringBuilderCache.release(sb);
            return 0;
        }
    }

    public static final Object call$4(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        String strLIZ;
        GeckoClient geckoClientFromRegister;
        if (!((GeckoResourceLoader) aCallableS410S0100000_23.l0).LIZJ() && (geckoClientFromRegister = GeckoClientManager.INSTANCE.getGeckoClientFromRegister((strLIZ = C1532150pre.LJ.LIZ()))) != null) {
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            arrayList.add(new CheckRequestBodyModel.TargetChannel(((GeckoResourceLoader) aCallableS410S0100000_23.l0).LIZ));
            map.put(strLIZ, arrayList);
            geckoClientFromRegister.checkUpdateMulti((String) null, map);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", ((com.ss.android.ugc.aweme.c2recommend.component.feed.FeedDoubleHomepageRefreshGuideComponent) aCallableS410S0100000_23.l0).getEventType());
        eventMapBuilderNewBuilder.appendParam("guide_type", "double_click_icon");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_hot_guide_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2recommend.component.feed.FeedDoubleHomepageRefreshGuideComponent", "com.ss.android.ugc.aweme.c2recommend.component.feed.FeedDoubleHomepageRefreshGuideComponent$onClickEvent$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$8(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", ((com.ss.android.ugc.aweme.c2recommend.component.feed.FeedLongPressHomepageRefreshComponent) aCallableS410S0100000_23.l0).getEventType());
        eventMapBuilderNewBuilder.appendParam("guide_type", "press_button_icon");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_hot_guide_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2recommend.component.feed.FeedLongPressHomepageRefreshComponent", "com.ss.android.ugc.aweme.c2recommend.component.feed.FeedLongPressHomepageRefreshComponent$onClickEvent$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        String strCurrentShowTab;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        com.ss.android.ugc.aweme.c2recommend.component.feed.FeedRecommendRefreshGuideComponent feedRecommendRefreshGuideComponent = (com.ss.android.ugc.aweme.c2recommend.component.feed.FeedRecommendRefreshGuideComponent) aCallableS410S0100000_23.l0;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null || (strCurrentShowTab = topTabAbility.currentShowTab(true)) == null) {
            strCurrentShowTab = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", strCurrentShowTab);
        feedRecommendRefreshGuideComponent.getClass();
        eventMapBuilderNewBuilder.appendParam("guide_type", "click_hot_tab");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_hot_guide_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2recommend.component.feed.FeedRecommendRefreshGuideComponent", "com.ss.android.ugc.aweme.c2recommend.component.feed.FeedRecommendRefreshGuideComponent$onClickEvent$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        for (NearbyGeneralBubbleFrequencyBean nearbyGeneralBubbleFrequencyBean : (List) aCallableS410S0100000_23.l0) {
            String freqKey = nearbyGeneralBubbleFrequencyBean.getFreqKey();
            if (freqKey != null && freqKey.length() != 0) {
                Object obj = C983070ba2.LIZ;
                String freqKey2 = nearbyGeneralBubbleFrequencyBean.getFreqKey();
                if (freqKey2 != null) {
                    synchronized (C983070ba2.LIZIZ) {
                        Map mapLIZLLL = C983070ba2.LIZLLL();
                        if (mapLIZLLL != null && mapLIZLLL.containsKey(freqKey2)) {
                            NearbyGeneralBubbleFrequencyBean nearbyGeneralBubbleFrequencyBean2 = (NearbyGeneralBubbleFrequencyBean) mapLIZLLL.get(freqKey2);
                            if (nearbyGeneralBubbleFrequencyBean2 != null) {
                                if (nearbyGeneralBubbleFrequencyBean2.getFreqTimeY() != nearbyGeneralBubbleFrequencyBean.getFreqTimeY() || nearbyGeneralBubbleFrequencyBean2.getFreqCountX() != nearbyGeneralBubbleFrequencyBean.getFreqCountX()) {
                                    C983070ba2.LIZIZ(nearbyGeneralBubbleFrequencyBean);
                                }
                            }
                        }
                    }
                }
                C983070ba2.LIZIZ(nearbyGeneralBubbleFrequencyBean);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS410S0100000_23 aCallableS410S0100000_23) {
        final LottieComposition value;
        final LottieComposition value2;
        ((FeedShopCardPresenter) aCallableS410S0100000_23.l0).v = false;
        ((FeedShopCardPresenter) aCallableS410S0100000_23.l0).u = false;
        FeedShopCardPresenter feedShopCardPresenter = (FeedShopCardPresenter) aCallableS410S0100000_23.l0;
        feedShopCardPresenter.z.LJIIIZ(feedShopCardPresenter.f, "/shopcard_bg.png", true, R.drawable.__res_0x7f084a00, null);
        FeedShopCardPresenter feedShopCardPresenter2 = (FeedShopCardPresenter) aCallableS410S0100000_23.l0;
        feedShopCardPresenter2.z.LJIIIIZZ(feedShopCardPresenter2.l, "/nearby_feed_shop_card_main_poi_bg.png", true, 480, R.drawable.__res_0x7f084a03);
        FeedShopCardPresenter feedShopCardPresenter3 = (FeedShopCardPresenter) aCallableS410S0100000_23.l0;
        String strLJIIJ = feedShopCardPresenter3.z.LJIIJ("/card_bg/data.json", null, feedShopCardPresenter3.getQContext().context(), null);
        FeedShopCardPresenter feedShopCardPresenter4 = (FeedShopCardPresenter) aCallableS410S0100000_23.l0;
        GeckoResourceLoader geckoResourceLoader = feedShopCardPresenter4.z;
        Context context = feedShopCardPresenter4.getQContext().context();
        final FeedShopCardPresenter feedShopCardPresenter5 = (FeedShopCardPresenter) aCallableS410S0100000_23.l0;
        String strLJIIJ2 = geckoResourceLoader.LJIIJ("/loc_lottie.json", "/nearby_loc_back_up.png", context, new InterfaceC1148090fsC() { // from class: X.0cJH
            @Override // X.InterfaceC1148090fsC
            public final void onFail() {
            }

            @Override // X.InterfaceC1148090fsC
            public final void onSuccess(Bitmap bitmap) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                LottieAnimationView lottieAnimationView = feedShopCardPresenter5.i;
                if (lottieAnimationView != null) {
                    lottieAnimationView.setImageBitmap(bitmap);
                }
            }
        });
        if (strLJIIJ2 != null && (value2 = LottieCompositionFactory.fromJsonInputStreamSync(new FileInputStream(strLJIIJ2), null).getValue()) != null) {
            final FeedShopCardPresenter feedShopCardPresenter6 = (FeedShopCardPresenter) aCallableS410S0100000_23.l0;
            MainThreadExecutor.INSTANCE.LIZ(0L, new Runnable() { // from class: X.0cJC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LottieAnimationView lottieAnimationView;
                    LottieAnimationView lottieAnimationView2 = feedShopCardPresenter6.i;
                    if (lottieAnimationView2 != null) {
                        lottieAnimationView2.setComposition(value2);
                    }
                    final FeedShopCardPresenter feedShopCardPresenter7 = feedShopCardPresenter6;
                    LottieAnimationView lottieAnimationView3 = feedShopCardPresenter7.i;
                    if (lottieAnimationView3 != null) {
                        lottieAnimationView3.setImageAssetDelegate(new ImageAssetDelegate() { // from class: X.0fho
                            @Override // com.airbnb.lottie.ImageAssetDelegate
                            public final Bitmap fetchBitmap(LottieImageAsset lottieImageAsset) {
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inScaled = true;
                                options.inDensity = feedShopCardPresenter7.getQContext().context().getResources().getDisplayMetrics().densityDpi;
                                try {
                                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(feedShopCardPresenter7.z.LJFF(O.C("/images/", File.separator, lottieImageAsset.getFileName())), options);
                                } catch (FileNotFoundException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.mod.sho23.FeedShopCardPresenter$initResource$1$1$1$1", "fetbit", "java/io/FileNotFoundException", ProfileManager.VERSION);
                                    return null;
                                }
                            }
                        });
                    }
                    LottieAnimationView lottieAnimationView4 = feedShopCardPresenter6.i;
                    if (lottieAnimationView4 != null) {
                        lottieAnimationView4.useHardwareAcceleration(true);
                    }
                    feedShopCardPresenter6.u = true;
                    if (feedShopCardPresenter6.w && feedShopCardPresenter6.r && feedShopCardPresenter6.u && (lottieAnimationView = feedShopCardPresenter6.i) != null) {
                        lottieAnimationView.playAnimation();
                    }
                }
            });
        }
        if (strLJIIJ != null && (value = LottieCompositionFactory.fromJsonInputStreamSync(new FileInputStream(strLJIIJ), null).getValue()) != null) {
            final FeedShopCardPresenter feedShopCardPresenter7 = (FeedShopCardPresenter) aCallableS410S0100000_23.l0;
            MainThreadExecutor.INSTANCE.LIZ(0L, new Runnable() { // from class: X.0cJB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LottieAnimationView lottieAnimationView = feedShopCardPresenter7.g;
                    if (lottieAnimationView != null) {
                        lottieAnimationView.setComposition(value);
                    }
                    final FeedShopCardPresenter feedShopCardPresenter8 = feedShopCardPresenter7;
                    LottieAnimationView lottieAnimationView2 = feedShopCardPresenter8.g;
                    if (lottieAnimationView2 != null) {
                        lottieAnimationView2.setImageAssetDelegate(new ImageAssetDelegate() { // from class: X.0fhp
                            @Override // com.airbnb.lottie.ImageAssetDelegate
                            public final Bitmap fetchBitmap(LottieImageAsset lottieImageAsset) {
                                BitmapFactory.Options options = new BitmapFactory.Options();
                                options.inScaled = true;
                                options.inDensity = feedShopCardPresenter8.getQContext().context().getResources().getDisplayMetrics().densityDpi;
                                try {
                                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(feedShopCardPresenter8.z.LJFF(O.C("/card_bg/images/", File.separator, lottieImageAsset.getFileName())), options);
                                } catch (FileNotFoundException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.mod.sho23.FeedShopCardPresenter$initResource$1$2$1$1", "fetbit", "java/io/FileNotFoundException", ProfileManager.VERSION);
                                    return null;
                                }
                            }
                        });
                    }
                    LottieAnimationView lottieAnimationView3 = feedShopCardPresenter7.g;
                    if (lottieAnimationView3 != null) {
                        lottieAnimationView3.setProgress(0.0f);
                    }
                    feedShopCardPresenter7.v = true;
                    LottieAnimationView lottieAnimationView4 = feedShopCardPresenter7.g;
                    if (lottieAnimationView4 != null) {
                        lottieAnimationView4.setRepeatCount(-1);
                    }
                    LottieAnimationView lottieAnimationView5 = feedShopCardPresenter7.g;
                    if (lottieAnimationView5 != null) {
                        lottieAnimationView5.useHardwareAcceleration(true);
                    }
                    if (feedShopCardPresenter7.w && feedShopCardPresenter7.v) {
                        feedShopCardPresenter7.Y();
                        if (!feedShopCardPresenter7.s) {
                            feedShopCardPresenter7.X();
                        }
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0079 A[PHI: r12
      0x0079: PHI (r12v9 java.lang.String) = (r12v0 java.lang.String), (r12v10 java.lang.String) binds: [B:15:0x0077, B:13:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007d A[PHI: r12
      0x007d: PHI (r12v8 java.lang.String) = (r12v0 java.lang.String), (r12v9 java.lang.String) binds: [B:15:0x0077, B:17:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0080 A[PHI: r12 r13
      0x0080: PHI (r12v1 java.lang.String) = (r12v8 java.lang.String), (r12v9 java.lang.String) binds: [B:19:0x007e, B:17:0x007b] A[DONT_GENERATE, DONT_INLINE]
      0x0080: PHI (r13v0 java.lang.String) = (r13v7 java.lang.String), (r13v8 java.lang.String) binds: [B:19:0x007e, B:17:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0084 A[PHI: r12 r13
      0x0084: PHI (r12v7 java.lang.String) = (r12v1 java.lang.String), (r12v8 java.lang.String) binds: [B:21:0x0082, B:19:0x007e] A[DONT_GENERATE, DONT_INLINE]
      0x0084: PHI (r13v6 java.lang.String) = (r13v0 java.lang.String), (r13v7 java.lang.String) binds: [B:21:0x0082, B:19:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0087 A[PHI: r12 r13 r14
      0x0087: PHI (r12v6 java.lang.String) = (r12v1 java.lang.String), (r12v7 java.lang.String) binds: [B:21:0x0082, B:23:0x0085] A[DONT_GENERATE, DONT_INLINE]
      0x0087: PHI (r13v5 java.lang.String) = (r13v0 java.lang.String), (r13v6 java.lang.String) binds: [B:21:0x0082, B:23:0x0085] A[DONT_GENERATE, DONT_INLINE]
      0x0087: PHI (r14v4 java.lang.String) = (r14v0 java.lang.String), (r14v5 java.lang.String) binds: [B:21:0x0082, B:23:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008b A[PHI: r12 r13 r14
      0x008b: PHI (r12v2 java.lang.String) = (r12v6 java.lang.String), (r12v7 java.lang.String) binds: [B:25:0x0089, B:23:0x0085] A[DONT_GENERATE, DONT_INLINE]
      0x008b: PHI (r13v1 java.lang.String) = (r13v5 java.lang.String), (r13v6 java.lang.String) binds: [B:25:0x0089, B:23:0x0085] A[DONT_GENERATE, DONT_INLINE]
      0x008b: PHI (r14v1 java.lang.String) = (r14v4 java.lang.String), (r14v5 java.lang.String) binds: [B:25:0x0089, B:23:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$33(Y.ACallableS410S0100000_23 r15) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS410S0100000_23.call$33(Y.ACallableS410S0100000_23):java.lang.Object");
    }

    public ACallableS410S0100000_23(Function0 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public ACallableS410S0100000_23(NearbyPageType nearbyPageType, int i) {
        this.$t = i;
        this.l0 = nearbyPageType;
    }

    public ACallableS410S0100000_23(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
