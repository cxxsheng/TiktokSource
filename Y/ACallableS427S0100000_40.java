package Y;

import X.AbstractC19909312oK;
import X.AbstractC202437142u;
import X.AnonymousClass0178;
import X.C08D0;
import X.C0G0D;
import X.C135E;
import X.C13F2;
import X.C13G9;
import X.C1530330poi;
import X.C1561810qdU;
import X.C19893112li;
import X.C19965612xP;
import X.C19966312xW;
import X.C19969412y1;
import X.C199926134f;
import X.C20060713Uk;
import X.C20187213s3;
import X.C20201113uI;
import X.C20213713wK;
import X.C20224713y6;
import X.C20224913y8;
import X.C202377140m;
import X.C3153014a;
import X.C968190bC2;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dolphin_api.rerank.model.BaseRankModel;
import com.bytedance.frameworks.baselib.network.http.storeregion.StoreRegionManager;
import com.bytedance.ies.hunter.cache.HunterCachePool;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.hunter.service.IHunterPreActiveService;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ttnet.TTNetInit;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.RecentFeedRecorderService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.anchor.framework.FeedAnchorFrameworkPresenter;
import com.ss.android.ugc.aweme.feed.anchor.framework.constant.AnchorSchemaType;
import com.ss.android.ugc.aweme.feed.anchor.framework.exp.FeedAnchorDetailHunterPreloadEnable;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.OfflineModeCacheVideoManager;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflinePlayedCheckManager;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.comment.OfflineCommentKeva;
import com.ss.android.ugc.aweme.feed.helper.SafetyControlManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.util.FollowQualityMonitorReporter;
import com.ss.android.ugc.aweme.follow.preload.FollowColdStartOptManager;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.tetris.component.MAFollowFeedAidCacheAdvanceCheckComponent;
import com.ss.android.ugc.aweme.listen.v2.presenter.control.list.localadd.LocalAddPlayingListCacheManager;
import com.ss.android.ugc.aweme.miniapp_api.api.MicroAppApi;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.LandingPageMiniAppInfo;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppRecordUpdateResponse;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity.MiniAppLandingPageActivity;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.h0;
import com.ss.android.ugc.aweme.miniapp_impl.mount.api.MountApi;
import com.ss.android.ugc.aweme.ml.bytebench.SmartByteBenchServiceImpl;
import com.ss.android.ugc.aweme.ml.feature.track.DeviceInfoTrackerImpl;
import com.ss.android.ugc.aweme.net.CronetDepeendAdapter;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.UserService_extension;
import com.ss.android.ugc.aweme.power.util.BatteryLifeCycle;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.android.ugc.aweme.xiaoyi.DonationFrequencyLimitControllerImpl;
import com.ss.android.ugc.aweme.xiaoyi.experiment.TimeRandom;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.ugc.aweme.AnchorAction;
import com.ss.ugc.aweme.AnchorDetailPageInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.schedulers.Schedulers;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TimerTask;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class ACallableS427S0100000_40 implements Callable {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object call$32(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        return ((Function0) aCallableS427S0100000_40.l0).invoke();
    }

    public static final Object call$46(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        return BatteryLifeCycle.lambda$onActivityResumed$0((Activity) aCallableS427S0100000_40.l0);
    }

    public static final Object call$47(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        return BatteryLifeCycle.lambda$onActivityPaused$1((Activity) aCallableS427S0100000_40.l0);
    }

    public static final /* synthetic */ Object call$6(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        return ((Function0) aCallableS427S0100000_40.l0).invoke();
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
                return call$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return call$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return call$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return call$47(this);
            case 48:
                return call$48(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        ((AbstractC19909312oK) aCallableS427S0100000_40.l0).LJFF();
        return Unit.INSTANCE;
    }

    public static final Object call$13(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        return MicroAppApi.reportMiniAppHomepageSideBar((JsonObject) aCallableS427S0100000_40.l0);
    }

    public static final Object call$14(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        return MicroAppApi.getLandingPageMiniAppList(0, 15, 1002, ((MiniAppLandingPageActivity) aCallableS427S0100000_40.l0).F);
    }

    public static final Object call$16(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        return MicroAppApi.getLandingPageMiniAppList(0, 15, 1001, ((MiniAppLandingPageActivity) aCallableS427S0100000_40.l0).F);
    }

    public static final Object call$17(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        return MicroAppApi.getLandingPageBannerList(((MiniAppLandingPageActivity) aCallableS427S0100000_40.l0).F);
    }

    public static final Object call$18(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        return MicroAppApi.getMiniAppExpandModuleList(((MiniAppLandingPageActivity) aCallableS427S0100000_40.l0).F);
    }

    public static final Object call$20(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        return MicroAppApi.reportLandingPageCallBack((JsonObject) aCallableS427S0100000_40.l0);
    }

    public static final Object call$22(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        return MicroAppApi.getSearchHint(((h0) aCallableS427S0100000_40.l0).i);
    }

    public static final Object call$23(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        return MicroAppApi.getBannerModule(((h0) aCallableS427S0100000_40.l0).i);
    }

    public static final Object call$26(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        return MicroAppApi.getDiamondList(((h0) aCallableS427S0100000_40.l0).i);
    }

    public static final Object call$28(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        return MicroAppApi.getRankModule(((h0) aCallableS427S0100000_40.l0).i);
    }

    public static final Object call$31(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        CronetDepeendAdapter cronetDepeendAdapter = (CronetDepeendAdapter) aCallableS427S0100000_40.l0;
        CronetDepeendAdapter cronetDepeendAdapter2 = CronetDepeendAdapter.INSTANCE;
        cronetDepeendAdapter.LIZLLL();
        return null;
    }

    public static final Object call$36(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        ((C19969412y1) aCallableS427S0100000_40.l0).LJIILJJIL();
        return Unit.INSTANCE;
    }

    public static final Object call$37(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        ((C19966312xW) aCallableS427S0100000_40.l0).LJIILJJIL();
        return Unit.INSTANCE;
    }

    public static final Object call$38(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        ((C19965612xP) aCallableS427S0100000_40.l0).LJIILJJIL();
        return Unit.INSTANCE;
    }

    public static final Object call$40(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        ((Runnable) aCallableS427S0100000_40.l0).run();
        return null;
    }

    public static final Object call$42(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        ((AbstractC202437142u) aCallableS427S0100000_40.l0).l2();
        return Unit.INSTANCE;
    }

    public static final Object call$48(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        TTNetInit.setCronetDepend(((C20213713wK) aCallableS427S0100000_40.l0).LIZJ);
        StoreRegionManager.LJIILJJIL = true;
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        ((OfflineModeCacheVideoManager.CacheLoader) aCallableS427S0100000_40.l0).LJJIJLIJ();
        return Unit.INSTANCE;
    }

    public static final Object call$19(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        return MicroAppApi.getGuidancePopupInfo(((MiniAppLandingPageActivity) aCallableS427S0100000_40.l0).F, HomeSideBarServiceProxy.INSTANCE.isLeftSideBarPageInMain());
    }

    public static final Object call$21(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        return MicroAppApi.getLandingPageMiniAppList(0, 0, 15, 1001, ((h0) aCallableS427S0100000_40.l0).i, 2);
    }

    public static final Object call$24(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        return MicroAppApi.getLandingPageMiniAppList(0, 0, 15, 1002, ((h0) aCallableS427S0100000_40.l0).i, 2);
    }

    public static final Object call$27(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        return MicroAppApi.getGuidancePopupInfo(((h0) aCallableS427S0100000_40.l0).i, HomeSideBarServiceProxy.INSTANCE.isLeftSideBarPageInMain());
    }

    public static final Object call$39(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        C20060713Uk c20060713Uk = (C20060713Uk) aCallableS427S0100000_40.l0;
        c20060713Uk.getClass();
        c20060713Uk.LIZ = NetworkUtils.getNetworkType(AppContextManager.INSTANCE.getApplicationContext());
        return null;
    }

    public static final Object call$45(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        ((C19893112li) aCallableS427S0100000_40.l0).LIZ();
        ((C19893112li) aCallableS427S0100000_40.l0).LIZIZ();
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        if (C20187213s3.LJ != null || C20187213s3.LJI() != null) {
            C20187213s3.LIZLLL.schedule((TimerTask) aCallableS427S0100000_40.l0, 3600000L, 10800000L);
            C20187213s3.LJIIIIZZ = true;
        }
        return Unit.INSTANCE;
    }

    public static final Object call$8(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        if (C20187213s3.LJ != null || C20187213s3.LJI() != null) {
            C20187213s3.LIZJ.schedule((TimerTask) aCallableS427S0100000_40.l0, 5000L, 3600000L);
            C20187213s3.LJII = true;
        }
        return Unit.INSTANCE;
    }

    public static final Object call$11(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        final List listLIZ = C0G0D.LIZ(DetailFeedServiceImpl.LIZ().queryBatchAweme(CollectionsKt___CollectionsKt.joinToString$default((List) aCallableS427S0100000_40.l0, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, AFLambdaS398S0000000_40.get$arr$(79), 24, null), null, "", null).getItems());
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0lAo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<InterfaceC1351820lAn> list = LocalAddPlayingListCacheManager.LIZLLL;
                List<Aweme> list2 = listLIZ;
                Iterator<InterfaceC1351820lAn> it = list.iterator();
                while (it.hasNext()) {
                    it.next().ux0(list2);
                }
                ((ArrayList) LocalAddPlayingListCacheManager.LIZLLL).clear();
                LocalAddPlayingListCacheManager.LJ = false;
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object call$15(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        String strRelease;
        String str = ((MiniAppLandingPageActivity) aCallableS427S0100000_40.l0).H;
        if (str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{\"sub_micro_app_id\":\"");
            sb.append(((MiniAppLandingPageActivity) aCallableS427S0100000_40.l0).H);
            sb.append("\"}");
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        return MicroAppApi.getDeepRelationList(((MiniAppLandingPageActivity) aCallableS427S0100000_40.l0).F, strRelease);
    }

    public static final Object call$29(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        SmartByteBenchServiceImpl smartByteBenchServiceImpl = (SmartByteBenchServiceImpl) aCallableS427S0100000_40.l0;
        if (!smartByteBenchServiceImpl.d) {
            smartByteBenchServiceImpl.LIZJ();
            ((SmartByteBenchServiceImpl) aCallableS427S0100000_40.l0).d = true;
        } else if (!smartByteBenchServiceImpl.e && Random.Default.nextFloat() >= 0.6d) {
            ((SmartByteBenchServiceImpl) aCallableS427S0100000_40.l0).LIZIZ();
            ((SmartByteBenchServiceImpl) aCallableS427S0100000_40.l0).LIZJ();
            ((SmartByteBenchServiceImpl) aCallableS427S0100000_40.l0).e = true;
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        OfflinePlayedCheckManager.LIZ();
        if (AnonymousClass0178.LIZ() && !C20187213s3.LJIIIIZZ) {
            Task.callInBackground(new ACallableS427S0100000_40(new TransmitTimerTask() { // from class: X.13s4
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        OfflineModeCacheVideoManager.LIZ().LJIIIIZZ();
                    } finally {
                        StackCarrier.restore(this);
                    }
                }
            }, 7));
        }
        ((OfflineModeCacheVideoManager.CacheLoader) aCallableS427S0100000_40.l0).LJJIII = true;
        return Unit.INSTANCE;
    }

    public static final Object call$33(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        String queryParameter = ((Uri) aCallableS427S0100000_40.l0).getQueryParameter("fromXiaoyiCard");
        if (queryParameter != null && Intrinsics.areEqual(queryParameter, "true")) {
            DonationFrequencyLimitControllerImpl donationFrequencyLimitControllerImpl = DonationFrequencyLimitControllerImpl.LIZIZ;
            DonationFrequencyLimitControllerImpl.LJ().storeLong("card_show_last_time", System.currentTimeMillis());
        }
        return Unit.INSTANCE;
    }

    public static final Object call$44(ACallableS427S0100000_40 aCallableS427S0100000_40) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("page", ((C19893112li) aCallableS427S0100000_40.l0).LIZIZ);
        jSONObject.put("music_id", ((C19893112li) aCallableS427S0100000_40.l0).LIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("audio_play", jSONObject, "com.ss.android.ugc.aweme.player.etdata.music.MusicEventHelper", "com.ss.android.ugc.aweme.player.etdata.music.MusicEventHelper$AudioTracker$reportAudioStart$1$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        List list = (List) aCallableS427S0100000_40.l0;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                List<Aweme> adCandidatesList = ((Aweme) it.next()).getAdCandidatesList();
                if (adCandidatesList != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Aweme aweme : adCandidatesList) {
                        RecentFeedRecorderService recentFeedRecorderService = RecentFeedRecorderService.LIZ;
                        Intrinsics.checkNotNull(aweme);
                        BaseRankModel baseRankModelLJIILIIL = RecentFeedRecorderService.LJIILIIL(-1, aweme, -1);
                        if (baseRankModelLJIILIIL != null) {
                            arrayList.add(baseRankModelLJIILIIL);
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        C13F2 candidateManagerByScene = C13G9.LIZIZ.getCandidateManagerByScene("feed_v2");
                        if (candidateManagerByScene != null) {
                            candidateManagerByScene.LIZ(next);
                        }
                    }
                }
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$25(ACallableS427S0100000_40 aCallableS427S0100000_40) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        if (((h0) aCallableS427S0100000_40.l0).j.length() > 0) {
            jSONObject.put("sub_micro_app_id", ((h0) aCallableS427S0100000_40.l0).j);
        }
        if (((h0) aCallableS427S0100000_40.l0).l.length() > 0) {
            jSONObject.put("distribute_extra", ((h0) aCallableS427S0100000_40.l0).l);
        }
        int i2 = ((h0) aCallableS427S0100000_40.l0).i;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        if (C3153014a.LIZ()) {
            i = 3;
        } else {
            i = 2;
        }
        return MicroAppApi.getDeepRelationList(i2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, i);
    }

    public static final Object call$30(ACallableS427S0100000_40 aCallableS427S0100000_40) throws JSONException {
        DeviceInfoTrackerImpl deviceInfoTrackerImpl = (DeviceInfoTrackerImpl) aCallableS427S0100000_40.l0;
        deviceInfoTrackerImpl.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        deviceInfoTrackerImpl.f = jCurrentTimeMillis;
        C199926134f.LJIIL("last_leave_time", jCurrentTimeMillis);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Scene.SCENE_SERVICE, "device_info_tracker");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("last_enter_time", deviceInfoTrackerImpl.e);
        jSONObject2.put("last_leave_time", deviceInfoTrackerImpl.f);
        jSONObject2.put("device_info", deviceInfoTrackerImpl.l);
        jSONObject.put("device_info_predict", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ml_track_data_rpt", jSONObject, "com.ss.android.ugc.aweme.ml.feature.track.DeviceInfoTrackerImpl", "com.ss.android.ugc.aweme.ml.feature.track.DeviceInfoTrackerImpl", "reportDeviceInfoJson", "()V", "0");
        C199926134f.LJIIL("last_enter_time", 0L);
        C199926134f.LJIILIIL("last_device_info", "");
        if (!deviceInfoTrackerImpl.i.isEmpty()) {
            deviceInfoTrackerImpl.LIZIZ();
        }
        return 0;
    }

    public static final Object call$35(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        MiniAppRecordUpdateResponse miniAppRecordUpdateResponseUpdateMiniAppRecord = MicroAppApi.updateMiniAppRecord(((LandingPageMiniAppInfo) aCallableS427S0100000_40.l0).getAppId(), -1, ((LandingPageMiniAppInfo) aCallableS427S0100000_40.l0).getSchema());
        if (miniAppRecordUpdateResponseUpdateMiniAppRecord != null) {
            LandingPageMiniAppInfo landingPageMiniAppInfo = (LandingPageMiniAppInfo) aCallableS427S0100000_40.l0;
            if (miniAppRecordUpdateResponseUpdateMiniAppRecord.status_code == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove from recent success, appId = ");
                sb.append(landingPageMiniAppInfo.getAppId());
                BdpLogger.i("MiniAppMorePageActivity", StringBuilderCache.release(sb));
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        List<Aweme> items;
        FeedItemList feedItemListM841clone;
        if (AnonymousClass0178.LIZ()) {
            OfflineModeCacheVideoManager.CacheLoader cacheLoader = (OfflineModeCacheVideoManager.CacheLoader) aCallableS427S0100000_40.l0;
            cacheLoader.getClass();
            String string = ((Keva) OfflineCommentKeva.LIZIZ.getValue()).getString("offline_update_aids", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (string.length() > 0) {
                if (cacheLoader.LIZ == null) {
                    FeedItemList feedItemListLJI = C20187213s3.LJI();
                    if (feedItemListLJI != null) {
                        feedItemListM841clone = feedItemListLJI.m841clone();
                    } else {
                        feedItemListM841clone = null;
                    }
                    cacheLoader.LIZ = feedItemListM841clone;
                }
                FeedItemList feedItemList = cacheLoader.LIZ;
                if (feedItemList != null && (items = feedItemList.getItems()) != null) {
                    Iterator<T> it = items.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Aweme aweme = (Aweme) it.next();
                        String aid = aweme.getAid();
                        if (aid != null && aid.equals(Character.valueOf(string.charAt(0)))) {
                            Intrinsics.checkNotNull(aweme);
                            cacheLoader.LIZIZ(aweme, true);
                            break;
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$12(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        Object objCreateFailure;
        String uid;
        String secUid;
        try {
            MicroAppModel microAppModel = (MicroAppModel) aCallableS427S0100000_40.l0;
            try {
                IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                Intrinsics.checkNotNullExpressionValue(iAccountUserServiceUserService, "userService(...)");
                objCreateFailure = UserService_extension.getCurUser(iAccountUserServiceUserService, new OfgAppIdToken(ClientKey.MicroApp, microAppModel.getAppId()));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min.MiniAppPlatformServiceImpl$addMicroAppAnchor$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            User user = (User) objCreateFailure;
            MountApi mountApi = (MountApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://developer.toutiao.com").create(MountApi.class);
            String appId = ((MicroAppModel) aCallableS427S0100000_40.l0).getAppId();
            int appId2 = AppContextManager.INSTANCE.getAppId();
            String appTitle = ((MicroAppModel) aCallableS427S0100000_40.l0).getAppTitle();
            String description = ((MicroAppModel) aCallableS427S0100000_40.l0).getDescription();
            String appUrl = ((MicroAppModel) aCallableS427S0100000_40.l0).getAppUrl();
            JsonObject jsonObject = (JsonObject) JsonParseUtils.LIZJ(((MicroAppModel) aCallableS427S0100000_40.l0).getExtra(), JsonObject.class);
            if (user != null) {
                uid = user.getUid();
                secUid = user.getSecUid();
            } else {
                uid = null;
                secUid = null;
            }
            return mountApi.getShareMessage(new C968190bC2(appId, appId2, appTitle, description, appUrl, "anchor", jsonObject, uid, secUid)).get();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.min.MiniAppPlatformServiceImpl$addMicroAppAnchor$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object call$2(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        String string;
        AnchorAction anchorAction;
        AnchorAction anchorAction2;
        String str;
        JSONObject jSONObject;
        Object objCreateFailure;
        String str2;
        IHunterPreActiveService.LIZ.getClass();
        IHunterPreActiveService iHunterPreActiveService = C1561810qdU.LIZIZ;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct = ((FeedAnchorFrameworkPresenter) aCallableS427S0100000_40.l0).f;
        if (commonAnchorBasicInfoStruct != null) {
            string = Integer.valueOf(commonAnchorBasicInfoStruct.type).toString();
        } else {
            string = null;
        }
        iHunterPreActiveService.LIZ("feed_anchor_show", string, new ArrayList());
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2 = ((FeedAnchorFrameworkPresenter) aCallableS427S0100000_40.l0).f;
        if (commonAnchorBasicInfoStruct2 != null && (anchorAction = commonAnchorBasicInfoStruct2.action) != null && anchorAction.schemaType == AnchorSchemaType.DetailPageTemplate.getValue()) {
            FeedAnchorFrameworkPresenter feedAnchorFrameworkPresenter = (FeedAnchorFrameworkPresenter) aCallableS427S0100000_40.l0;
            if (feedAnchorFrameworkPresenter.i == null) {
                feedAnchorFrameworkPresenter.i = new C20224913y8();
            }
            FeedAnchorFrameworkPresenter feedAnchorFrameworkPresenter2 = (FeedAnchorFrameworkPresenter) aCallableS427S0100000_40.l0;
            final C20224913y8 c20224913y8 = feedAnchorFrameworkPresenter2.i;
            if (c20224913y8 != null) {
                CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct3 = feedAnchorFrameworkPresenter2.f;
                if (commonAnchorBasicInfoStruct3 != null && (anchorAction2 = commonAnchorBasicInfoStruct3.action) != null && (str = anchorAction2.schema) != null) {
                    AnchorDetailPageInfo anchorDetailPageInfo = anchorAction2.detailPageInfo;
                    if (anchorDetailPageInfo != null && (str2 = anchorDetailPageInfo.lynxInfo) != null) {
                        jSONObject = FormatExtensionKtKt.toJSONObject(str2);
                    } else {
                        jSONObject = null;
                    }
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("schema", str);
                        jSONObject2.put("lynx_info", jSONObject);
                        C1530330poi.LIZJ(str, jSONObject2);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.an.fra1.det41.hu.FeedAnchorDetailHunterPreloadUtil", "preloadLynxResource", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("HunterProxy preloadLynxResource failure ");
                        sb.append(thM1869exceptionOrNullimpl);
                        String msg = StringBuilderCache.release(sb);
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        C20224713y6.LIZ("FeedAnchorDetailPage", msg, null);
                    }
                }
                final Context context = feedAnchorFrameworkPresenter2.getQContext().context();
                final Aweme aweme = feedAnchorFrameworkPresenter2.g;
                final String eventType = feedAnchorFrameworkPresenter2.videoItemParams.getEventType();
                Intrinsics.checkNotNullParameter(context, "context");
                if (((FeedAnchorDetailHunterPreloadEnable.FeedAnchorDetailHunterPreloadConfig) FeedAnchorDetailHunterPreloadEnable.LIZJ.getValue()).getEnable()) {
                    Schedulers.io().scheduleDirect(new Runnable() { // from class: X.13y7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Object objCreateFailure2;
                            String str3;
                            CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct4;
                            AnchorAction anchorAction3;
                            C20224913y8 c20224913y82 = c20224913y8;
                            Context context2 = context;
                            Aweme aweme2 = aweme;
                            String str4 = eventType;
                            c20224913y82.getClass();
                            if (aweme2 != null) {
                                try {
                                    if (c20224913y82.LIZ == null) {
                                        c20224913y82.LIZ = new HunterCachePool(3, 3);
                                    }
                                    CommonAnchorStruct commonAnchorStruct = aweme2.commonAnchor;
                                    if (commonAnchorStruct == null || (commonAnchorBasicInfoStruct4 = commonAnchorStruct.basicInfo) == null || (anchorAction3 = commonAnchorBasicInfoStruct4.action) == null || (str3 = anchorAction3.schema) == null) {
                                        str3 = "";
                                    }
                                    Uri uri = Uri.parse(str3);
                                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                                    C1677610teG.LIZ(context2, uri, c20224913y82.LIZ, null, C1077790e2o.LIZ(aweme2, str4), 1, 40);
                                    objCreateFailure2 = Unit.INSTANCE;
                                    Result.m1866constructorimpl(objCreateFailure2);
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.an.fra1.det41.hu.FeedAnchorDetailHunterPreloadUtil", "preloadContainerInner", "java/lang/Throwable", ProfileManager.VERSION);
                                    objCreateFailure2 = ResultKt.createFailure(th2);
                                    Result.m1866constructorimpl(objCreateFailure2);
                                }
                                Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                                if (thM1869exceptionOrNullimpl2 != null) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("HunterProxy preloadContainerInner failure ");
                                    sb2.append(thM1869exceptionOrNullimpl2);
                                    String msg2 = StringBuilderCache.release(sb2);
                                    Intrinsics.checkNotNullParameter(msg2, "msg");
                                    C20224713y6.LIZ("FeedAnchorDetailPage", msg2, null);
                                }
                            }
                        }
                    }, 1000L, TimeUnit.MILLISECONDS);
                }
            }
        }
        return null;
    }

    public static final Object call$43(ACallableS427S0100000_40 aCallableS427S0100000_40) throws JSONException {
        float f;
        int iIntValue;
        C19893112li c19893112li = (C19893112li) aCallableS427S0100000_40.l0;
        if (!c19893112li.LJFF && c19893112li.LIZJ > 0) {
            c19893112li.LIZLLL += SystemClock.elapsedRealtime() - c19893112li.LIZJ;
        }
        C19893112li c19893112li2 = (C19893112li) aCallableS427S0100000_40.l0;
        Integer num = c19893112li2.LJ;
        if (num != null && (iIntValue = num.intValue()) > 0) {
            f = (c19893112li2.LIZLLL - 1.0f) / iIntValue;
        } else {
            f = 0.0f;
        }
        c19893112li2.LJI = f;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("page", ((C19893112li) aCallableS427S0100000_40.l0).LIZIZ);
        jSONObject.put("music_id", ((C19893112li) aCallableS427S0100000_40.l0).LIZ);
        jSONObject.put("duration", ((C19893112li) aCallableS427S0100000_40.l0).LIZLLL);
        jSONObject.put("duration_pct", Float.valueOf(((C19893112li) aCallableS427S0100000_40.l0).LJI));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("audio_finish", jSONObject, "com.ss.android.ugc.aweme.player.etdata.music.MusicEventHelper", "com.ss.android.ugc.aweme.player.etdata.music.MusicEventHelper$AudioTracker$reportAudioFinish$1$1", "call", "()V", "0");
        C19893112li c19893112li3 = (C19893112li) aCallableS427S0100000_40.l0;
        c19893112li3.getClass();
        c19893112li3.LIZJ = SystemClock.elapsedRealtime();
        c19893112li3.LIZLLL = 0L;
        c19893112li3.LJFF = false;
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS427S0100000_40 aCallableS427S0100000_40) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        FollowQualityMonitorReporter followQualityMonitorReporter = (FollowQualityMonitorReporter) aCallableS427S0100000_40.l0;
        long j = jCurrentTimeMillis - followQualityMonitorReporter.LIZIZ.LJIIIIZZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", followQualityMonitorReporter.LIZ);
        jSONObject.put("result", followQualityMonitorReporter.LIZIZ.LIZIZ);
        jSONObject.put(PushMessageHelper.ERROR_TYPE, followQualityMonitorReporter.LIZIZ.LIZJ.getCode());
        jSONObject.put("network_code", followQualityMonitorReporter.LIZIZ.LIZLLL);
        jSONObject.put("has_network", followQualityMonitorReporter.LIZIZ.LJ);
        jSONObject.put("aid", followQualityMonitorReporter.LIZIZ.LJFF);
        jSONObject.put("error_msg", followQualityMonitorReporter.LIZIZ.LJI);
        jSONObject.put("request_id", followQualityMonitorReporter.LIZIZ.LJII);
        jSONObject.put("duration", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_feed_success_rate_slo", jSONObject, "com.ss.android.ugc.aweme.feed.util.FollowQualityMonitorReporter", "com.ss.android.ugc.aweme.feed.util.FollowQualityMonitorReporter$report$1", "call", "()V", "0");
        FollowQualityMonitorReporter followQualityMonitorReporter2 = (FollowQualityMonitorReporter) aCallableS427S0100000_40.l0;
        followQualityMonitorReporter2.getClass();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("pull_type", followQualityMonitorReporter2.LIZ);
        jSONObject2.put("render_result", followQualityMonitorReporter2.LIZIZ.LIZIZ);
        jSONObject2.put(PushMessageHelper.ERROR_TYPE, followQualityMonitorReporter2.LIZIZ.LIZJ.getCode());
        jSONObject2.put("network_code", followQualityMonitorReporter2.LIZIZ.LIZLLL);
        jSONObject2.put("has_network", followQualityMonitorReporter2.LIZIZ.LJ);
        jSONObject2.put("duration", j);
        FollowQualityMonitorReporter followQualityMonitorReporter3 = (FollowQualityMonitorReporter) aCallableS427S0100000_40.l0;
        followQualityMonitorReporter3.getClass();
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("aid", followQualityMonitorReporter3.LIZIZ.LJFF);
        jSONObject3.put("error_msg", followQualityMonitorReporter3.LIZIZ.LJI);
        jSONObject3.put("request_id", followQualityMonitorReporter3.LIZIZ.LJII);
        ApmAgent.monitorEvent("follow_feed_success_rate_slo", jSONObject2, null, jSONObject3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.util.List] */
    public static final Object call$10(ACallableS427S0100000_40 aCallableS427S0100000_40) {
        Object obj;
        boolean z;
        Object objEmptyList;
        boolean z2;
        boolean z3;
        String awemeAuthorId;
        FollowColdStartOptManager.LIZ.getClass();
        long j = FollowColdStartOptManager.LJI().getLong(FollowColdStartOptManager.LIZJ(), 0L);
        if (j <= 0) {
            ((MAFollowFeedAidCacheAdvanceCheckComponent) aCallableS427S0100000_40.l0).getClass();
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (System.currentTimeMillis() - j > C202377140m.LJ * 1000) {
            ((MAFollowFeedAidCacheAdvanceCheckComponent) aCallableS427S0100000_40.l0).getClass();
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ((MAFollowFeedAidCacheAdvanceCheckComponent) aCallableS427S0100000_40.l0).getClass();
        try {
            if (!C202377140m.LJIIJJI) {
                z = true;
            } else {
                z = false;
            }
            List listLJII = FollowColdStartOptManager.LJII(z);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJII, 10));
            Iterator it = ((ArrayList) listLJII).iterator();
            while (it.hasNext()) {
                FollowColdStartOptManager.CacheItem cacheItem = (FollowColdStartOptManager.CacheItem) it.next();
                String aid = cacheItem.getAid();
                FollowFeed item = cacheItem.getItem();
                if (item == null || (awemeAuthorId = item.getAwemeAuthorId()) == null) {
                    awemeAuthorId = "";
                }
                arrayList.add(new C20201113uI(aid, 0, 0, 0, null, awemeAuthorId));
            }
            if (arrayList.isEmpty()) {
                objEmptyList = CollectionsKt__CollectionsKt.emptyList();
            } else {
                SafetyControlManager.LIZ.getClass();
                ArrayList<C08D0> arrayListLIZIZ = SafetyControlManager.LJ("homepage_follow_advance", arrayList).LIZIZ();
                if (arrayListLIZIZ != null) {
                    objEmptyList = new ArrayList();
                    Iterator<C08D0> it2 = arrayListLIZIZ.iterator();
                    while (it2.hasNext()) {
                        C08D0 next = it2.next();
                        C08D0 c08d0 = next;
                        if (c08d0.LIZJ().length() <= 0) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (!z2 || !c08d0.LIZIZ()) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (z3) {
                            objEmptyList.add(next);
                        }
                    }
                } else {
                    objEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
            }
            Result.m1866constructorimpl(objEmptyList);
            obj = objEmptyList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fo.tet.com3.maf1", "chcacit", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = null;
        }
        List listEmptyList = (List) obj2;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        MAFollowFeedAidCacheAdvanceCheckComponent mAFollowFeedAidCacheAdvanceCheckComponent = (MAFollowFeedAidCacheAdvanceCheckComponent) aCallableS427S0100000_40.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("校验结果：作品需召回：");
        sb.append(true ^ listEmptyList.isEmpty());
        StringBuilderCache.release(sb);
        mAFollowFeedAidCacheAdvanceCheckComponent.getClass();
        return listEmptyList;
    }

    public static final Object call$34(ACallableS427S0100000_40 aCallableS427S0100000_40) throws JSONException {
        if (C135E.LIZ() && !TextUtils.isEmpty(((Uri) aCallableS427S0100000_40.l0).toString())) {
            String queryParameter = ((Uri) aCallableS427S0100000_40.l0).getQueryParameter("content_type");
            String queryParameter2 = ((Uri) aCallableS427S0100000_40.l0).getQueryParameter("fromXiaoyiCard");
            String queryParameter3 = ((Uri) aCallableS427S0100000_40.l0).getQueryParameter("gids");
            if (queryParameter != null && queryParameter2 != null && queryParameter3 != null && C135E.LJII.contains(queryParameter) && Intrinsics.areEqual(queryParameter2, "true") && !Intrinsics.areEqual(queryParameter3, "")) {
                String strLJI = C199926134f.LJI("xiaoyi_click_info_store_key", "");
                if (!Intrinsics.areEqual(strLJI, "")) {
                    Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), strLJI, new TypeToken<List<Pair<? extends Long, ? extends String>>>() { // from class: X.01Rk
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    C135E.LIZIZ = (List) objFromJson;
                }
                if (((Boolean) TimeRandom.LJFF.getValue()).booleanValue() && Intrinsics.areEqual(queryParameter, "4")) {
                    Set<String> stringSet = Keva.getRepo("often_watch_donation").getStringSet("donation_video_id_set", new LinkedHashSet());
                    Intrinsics.checkNotNullExpressionValue(stringSet, "getStringSet(...)");
                    String str = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
                    String string = Keva.getRepo("often_watch_donation").getString("last_click_date", "");
                    if (!Intrinsics.areEqual(string, "") && !Intrinsics.areEqual(str, string)) {
                        stringSet.clear();
                    }
                    if (!stringSet.contains(queryParameter3)) {
                        stringSet.add(queryParameter3);
                        Keva.getRepo("often_watch_donation").storeStringSet("donation_video_id_set", stringSet);
                    }
                    Keva.getRepo("often_watch_donation").storeString("last_click_date", str);
                }
                if (!Intrinsics.areEqual(queryParameter3, C199926134f.LJI("xiaoyi_last_click_gids_store_key", ""))) {
                    C199926134f.LJIILIIL("xiaoyi_last_click_gids_store_key", queryParameter3);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C135E.LIZIZ.add(new Pair<>(Long.valueOf(jCurrentTimeMillis), queryParameter));
                    String json = GsonProtectorUtils.toJson(new Gson(), C135E.LIZIZ);
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                    C199926134f.LJIILIIL("xiaoyi_click_info_store_key", json);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("cardType", queryParameter);
                    jSONObject.put("fromCard", queryParameter2);
                    jSONObject.put("cardGids", queryParameter3);
                    jSONObject.put("timeStamp", jCurrentTimeMillis);
                    String json2 = GsonProtectorUtils.toJson(new Gson(), jSONObject);
                    Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
                    C199926134f.LJIILIIL("xiaoyi_click_report_store_key", json2);
                    C199926134f.LJIIIZ("xiaoyi_card_already_shown", true);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("clickCardInfoList:");
                    sb.append(C135E.LIZIZ);
                    sb.append(", reportClickInfo:");
                    sb.append(jSONObject);
                    StringBuilderCache.release(sb);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0274  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$41(Y.ACallableS427S0100000_40 r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 706
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS427S0100000_40.call$41(Y.ACallableS427S0100000_40):java.lang.Object");
    }

    public ACallableS427S0100000_40(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public ACallableS427S0100000_40(Function0 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }
}
