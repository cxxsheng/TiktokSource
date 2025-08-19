package Y;

import X.C01O6;
import X.C1020003s3;
import X.C1022510cbe;
import X.C1028103tM;
import X.C1033403uD;
import X.C2203901B7h;
import X.C537801wT;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.closefriends.CloseFriendUserChangeListener;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsRelationManager;
import com.ss.android.ugc.aweme.closefriends.MACloseFriendsComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.quick.presenter.ClickDescFeedLayerMaskNickNameAndBlankPresenter;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.hotspot.xtab.cache.produce.HotSpotChannelCacheComponent;
import com.ss.android.ugc.aweme.hotspot.xtab.cache.produce.RecommendChannelCacheComponent;
import com.ss.android.ugc.aweme.hotspot.xtab.cache.repository.HotSpotChannelDiskCache;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.requestcombine.request.CombinedSocialCountRequest;
import com.ss.android.ugc.campaign.api.coin.alienation.IAlienationStateManager;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.alienation.core.business.BusinessStateManager;
import com.ss.android.ugc.campaign.coin.alienation.first_cycle.FirstCycleVideoExperienceBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.first_cycle.FirstCycleVideoExperienceUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.new_pendant_style.NewPendantStyleUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.new_pendant_style.NewPendantUIBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.unlogin_count_down.UnLoginCountDownBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.unlogin_count_down.UnLoginCountDownUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.upward_stroke.UpwardStrokeBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchVideoExperienceBusinessOwner;
import com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchVideoExperienceUIHandler;
import com.ss.android.ugc.campaign.coin.manager.CoinRemoteServer;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS17S2000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class ACallableS389S0100000_1 implements Callable {
    public final int $t;
    public Object l0;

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
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return call$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return call$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return call$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return call$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return call$39(this);
            case 40:
                return call$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return call$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return call$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return call$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return this.l0;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return call$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return call$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return call$47(this);
            default:
                return null;
        }
    }

    public static final Object call$13(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        ((Function0) aCallableS389S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$17(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        ((Function0) aCallableS389S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$18(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        ((Function0) aCallableS389S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$19(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        ((Function0) aCallableS389S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$20(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        ((Function0) aCallableS389S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$21(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        ((Function0) aCallableS389S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$22(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        ((Function0) aCallableS389S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$23(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        ((Function0) aCallableS389S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$24(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        ((Function0) aCallableS389S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$25(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        ((Function0) aCallableS389S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$27(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        ((Function0) aCallableS389S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$29(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        FirstCycleVideoExperienceBusinessOwner firstCycleVideoExperienceBusinessOwner = (FirstCycleVideoExperienceBusinessOwner) aCallableS389S0100000_1.l0;
        firstCycleVideoExperienceBusinessOwner.getClass();
        C1028103tM.LIZIZ(firstCycleVideoExperienceBusinessOwner);
        return Unit.INSTANCE;
    }

    public static final Object call$30(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        FirstCycleVideoExperienceBusinessOwner firstCycleVideoExperienceBusinessOwner = ((FirstCycleVideoExperienceUIHandler) aCallableS389S0100000_1.l0).LIZ;
        firstCycleVideoExperienceBusinessOwner.getClass();
        C1028103tM.LIZIZ(firstCycleVideoExperienceBusinessOwner);
        return Unit.INSTANCE;
    }

    public static final Object call$31(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        NewPendantUIBusinessOwner newPendantUIBusinessOwner = ((NewPendantStyleUIHandler) aCallableS389S0100000_1.l0).LIZ;
        newPendantUIBusinessOwner.getClass();
        C1028103tM.LIZIZ(newPendantUIBusinessOwner);
        return Unit.INSTANCE;
    }

    public static final Object call$32(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        UnLoginCountDownBusinessOwner unLoginCountDownBusinessOwner = ((UnLoginCountDownUIHandler) aCallableS389S0100000_1.l0).LIZ;
        unLoginCountDownBusinessOwner.getClass();
        C1028103tM.LIZIZ(unLoginCountDownBusinessOwner);
        return Unit.INSTANCE;
    }

    public static final Object call$33(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        UnLoginCountDownBusinessOwner unLoginCountDownBusinessOwner = ((UnLoginCountDownUIHandler) aCallableS389S0100000_1.l0).LIZ;
        unLoginCountDownBusinessOwner.getClass();
        C1028103tM.LIZIZ(unLoginCountDownBusinessOwner);
        return Unit.INSTANCE;
    }

    public static final Object call$34(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        UnLoginCountDownBusinessOwner unLoginCountDownBusinessOwner = ((UnLoginCountDownUIHandler) aCallableS389S0100000_1.l0).LIZ;
        unLoginCountDownBusinessOwner.getClass();
        C1028103tM.LIZIZ(unLoginCountDownBusinessOwner);
        return Unit.INSTANCE;
    }

    public static final Object call$36(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        WatchVideoExperienceBusinessOwner watchVideoExperienceBusinessOwner = ((WatchVideoExperienceUIHandler) aCallableS389S0100000_1.l0).LIZ;
        watchVideoExperienceBusinessOwner.getClass();
        C1028103tM.LIZIZ(watchVideoExperienceBusinessOwner);
        return Unit.INSTANCE;
    }

    public static final Object call$37(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        WatchVideoExperienceBusinessOwner watchVideoExperienceBusinessOwner = ((WatchVideoExperienceUIHandler) aCallableS389S0100000_1.l0).LIZ;
        watchVideoExperienceBusinessOwner.getClass();
        C1028103tM.LIZIZ(watchVideoExperienceBusinessOwner);
        return Unit.INSTANCE;
    }

    public static final Object call$38(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        WatchVideoExperienceBusinessOwner watchVideoExperienceBusinessOwner = ((WatchVideoExperienceUIHandler) aCallableS389S0100000_1.l0).LIZ;
        watchVideoExperienceBusinessOwner.getClass();
        C1028103tM.LIZIZ(watchVideoExperienceBusinessOwner);
        return Unit.INSTANCE;
    }

    public static final Object call$39(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        WatchVideoExperienceBusinessOwner watchVideoExperienceBusinessOwner = (WatchVideoExperienceBusinessOwner) aCallableS389S0100000_1.l0;
        watchVideoExperienceBusinessOwner.getClass();
        C1028103tM.LIZIZ(watchVideoExperienceBusinessOwner);
        return Unit.INSTANCE;
    }

    public static final Object call$40(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        ((Function0) aCallableS389S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        ((Function0) aCallableS389S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        ((Function0) aCallableS389S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        ((Function0) aCallableS389S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        ((Function0) aCallableS389S0100000_1.l0).invoke();
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        ALog.d("C2FeedMonitor", (String) ((Function0) aCallableS389S0100000_1.l0).invoke());
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        ((MACloseFriendsComponent) aCallableS389S0100000_1.l0).getClass();
        if (!CloseFriendsRelationManager.LIZ) {
            AccountProxyService.userService().addUserChangeListener(new CloseFriendUserChangeListener());
            CloseFriendsRelationManager.LIZ = true;
        }
        return Unit.INSTANCE;
    }

    public static final Object call$35(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        CampaignLogger.INSTANCE.i("UpwardStrokeBusinessOwner", "tryRequestReplace by isOwnerNow deal");
        UpwardStrokeBusinessOwner upwardStrokeBusinessOwner = (UpwardStrokeBusinessOwner) aCallableS389S0100000_1.l0;
        upwardStrokeBusinessOwner.getClass();
        C1028103tM.LIZIZ(upwardStrokeBusinessOwner);
        return Unit.INSTANCE;
    }

    public static final Object call$42(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        BusinessStateManager businessStateManager;
        IAlienationStateManager iAlienationStateManagerLIZ = BusinessStateManager.LIZ();
        if (!(iAlienationStateManagerLIZ instanceof BusinessStateManager) || (businessStateManager = (BusinessStateManager) iAlienationStateManagerLIZ) == null) {
            return null;
        }
        C1033403uD c1033403uD = (C1033403uD) aCallableS389S0100000_1.l0;
        Intrinsics.checkNotNull(c1033403uD);
        businessStateManager.LJ(c1033403uD, 0);
        return Unit.INSTANCE;
    }

    public static final Object call$43(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        BusinessStateManager businessStateManager;
        IAlienationStateManager iAlienationStateManagerLIZ = BusinessStateManager.LIZ();
        if (!(iAlienationStateManagerLIZ instanceof BusinessStateManager) || (businessStateManager = (BusinessStateManager) iAlienationStateManagerLIZ) == null) {
            return null;
        }
        businessStateManager.LJ((C1033403uD) aCallableS389S0100000_1.l0, 0);
        return Unit.INSTANCE;
    }

    public static final Object call$45(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_search", ((EventMapBuilder) aCallableS389S0100000_1.l0).builder(), "com.ss.android.ugc.aweme.search.input.SearchInputPageInfoViewModel", "com.ss.android.ugc.aweme.search.input.SearchInputPageInfoViewModel$mobShowSearch$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$47(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind->group dmSessionSugst->");
        sb.append(aCallableS389S0100000_1.l0);
        CrashlyticsWrapper.log(4, "DmHelper", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.ss.android.ugc.aweme.hotspot.xtab.cache.repository.HotSpotChannelDiskCache] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    public static final Object call$0(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        ?? EmptyList;
        List list = (List) aCallableS389S0100000_1.l0;
        if (list != null) {
            EmptyList = new ArrayList();
            for (Object obj : list) {
                if (C1022510cbe.LIZIZ((Aweme) obj)) {
                    EmptyList.add(obj);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        HotSpotChannelDiskCache.LIZ.LIZLLL(1, EmptyList);
        return Unit.INSTANCE;
    }

    public static final Object call$10(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("request_method", (Integer) aCallableS389S0100000_1.l0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_fetch_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.presenter.handler.monitor.FeedFetchMonitorManager", "com.ss.android.ugc.aweme.feed.presenter.handler.monitor.FeedFetchMonitorManager$RequestHandler$handle$2", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$12(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        List<Aweme> listV3 = ((RecommendChannelCacheComponent) aCallableS389S0100000_1.l0).a.feedDataContext().v3();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listV3) {
            if (C1022510cbe.LIZIZ((Aweme) obj)) {
                arrayList.add(obj);
            }
        }
        HotSpotChannelDiskCache.LIZ.LIZLLL(2, arrayList);
        return Unit.INSTANCE;
    }

    public static final Object call$15(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        try {
            ((RecyclerView.Adapter) aCallableS389S0100000_1.l0).notifyDataSetChanged();
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.c2.co.WrapStaggeredGridLayoutManager$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(((RecyclerView.Adapter) aCallableS389S0100000_1.l0).getClass().getName(), e);
            return null;
        }
    }

    public static final Object call$16(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        ((CombinedSocialCountRequest) aCallableS389S0100000_1.l0).getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("source", 1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("social_count_request", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.requestcombine.request.CombinedSocialCountRequest", "com.ss.android.ugc.aweme.requestcombine.request.CombinedSocialCountRequest", "logRequest", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$26(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        try {
            ((RecyclerView.Adapter) aCallableS389S0100000_1.l0).notifyDataSetChanged();
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.WrapLinearLayoutManager$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(((RecyclerView.Adapter) aCallableS389S0100000_1.l0).getClass().getName(), e);
            return null;
        }
    }

    public static final Object call$4(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        try {
            ((RecyclerView.Adapter) aCallableS389S0100000_1.l0).notifyDataSetChanged();
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.col1.LocalWrapLinearLayoutManager$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(((RecyclerView.Adapter) aCallableS389S0100000_1.l0).getClass().getName(), e);
            return null;
        }
    }

    public static final Object call$46(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        String effectId;
        Effect effect = (Effect) aCallableS389S0100000_1.l0;
        try {
            JSONObject jSONObject = new JSONObject();
            if (effect != null) {
                effectId = effect.getEffectId();
            } else {
                effectId = null;
            }
            jSONObject.put("effect_id", effectId);
            TerminalMonitor.monitorStatusRate("tc_fetch_effect", -1, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.tc.mon.TCMonitorHelper$monitorDownloadEffectStart$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static final Object call$1(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        ALog.d("AwemeCard", "getCardByType return AwemeCard, custom_card_cache_count :" + ((C2203901B7h) aCallableS389S0100000_1.l0).LIZLLL.size() + ", default_card_cache_count : " + ((C2203901B7h) aCallableS389S0100000_1.l0).LIZJ.size());
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("custom_card_cache_count", ((C2203901B7h) aCallableS389S0100000_1.l0).LIZLLL.size());
        eventMapBuilderNewBuilder.appendParam("default_card_cache_count", ((C2203901B7h) aCallableS389S0100000_1.l0).LIZJ.size());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("aweme_card_bind", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2CardManager", "com.ss.android.ugc.aweme.o.c2feed.core.presenter.C2CardManager$getCardByType$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$11(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        HotSpotChannelDiskCache hotSpotChannelDiskCache = HotSpotChannelDiskCache.LIZ;
        List<Aweme> listV3 = ((HotSpotChannelCacheComponent) aCallableS389S0100000_1.l0).a.feedDataContext().v3();
        HotSpotChannelCacheComponent hotSpotChannelCacheComponent = (HotSpotChannelCacheComponent) aCallableS389S0100000_1.l0;
        ArrayList arrayList = new ArrayList();
        for (Object obj : listV3) {
            if (!CollectionsKt___CollectionsKt.contains(hotSpotChannelCacheComponent.k, ((Aweme) obj).getAid())) {
                arrayList.add(obj);
            }
        }
        hotSpotChannelDiskCache.LIZLLL(0, arrayList);
        return Unit.INSTANCE;
    }

    public static final Object call$14(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        boolean zBooleanValue;
        ALog.d("AwemeCard", "aweme_card_click, aweme_type: " + ((Aweme) aCallableS389S0100000_1.l0).getAwemeType() + ", playable: " + ((Aweme) aCallableS389S0100000_1.l0).getOtherParam("C2_PLAYABLE"));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("aweme_type", ((Aweme) aCallableS389S0100000_1.l0).getAwemeType());
        Boolean bool = (Boolean) ((Aweme) aCallableS389S0100000_1.l0).getOtherParam("C2_PLAYABLE");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        eventMapBuilderNewBuilder.appendParam("playable", Boolean.valueOf(zBooleanValue));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("aweme_card_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AwemeCard", "com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AwemeCard$onClick$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$41(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        String str;
        Map<String, String> mapLIZJ = C537801wT.LIZJ(((CoinPendantConf) aCallableS389S0100000_1.l0).getExtra());
        String str2 = "";
        if (mapLIZJ == null || (str = (String) ((LinkedHashMap) mapLIZJ).get("guide_name")) == null) {
            str = "";
        }
        String triggerType = ((CoinPendantConf) aCallableS389S0100000_1.l0).getTriggerType();
        if (triggerType != null) {
            str2 = triggerType;
        }
        if (!C1020003s3.LIZIZ(str)) {
            CoinRemoteServer.ICoinApi iCoinApi = CoinRemoteServer.LIZ;
            Observable<C01O6> observableObserveOn = CoinRemoteServer.LIZ.notifyPendantGuideShow(str, str2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            observableObserveOn.subscribe(new AConsumerS89S0100000_1(new ALambdaS17S2000000_1(str, str2, 0), 40), new AConsumerS89S0100000_1(new ALambdaS17S2000000_1(str, str2, 1), 40));
        }
        return Unit.INSTANCE;
    }

    public static final Object call$8(ACallableS389S0100000_1 aCallableS389S0100000_1) {
        String aid;
        String uid;
        String curUserId;
        User author;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        ClickDescFeedLayerMaskNickNameAndBlankPresenter clickDescFeedLayerMaskNickNameAndBlankPresenter = (ClickDescFeedLayerMaskNickNameAndBlankPresenter) aCallableS389S0100000_1.l0;
        String eventType = clickDescFeedLayerMaskNickNameAndBlankPresenter.LJJIZ().getEventType();
        String str = "";
        if (eventType == null) {
            eventType = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        Aweme aweme = clickDescFeedLayerMaskNickNameAndBlankPresenter.LJJIZ().getAweme();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_toast_name");
        Aweme aweme2 = clickDescFeedLayerMaskNickNameAndBlankPresenter.LJJIZ().getAweme();
        if (aweme2 == null || (author = aweme2.getAuthor()) == null || (uid = author.getUid()) == null) {
            uid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null && (curUserId = iAccountUserServiceUserService.getCurUserId()) != null) {
            str = curUserId;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_personal_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.quick.presenter.ClickDescFeedLayerMaskNickNameAndBlankPresenter", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermask.quick.presenter.ClickDescFeedLayerMaskNickNameAndBlankPresenter$clickEvent$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$28(Y.ACallableS389S0100000_1 r8) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS389S0100000_1.call$28(Y.ACallableS389S0100000_1):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS389S0100000_1(Object obj, Object obj2) {
        this.$t = obj2;
        this.l0 = obj;
    }
}
