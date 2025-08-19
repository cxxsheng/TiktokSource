package Y;

import X.C0IQO;
import X.C1039703vE;
import X.C1102620egr;
import X.C1103180ehl;
import X.C1103920eix;
import X.C1105470elS;
import X.C1107650eoy;
import X.C1109170erQ;
import X.C1117110f4E;
import X.C1121300fAz;
import X.C1121320fB1;
import X.C1125790fIE;
import X.C1125800fIF;
import X.C1126590fJW;
import X.C1127440fKt;
import X.C1127460fKv;
import X.C1132990fTq;
import X.C1134100fVd;
import X.C1135050fXA;
import X.C1135060fXB;
import X.C1136690fZo;
import X.C1137050faO;
import X.C1137850fbg;
import X.C1137920fbn;
import X.C1137940fbp;
import X.C1139610feW;
import X.C1143490fkm;
import X.C1143510fko;
import X.C1144030fle;
import X.C1489605lb;
import X.C1986907jc;
import X.C20548015Lv;
import X.C20553215Nv;
import X.C779860Ubl;
import X.InterfaceC1102320egN;
import X.InterfaceC1106530enA;
import X.InterfaceC1132220fSb;
import X.InterfaceC1139630feY;
import X.InterfaceC1341310ktq;
import android.content.Context;
import android.os.Handler;
import android.util.TypedValue;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.ug.BulletOptimize;
import com.bytedance.ies.bullet.ug.BulletOptimizeConfig;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.common.applog.AppLog;
import com.ss.android.legoimpl.ThreadBootFinishOptTask;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import com.ss.android.ugc.aweme.dylite_assistant.ablity.XTTLogIdInterceptor;
import com.ss.android.ugc.aweme.dylite_assistant.model.AssistantGuideStyle;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomCreatorCoinPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.following.service.FollowRelationComponent;
import com.ss.android.ugc.aweme.following.utils.FollowUpdateWidgetManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.goldbooster.entrance.IconFrame;
import com.ss.android.ugc.aweme.goldbooster.taskpage.MPFTaskPageComponent;
import com.ss.android.ugc.aweme.goldbooster_api.IHomeEntranceMobService;
import com.ss.android.ugc.aweme.goldbooster_api.ability.GoldService;
import com.ss.android.ugc.aweme.homepage_lite.IHomePageDLiteTabService;
import com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.openpush.IMFriendWidgetGuideDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.platform.collect.api.ICollectService;
import com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager;
import com.ss.android.ugc.aweme.poi.anchor.PoiAnchorComponent;
import com.ss.android.ugc.aweme.profile.IProfileService;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.profile.model.HeatFlowInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.specact.mesentra.MessageEntranceManager;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.task.core.api.ITaskParser;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.task.tribute.bean.PayTributeAckData;
import com.ss.android.ugc.aweme.task.tribute.bean.PayTributeTimerConfig;
import com.ss.android.ugc.aweme.task.tribute.bean.PayTributeTokenData;
import com.ss.android.ugc.aweme.task.tribute.report.PayTributeReportManager;
import com.ss.android.ugc.aweme.task.tribute.task.PayTributeTask;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.api.popup.ICampaignPopup;
import com.ss.android.ugc.campaign.coin.awardpendant.pipeline.ExpandAwardTaskPipeline;
import com.ss.android.ugc.campaign.coin.awardpendant.repo.BigAwardTaskRepo;
import com.ss.android.ugc.campaign.coin.awardpendant.rule.BigAwardRuleManager;
import com.ss.android.ugc.campaign.coin.awardpendant.service.BigAwardTaskManger;
import com.ss.android.ugc.campaign.coin.incentive.x.UGColdStartApiManager;
import com.ss.android.ugc.campaign.coin.task.common.UserNotLoginException;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.campaign.popup.CampaignPopup;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhancePendantExperiment;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceVideoInfoManager;
import com.ss.android.ugc.pendant_base.enhance_pendant.feed.EnhanceVideoData;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.android.ugc.pendant_base.upload_stroke.UploadStrokeTaskComponent;
import com.ss.android.ugc.pendant_base.watch_video_task.WatchVideoTaskComponent;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class ACallableS412S0100000_25 implements Callable {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object call$37(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        return ((Function0) aCallableS412S0100000_25.l0).invoke();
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

    public static final Object call$15(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        super/*androidx.activity.ComponentActivity*/.onBackPressed();
        return Unit.INSTANCE;
    }

    public static final Object call$17(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        ((MessageEntranceManager) aCallableS412S0100000_25.l0).LIZIZ();
        return Unit.INSTANCE;
    }

    public static final Object call$21(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        ((ExpandAwardTaskPipeline) aCallableS412S0100000_25.l0).LJIIJ();
        return Unit.INSTANCE;
    }

    public static final Object call$22(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        ((ExpandAwardTaskPipeline) aCallableS412S0100000_25.l0).LJI();
        return Unit.INSTANCE;
    }

    public static final Object call$23(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        ((ExpandAwardTaskPipeline) aCallableS412S0100000_25.l0).LJIIIZ();
        return Unit.INSTANCE;
    }

    public static final Object call$32(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        ((CoinShareManagerServiceImpl) aCallableS412S0100000_25.l0).LJJIZ();
        return Unit.INSTANCE;
    }

    public static final Object call$36(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        Function1 function1 = (Function1) aCallableS412S0100000_25.l0;
        if (function1 == null) {
            return null;
        }
        function1.invoke(null);
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        ((C1489605lb) aCallableS412S0100000_25.l0).LIZIZ.run();
        return null;
    }

    public static final Object call$0(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        ICampaignPopup iCampaignPopupLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICampaignPopup.class, false);
        if (serviceFromMap != null) {
            iCampaignPopupLIZIZ = (ICampaignPopup) serviceFromMap;
        } else {
            iCampaignPopupLIZIZ = CampaignPopup.LIZIZ();
        }
        iCampaignPopupLIZIZ.LIZ((FragmentActivity) aCallableS412S0100000_25.l0).LJ(null);
        return null;
    }

    public static final Object call$1(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        ICampaignPopup iCampaignPopupLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICampaignPopup.class, false);
        if (serviceFromMap != null) {
            iCampaignPopupLIZIZ = (ICampaignPopup) serviceFromMap;
        } else {
            iCampaignPopupLIZIZ = CampaignPopup.LIZIZ();
        }
        iCampaignPopupLIZIZ.LIZ((FragmentActivity) aCallableS412S0100000_25.l0).LJ(null);
        return null;
    }

    public static final Object call$11(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        ((IconFrame) aCallableS412S0100000_25.l0).getClass();
        C779860Ubl.LIZJ("gold_entrance", "mobIconShow");
        C1143490fkm.LIZIZ(null, null, null, null, 63);
        C1143510fko.LIZIZ(Boolean.FALSE, IconFrame.LJIILIIL);
        return Unit.INSTANCE;
    }

    public static final Object call$24(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        Lazy lazy = BigAwardTaskRepo.LIZ;
        String strLJFF = ((C1126590fJW) aCallableS412S0100000_25.l0).LJFF();
        if (strLJFF == null) {
            strLJFF = "";
        }
        BigAwardTaskRepo.LIZ().storeString("key_latest_title_type", strLJFF);
        return Unit.INSTANCE;
    }

    public static final Object call$31(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        if (UGFileUtilsKt.getContext() != null) {
            DmtToast.makeNeutralToast(UGFileUtilsKt.getContext(), ((C1105470elS) aCallableS412S0100000_25.l0).LIZJ).show();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$33(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        if (EnhancePendantExperiment.LIZ()) {
            ConcurrentHashMap<String, EnhanceVideoData> concurrentHashMap = EnhanceVideoInfoManager.LIZ;
            EnhanceVideoInfoManager.LIZIZ((List) aCallableS412S0100000_25.l0);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$34(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        if (EnhancePendantExperiment.LIZ()) {
            ConcurrentHashMap<String, EnhanceVideoData> concurrentHashMap = EnhanceVideoInfoManager.LIZ;
            EnhanceVideoInfoManager.LIZIZ((List) aCallableS412S0100000_25.l0);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$35(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        InterfaceC1132220fSb interfaceC1132220fSb = (InterfaceC1132220fSb) GoldService.INSTANCE.query(InterfaceC1132220fSb.class);
        if (interfaceC1132220fSb != null) {
            interfaceC1132220fSb.LIZJ("cold_launch");
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$38(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        C1132990fTq c1132990fTqLIZLLL;
        UploadStrokeTaskComponent uploadStrokeTaskComponent = (UploadStrokeTaskComponent) aCallableS412S0100000_25.l0;
        C1134100fVd c1134100fVd = uploadStrokeTaskComponent.c;
        if (c1134100fVd != null) {
            c1132990fTqLIZLLL = c1134100fVd.LIZLLL();
        } else {
            c1132990fTqLIZLLL = null;
        }
        uploadStrokeTaskComponent.LLLLJ(c1132990fTqLIZLLL, "cold_launch", null);
        return Unit.INSTANCE;
    }

    public static final Object call$41(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        ((WatchVideoTaskComponent) aCallableS412S0100000_25.l0).LLZLLLL();
        ((WatchVideoTaskComponent) aCallableS412S0100000_25.l0).d();
        return Unit.INSTANCE;
    }

    public static final Object call$43(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        C1132990fTq c1132990fTqLIZIZ;
        WatchVideoTaskComponent watchVideoTaskComponent = (WatchVideoTaskComponent) aCallableS412S0100000_25.l0;
        C1135060fXB c1135060fXB = watchVideoTaskComponent.d;
        if (c1135060fXB != null) {
            c1132990fTqLIZIZ = c1135060fXB.LIZIZ();
        } else {
            c1132990fTqLIZIZ = null;
        }
        watchVideoTaskComponent.c(c1132990fTqLIZIZ, "done_task", null);
        return Unit.INSTANCE;
    }

    public static final Object call$44(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        WatchVideoTaskComponent watchVideoTaskComponent = (WatchVideoTaskComponent) aCallableS412S0100000_25.l0;
        watchVideoTaskComponent.getClass();
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNull(curUserId);
        watchVideoTaskComponent.LLZZLLIL(curUserId, null, false);
        return Unit.INSTANCE;
    }

    public static final Object call$12(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        if (!((Boolean) ((MPFTaskPageComponent) aCallableS412S0100000_25.l0).i.getValue()).booleanValue() && !((Boolean) ((MPFTaskPageComponent) aCallableS412S0100000_25.l0).j.getValue()).booleanValue()) {
            ((IHomeEntranceMobService) ((MPFTaskPageComponent) aCallableS412S0100000_25.l0).a.getValue()).mobLuckyBagEntranceInVisibleEvent();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$14(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        final PoiAnchorComponent poiAnchorComponent = (PoiAnchorComponent) aCallableS412S0100000_25.l0;
        poiAnchorComponent.getClass();
        ICollectService.LIZ.getClass();
        poiAnchorComponent.j = C1121320fB1.LIZ().LIZ().LJ(new InterfaceC1341310ktq() { // from class: X.0kuZ
            @Override // X.InterfaceC1341310ktq
            public final void LIZ(InterfaceC1340790kt0 interfaceC1340790kt0, ICollectEventManager.CollectEventReason reason, String str) {
                IFeedViewHolder currentViewHolderP;
                FeedItemFragmentVM feedVM;
                QLiveData<C16AX> qLiveData;
                C1341050ktQ collectData = (C1341050ktQ) interfaceC1340790kt0;
                Intrinsics.checkNotNullParameter(collectData, "collectData");
                Intrinsics.checkNotNullParameter(reason, "reason");
                Intrinsics.checkNotNullParameter(str, "<unused var>");
                if (reason == ICollectEventManager.CollectEventReason.COLLECT_SUCCESS && (currentViewHolderP = poiAnchorComponent.a.getCurrentViewHolderP()) != null && (feedVM = currentViewHolderP.getFeedVM()) != null && (qLiveData = feedVM.H4) != null) {
                    System.currentTimeMillis();
                    qLiveData.postValue(new C16AX(3, String.valueOf(collectData.LIZ.getAid())));
                }
            }
        }, poiAnchorComponent.LJJLIIJ());
        return Unit.INSTANCE;
    }

    public static final Object call$16(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        if (((MessageEntranceManager) aCallableS412S0100000_25.l0).LJIJJLI()) {
            ((MessageEntranceManager) aCallableS412S0100000_25.l0).LJIL();
        }
        if (((MessageEntranceManager) aCallableS412S0100000_25.l0).LJFF) {
            Task.call(new ACallableS412S0100000_25((MessageEntranceManager) aCallableS412S0100000_25.l0, 17), Task.UI_THREAD_EXECUTOR);
        }
        return 0;
    }

    public static final Object call$18(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        List<String> crossTokens;
        String tokenStr = ((PayTributeTask) aCallableS412S0100000_25.l0).LIZ;
        Intrinsics.checkNotNullParameter(tokenStr, "tokenStr");
        PayTributeTokenData payTributeTokenDataLIZ = C1139610feW.LIZ();
        ArrayList arrayList = new ArrayList();
        if (payTributeTokenDataLIZ != null && (crossTokens = payTributeTokenDataLIZ.getCrossTokens()) != null) {
            arrayList.addAll(crossTokens);
        }
        if (arrayList.contains(tokenStr)) {
            arrayList.remove(tokenStr);
            if (arrayList.size() >= 1) {
                C1139610feW.LJFF(new PayTributeTokenData(arrayList));
            } else {
                C1139610feW.LJFF(null);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$19(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        int reportIntervalTs;
        final PayTributeTask payTributeTask = (PayTributeTask) aCallableS412S0100000_25.l0;
        payTributeTask.getClass();
        final int iLIZIZ = C1139610feW.LIZIZ(payTributeTask.LJ);
        if (iLIZIZ > 0) {
            C1139610feW.LJI(0, payTributeTask.LJ);
            C1139610feW.LJ(iLIZIZ, payTributeTask.LJ);
            PayTributeReportManager.LIZ(payTributeTask.LIZ, iLIZIZ, System.currentTimeMillis(), new InterfaceC1139630feY() { // from class: com.ss.android.ugc.aweme.task.tribute.task.PayTributeTask$enterBackgroundInner$1
                @Override // X.InterfaceC1139630feY
                public final void onFail(String errMsg) {
                    Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                    C1127440fKt c1127440fKt = C1127440fKt.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("background report fail failProgress:");
                    sb.append(iLIZIZ);
                    c1127440fKt.LIZIZ("PayTributeTask", StringBuilderCache.release(sb));
                    String timerTaskKey = payTributeTask.LJ;
                    int i = iLIZIZ;
                    Intrinsics.checkNotNullParameter(timerTaskKey, "timerTaskKey");
                    C1139610feW.LJI(C1139610feW.LIZIZ(timerTaskKey) + i, timerTaskKey);
                    C1139610feW.LJ(0, payTributeTask.LJ);
                }

                @Override // X.InterfaceC1139630feY
                public final void LIZ(PayTributeAckData data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    C1127440fKt c1127440fKt = C1127440fKt.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("background report success expire:");
                    sb.append(data.getExpire());
                    c1127440fKt.LIZIZ("PayTributeTask", StringBuilderCache.release(sb));
                    if (data.getExpire()) {
                        ThreadUtilsKt.runOnMainThread(new ALambdaS856S0100000_25(payTributeTask, 370));
                    } else {
                        int ackedTs = data.getAckedTs();
                        if (ackedTs > C1139610feW.LIZLLL(payTributeTask.LJ)) {
                            C1139610feW.LJII(ackedTs, payTributeTask.LJ);
                        }
                    }
                    C1139610feW.LJ(0, payTributeTask.LJ);
                }
            }, false);
            PayTributeTimerConfig timerConfig = payTributeTask.LIZIZ.getTimerConfig();
            if (timerConfig != null) {
                reportIntervalTs = timerConfig.getReportIntervalTs();
            } else {
                reportIntervalTs = 60;
            }
            payTributeTask.LIZJ = reportIntervalTs;
            payTributeTask.LIZLLL = 0;
        }
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        ITaskParser taskParser;
        CrashlyticsWrapper.log(4, "UGUndertakeFrame", "start parse response with task system");
        ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
        if (iTaskServiceLJJII != null && (taskParser = iTaskServiceLJJII.getTaskParser()) != null) {
            return Boolean.valueOf(ITaskParser.DefaultImpls.parseTask$default(taskParser, new C1103920eix(null, "biz_task_manager", null, null, null, null, null, (List) aCallableS412S0100000_25.l0, null, null), null, null, 6, null));
        }
        return null;
    }

    public static final Object call$26(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        BigAwardRuleManager bigAwardRuleManager = BigAwardRuleManager.LIZ;
        C1127460fKv c1127460fKv = (C1127460fKv) aCallableS412S0100000_25.l0;
        bigAwardRuleManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1127460fKv.LIZ);
        sb.append('.');
        sb.append(c1127460fKv.LIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("first_scene:");
        sb2.append(strRelease);
        C1107650eoy.LIZ(StringBuilderCache.release(sb2));
        return Unit.INSTANCE;
    }

    public static final Object call$27(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        Lazy lazy = BigAwardTaskRepo.LIZ;
        C1126590fJW c1126590fJWLIZ = ((C1125790fIE) aCallableS412S0100000_25.l0).LIZ();
        if (c1126590fJWLIZ == null) {
            BigAwardTaskRepo.LIZ().erase("key_latest_video_info");
        } else {
            BigAwardTaskRepo.LIZ().storeString("key_latest_video_info", GsonUtil.toJson(c1126590fJWLIZ));
        }
        return Unit.INSTANCE;
    }

    public static final Object call$28(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        Lazy lazy = BigAwardTaskRepo.LIZ;
        C1126590fJW c1126590fJWLIZ = ((C1125790fIE) aCallableS412S0100000_25.l0).LIZ();
        if (c1126590fJWLIZ == null) {
            BigAwardTaskRepo.LIZ().erase("key_latest_video_info");
        } else {
            BigAwardTaskRepo.LIZ().storeString("key_latest_video_info", GsonUtil.toJson(c1126590fJWLIZ));
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        BulletOptimize bulletOptimize = BulletOptimize.INSTANCE;
        BulletOptimizeConfig bulletOptimizeConfig = (BulletOptimizeConfig) aCallableS412S0100000_25.l0;
        synchronized (bulletOptimize) {
            BulletLogger bulletLogger = BulletLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BulletOptimize, updateConfigInternal ");
            sb.append(bulletOptimizeConfig);
            bulletLogger.printXDBLog(StringBuilderCache.release(sb), LogLevel.I, "");
            BulletOptimizeConfig bulletOptimizeConfig2 = BulletOptimize.LIZ;
            if (bulletOptimizeConfig2 != null) {
                Intrinsics.areEqual(bulletOptimizeConfig2.LIZIZ, bulletOptimizeConfig.LIZIZ);
            }
            BulletOptimize.LIZ = bulletOptimizeConfig;
            bulletOptimizeConfig.LIZ.initialize();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$39(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        C1132990fTq c1132990fTqLIZLLL;
        UploadStrokeTaskComponent uploadStrokeTaskComponent = (UploadStrokeTaskComponent) aCallableS412S0100000_25.l0;
        C1134100fVd c1134100fVd = uploadStrokeTaskComponent.c;
        if (c1134100fVd != null) {
            c1132990fTqLIZLLL = c1134100fVd.LIZLLL();
        } else {
            c1132990fTqLIZLLL = null;
        }
        uploadStrokeTaskComponent.LLLLJ(c1132990fTqLIZLLL, "done_task", new ALambdaS856S0100000_25((UploadStrokeTaskComponent) aCallableS412S0100000_25.l0, 482));
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        C1986907jc c1986907jc = C1986907jc.LJIIIIZZ;
        if (c1986907jc.LJI()) {
            JatoXL.bindBigCore(((ThreadBootFinishOptTask) aCallableS412S0100000_25.l0).LIZ());
        }
        if (c1986907jc.LJFF()) {
            JatoXL.setPriority(((ThreadBootFinishOptTask) aCallableS412S0100000_25.l0).LIZ(), c1986907jc.LJ());
        }
        return Unit.INSTANCE;
    }

    public static final Object call$42(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        C1132990fTq c1132990fTqLIZIZ;
        ((WatchVideoTaskComponent) aCallableS412S0100000_25.l0).LLZLLLL();
        ((WatchVideoTaskComponent) aCallableS412S0100000_25.l0).d();
        WatchVideoTaskComponent watchVideoTaskComponent = (WatchVideoTaskComponent) aCallableS412S0100000_25.l0;
        C1135060fXB c1135060fXB = watchVideoTaskComponent.d;
        if (c1135060fXB != null) {
            c1132990fTqLIZIZ = c1135060fXB.LIZIZ();
        } else {
            c1132990fTqLIZIZ = null;
        }
        watchVideoTaskComponent.c(c1132990fTqLIZIZ, "done_task", new ALambdaS856S0100000_25((WatchVideoTaskComponent) aCallableS412S0100000_25.l0, 492));
        return Unit.INSTANCE;
    }

    public static final Object call$48(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        C1103180ehl c1103180ehl = (C1103180ehl) aCallableS412S0100000_25.l0;
        c1103180ehl.LIZIZ = c1103180ehl.LIZJ;
        Iterator it = ((ArrayList) c1103180ehl.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1102320egN) it.next()).uT();
        }
        ((C1103180ehl) aCallableS412S0100000_25.l0).LIZLLL = null;
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        C1986907jc c1986907jc = C1986907jc.LJIIIIZZ;
        if (c1986907jc.LJFF() && c1986907jc.LIZLLL()) {
            JatoXL.resetPriority(((ThreadBootFinishOptTask) aCallableS412S0100000_25.l0).LIZ());
        }
        if (c1986907jc.LJI() && c1986907jc.LIZJ()) {
            JatoXL.resetCoreBind(((ThreadBootFinishOptTask) aCallableS412S0100000_25.l0).LIZ());
        }
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        try {
            ((C1109170erQ) aCallableS412S0100000_25.l0).LJIILL();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cam2.ev.CurrentPageLiveData$6", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e(((C1109170erQ) aCallableS412S0100000_25.l0).j, "init page e:" + th);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$8(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        if (!((FeedBottomCreatorCoinPresenter) aCallableS412S0100000_25.l0).getQuery().LJIIJ(R.id.fff).LJIIZILJ()) {
            ((FeedBottomCreatorCoinPresenter) aCallableS412S0100000_25.l0).getQuery().LJIIJ(R.id.fff).LJJIJLIJ(0);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$13(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        String conversationId;
        C20548015Lv fireWidgetHelper = ((IMFriendWidgetGuideDialog) aCallableS412S0100000_25.l0).getFireWidgetHelper();
        C20553215Nv c20553215Nv = C20553215Nv.LIZIZ;
        SingleSessionInfo singleSessionInfo = ((IMFriendWidgetGuideDialog) aCallableS412S0100000_25.l0).getSingleSessionInfo();
        if (singleSessionInfo != null) {
            conversationId = singleSessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        int iLJIIIIZZ = c20553215Nv.LJIIIIZZ(conversationId);
        float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 27.87d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        fireWidgetHelper.getClass();
        return C20548015Lv.LIZ(fRoundToInt, iLJIIIIZZ, 999, false);
    }

    public static final Object call$25(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        String str = ((ExpandAwardTaskPipeline) aCallableS412S0100000_25.l0).LJIIIIZZ;
        int iHashCode = str.hashCode();
        if (iHashCode != -936020808) {
            if (iHashCode != -493281213) {
                if (iHashCode == 2003482040 && str.equals("to_show_lottery_draw")) {
                    ((ExpandAwardTaskPipeline) aCallableS412S0100000_25.l0).LJIIIZ();
                }
            } else if (str.equals("to_show_broadcast")) {
                ((ExpandAwardTaskPipeline) aCallableS412S0100000_25.l0).LJI();
            }
        } else if (str.equals("to_show_side_quest")) {
            ((ExpandAwardTaskPipeline) aCallableS412S0100000_25.l0).LJIIJ();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$40(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        C1132990fTq c1132990fTqLIZIZ;
        C1135050fXA c1135050fXALIZ;
        Integer numLIZIZ;
        long jLongValue;
        IVideoPendant iVideoPendantLIZIZ;
        ((WatchVideoTaskComponent) aCallableS412S0100000_25.l0).LLZLLLL();
        ((WatchVideoTaskComponent) aCallableS412S0100000_25.l0).d();
        WatchVideoTaskComponent watchVideoTaskComponent = (WatchVideoTaskComponent) aCallableS412S0100000_25.l0;
        C1135060fXB c1135060fXB = watchVideoTaskComponent.d;
        if (c1135060fXB != null) {
            c1132990fTqLIZIZ = c1135060fXB.LIZIZ();
        } else {
            c1132990fTqLIZIZ = null;
        }
        watchVideoTaskComponent.c(c1132990fTqLIZIZ, "cold_launch", new ALambdaS856S0100000_25((WatchVideoTaskComponent) aCallableS412S0100000_25.l0, 491));
        IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
        if (iPendantFactoryLJII != null && (iVideoPendantLIZIZ = iPendantFactoryLJII.LIZIZ()) != null) {
            iVideoPendantLIZIZ.tryStartPendantCount();
        }
        C1135060fXB c1135060fXB2 = ((WatchVideoTaskComponent) aCallableS412S0100000_25.l0).d;
        if (c1135060fXB2 != null && (c1135050fXALIZ = c1135060fXB2.LIZ()) != null && (numLIZIZ = c1135050fXALIZ.LIZIZ()) != null) {
            WatchVideoTaskComponent watchVideoTaskComponent2 = (WatchVideoTaskComponent) aCallableS412S0100000_25.l0;
            int iIntValue = numLIZIZ.intValue();
            Long l = watchVideoTaskComponent2.g;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            watchVideoTaskComponent2.s = (jLongValue / 1000) % iIntValue;
        }
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        try {
            TTCJPayUtils companion = TTCJPayUtils.Companion.getInstance();
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            companion.setContext(appContextManager.getApplicationContext());
            companion.setAid(String.valueOf(appContextManager.getAppId()));
            companion.setDid(AppLog.getServerDeviceId());
            companion.init();
            ((Keva) aCallableS412S0100000_25.l0).storeBoolean("cj_init_flag", true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.lau.register.DeviceInfoChangedRegisterKt$initCJSDKOnDeviceInfoChanged$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            ((Keva) aCallableS412S0100000_25.l0).storeBoolean("cj_init_flag", false);
            Logger.throwException(e);
            CrashlyticsWrapper.log("TTCJPaySDK init Failed when device info changed");
        }
        return Unit.INSTANCE;
    }

    public static final Object call$10(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        ((FollowRelationComponent) aCallableS412S0100000_25.l0).getClass();
        CrashlyticsWrapper.log(4, "FollowRelation", "follow relation do after focused");
        C1121300fAz c1121300fAz = C1121300fAz.LIZ;
        AtomicBoolean atomicBoolean = C1121300fAz.LIZIZ;
        boolean z = true;
        if (!atomicBoolean.get()) {
            EventBusWrapper.register(c1121300fAz);
            atomicBoolean.set(true);
            ICollectService.LIZ.getClass();
            C1121320fB1.LIZ().LIZ().LJ(new InterfaceC1341310ktq() { // from class: X.0ktu
                @Override // X.InterfaceC1341310ktq
                public final void LIZ(InterfaceC1340790kt0 interfaceC1340790kt0, ICollectEventManager.CollectEventReason reason, String str) {
                    int i;
                    C1341050ktQ collectData = (C1341050ktQ) interfaceC1340790kt0;
                    Intrinsics.checkNotNullParameter(collectData, "collectData");
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    Intrinsics.checkNotNullParameter(str, "<unused var>");
                    ICollectEventManager.CollectEventReason collectEventReason = ICollectEventManager.CollectEventReason.COLLECT_SUCCESS;
                    if (reason == collectEventReason || reason == ICollectEventManager.CollectEventReason.UN_COLLECT_SUCCESS) {
                        Event event = new Event("onAwemeCollectChange", System.currentTimeMillis(), null);
                        Pair[] pairArr = new Pair[2];
                        if (reason == collectEventReason) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        pairArr[0] = TuplesKt.to("action", Integer.valueOf(i));
                        pairArr[1] = TuplesKt.to("awemeId", String.valueOf(collectData.LIZ.getAid()));
                        event.setMapParams(MapsKt__MapsKt.mapOf(pairArr));
                        EventCenter.enqueueEvent(event);
                    }
                }
            }, null);
            CrashlyticsWrapper.log(4, "FollowRelationHybrid", "register events");
            EventCenter.registerJsEventSubscriber("fansToolDidEnter", new JsEventSubscriber() { // from class: X.08Qt
                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    boolean z2;
                    boolean z3;
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    User curUser = AccountProxyService.userService().getCurUser();
                    IProfileService iProfileServiceLIZ = ProfileServiceImpl.LIZ();
                    Intrinsics.checkNotNull(curUser);
                    boolean zIsShownCardEntry = iProfileServiceLIZ.isShownCardEntry(14, curUser);
                    if (curUser.canShowGroupCardInProfile == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (curUser.getIsFansToolBasicMode() != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("canShowFansToolCard", Boolean.valueOf(zIsShownCardEntry)), TuplesKt.to("canShowFansGroupCard", Boolean.valueOf(z2)), TuplesKt.to("isBasicMode", Boolean.valueOf(z3)));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("send (onFansToolInitInfo) with ");
                    sb.append(mapMapOf);
                    CrashlyticsWrapper.log(4, "FansToolsLynxInit", StringBuilderCache.release(sb));
                    EventCenter.enqueueEvent(new Event("onFansToolInitInfo", System.currentTimeMillis(), new ReadableMapImpl(new JSONObject(mapMapOf))));
                }
            });
            EventCenter.registerJsEventSubscriber("addFansToolToPersonalExtArea", new JsEventSubscriber() { // from class: X.0fAt
                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    CrashlyticsWrapper.log(4, "addFansToolToPersonalExtArea", "receive the add FansToolEntrance");
                    ProfileServiceImpl.LIZ().refreshUserProfile(null);
                }
            });
            EventCenter.registerJsEventSubscriber("fansToolFlowStatusChange", new JsEventSubscriber() { // from class: X.0fB0
                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    XReadableMap params;
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    CrashlyticsWrapper.log(4, "FollowRelationHybrid", "receive event " + jsEvent);
                    if (Intrinsics.areEqual("fansToolFlowStatusChange", jsEvent.getEventName()) && (params = jsEvent.getParams()) != null) {
                        try {
                            int iAsInt = params.get("awardAccessStatus").asInt();
                            int iAsInt2 = params.get("flowCountAvailable").asInt();
                            User curUser = AccountProxyService.userService().getCurUser();
                            if (curUser != null && curUser.getHeatFlowInfo() != null) {
                                HeatFlowInfo heatFlowInfo = curUser.getHeatFlowInfo();
                                Intrinsics.checkNotNull(heatFlowInfo);
                                heatFlowInfo.setAwardAccessStatus(iAsInt);
                                HeatFlowInfo heatFlowInfo2 = curUser.getHeatFlowInfo();
                                Intrinsics.checkNotNull(heatFlowInfo2);
                                heatFlowInfo2.setFlowCountAvailable(iAsInt2);
                                AccountProxyService.userService().updateCurUser(curUser, "fans_tool");
                                CrashlyticsWrapper.log(4, "FollowRelationHybrid", "update user with (" + iAsInt + ", " + iAsInt2 + ')');
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fol.hy.ev.fan12", "orec1jse", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th);
                        }
                    }
                }
            });
            EventCenter.registerJsEventSubscriber("openFansFeedbackAuthorPopover", new JsEventSubscriber() { // from class: X.0fAs
                @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
                public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                    Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("receive event ");
                    sb.append(jsEvent);
                    CrashlyticsWrapper.log(4, "FollowRelationHybrid", StringBuilderCache.release(sb));
                    if (!Intrinsics.areEqual("openFansFeedbackAuthorPopover", jsEvent.getEventName())) {
                        return;
                    }
                    ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getCreatorFeedbackService().getClass();
                }
            });
        }
        AccountProxyService.userService().addUserChangeListener(FollowUpdateWidgetManager.LIZIZ);
        ITeenModeService.DefaultImpls.addTeenModeStatusListener$default(ComplianceServiceProvider.teenModeService(), FollowUpdateWidgetManager.LIZJ, false, 2, null);
        IIMMainProxy imMainProxy = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getImMainProxy();
        if (imMainProxy != null) {
            imMainProxy.registerAppStateCallback(FollowUpdateWidgetManager.LIZLLL);
        }
        if (!C1117110f4E.LIZIZ("homepage_follow") && !C1117110f4E.LIZIZ("following")) {
            z = false;
        }
        C1117110f4E.LIZ.storeBoolean("should_request_show_guide", z);
        CrashlyticsWrapper.log("FollowUpdateWidgetManager", "init observers");
        return Unit.INSTANCE;
    }

    public static final Object call$20(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        int reportIntervalTs;
        List<String> crossTokens;
        int ackedTs = 0;
        ((PayTributeTask) aCallableS412S0100000_25.l0).LIZLLL = 0;
        String timerTaskKey = ((PayTributeTask) aCallableS412S0100000_25.l0).LJ;
        Intrinsics.checkNotNullParameter(timerTaskKey, "timerTaskKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(timerTaskKey);
        sb.append("_background_increase_time");
        C1139610feW.LJI(C1139610feW.LIZIZ(timerTaskKey) + C1139610feW.LIZJ().getInt(StringBuilderCache.release(sb), 0), timerTaskKey);
        String tokenStr = ((PayTributeTask) aCallableS412S0100000_25.l0).LIZ;
        Intrinsics.checkNotNullParameter(tokenStr, "tokenStr");
        PayTributeTokenData payTributeTokenDataLIZ = C1139610feW.LIZ();
        ArrayList arrayList = new ArrayList();
        if (payTributeTokenDataLIZ != null && (crossTokens = payTributeTokenDataLIZ.getCrossTokens()) != null) {
            arrayList.addAll(crossTokens);
        }
        if (!arrayList.contains(tokenStr)) {
            arrayList.add(tokenStr);
            C1139610feW.LJFF(new PayTributeTokenData(arrayList));
        }
        PayTributeTimerConfig timerConfig = ((PayTributeTask) aCallableS412S0100000_25.l0).LIZIZ.getTimerConfig();
        if (timerConfig != null) {
            ackedTs = timerConfig.getAckedTs();
        }
        int iLIZLLL = C1139610feW.LIZLLL(((PayTributeTask) aCallableS412S0100000_25.l0).LJ);
        if (ackedTs > iLIZLLL) {
            C1139610feW.LJII(ackedTs, ((PayTributeTask) aCallableS412S0100000_25.l0).LJ);
        } else {
            ackedTs = iLIZLLL;
        }
        PayTributeTimerConfig timerConfig2 = ((PayTributeTask) aCallableS412S0100000_25.l0).LIZIZ.getTimerConfig();
        if (timerConfig2 != null) {
            reportIntervalTs = timerConfig2.getReportIntervalTs();
        } else {
            reportIntervalTs = 60;
        }
        if (reportIntervalTs <= 0) {
            C1127440fKt c1127440fKt = C1127440fKt.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startTask but loopTime:");
            sb2.append(reportIntervalTs);
            sb2.append(", return");
            c1127440fKt.LIZ("PayTributeTask", StringBuilderCache.release(sb2));
        } else {
            ((PayTributeTask) aCallableS412S0100000_25.l0).LIZJ = reportIntervalTs - (ackedTs % reportIntervalTs);
            ThreadUtilsKt.runOnMainThread(new ALambdaS856S0100000_25((PayTributeTask) aCallableS412S0100000_25.l0, 372));
            C1127440fKt c1127440fKt2 = C1127440fKt.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("startTask: nextLoopTime");
            sb3.append(((PayTributeTask) aCallableS412S0100000_25.l0).LIZJ);
            c1127440fKt2.LIZIZ("PayTributeTask", StringBuilderCache.release(sb3));
        }
        return Unit.INSTANCE;
    }

    public static final Object call$29(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        long jLIZJ;
        C0IQO c0iqoLIZ;
        C0IQO c0iqoLIZ2;
        BigAwardTaskManger bigAwardTaskManger = BigAwardTaskManger.LIZ;
        C1126590fJW c1126590fJW = (C1126590fJW) aCallableS412S0100000_25.l0;
        bigAwardTaskManger.getClass();
        long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
        C1125800fIF c1125800fIFLIZLLL = c1126590fJW.LIZLLL();
        final long jLIZ = 0;
        if (c1125800fIFLIZLLL != null && (c0iqoLIZ2 = c1125800fIFLIZLLL.LIZ()) != null) {
            jLIZJ = c0iqoLIZ2.LIZJ();
        } else {
            jLIZJ = 0;
        }
        C1125800fIF c1125800fIFLIZLLL2 = c1126590fJW.LIZLLL();
        if (c1125800fIFLIZLLL2 != null && (c0iqoLIZ = c1125800fIFLIZLLL2.LIZ()) != null) {
            jLIZ = c0iqoLIZ.LIZ();
        }
        if (jLIZJ <= serverTime && serverTime <= jLIZ) {
            long j = jLIZ - serverTime;
            Lazy lazy = BigAwardTaskManger.LJIIIIZZ;
            QmiHandler.removeCallbacksAndMessages2((Handler) lazy.getValue(), null);
            ((Handler) lazy.getValue()).postDelayed(new Runnable() { // from class: X.0fI0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BigAwardTaskManger.LIZ.getClass();
                    C537801wT.LIZIZ(RunnableC1125630fHy.a);
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("checkLegalTime timer end endTime:");
                    sb.append(jLIZ);
                    sb.append(", clear");
                    campaignLogger.i("TaskManger", StringBuilderCache.release(sb));
                }
            }, j * 1000);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkLegalTimeFalse serviceTime:");
            sb.append(serverTime);
            sb.append(" startTime:");
            sb.append(jLIZJ);
            sb.append(" endTime:");
            sb.append(jLIZ);
            C1107650eoy.LIZ(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static final Object call$30(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        boolean z;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.d("CoinFriendDiggTaskManager", "getFriendDiggEnabled");
        C1102620egr c1102620egr = (C1102620egr) aCallableS412S0100000_25.l0;
        Object obj = null;
        if (c1102620egr.LJFF == null) {
            return null;
        }
        ALambdaS909S0100000_25 aLambdaS909S0100000_25 = new ALambdaS909S0100000_25(c1102620egr, 259);
        AFLambdaS383S0000000_25 onFailed = AFLambdaS383S0000000_25.get$arr$(610);
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        C1039703vE.LIZ.getClass();
        Object obj2 = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj2 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (obj2 instanceof InterfaceC1106530enA) {
            obj = obj2;
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
        if (interfaceC1106530enA != null && !interfaceC1106530enA.isLogin()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            onFailed.invoke(new UserNotLoginException());
            campaignLogger.w("CoinCollectFriendDiggTaskConnector", "getFriendDiggTask: not login");
        } else {
            try {
                UGColdStartApiManager uGColdStartApiManager = UGColdStartApiManager.LIZ;
                ALambdaS498S0200000_25 aLambdaS498S0200000_25 = new ALambdaS498S0200000_25(onFailed, (Function1<? super PayTributeTokenData, Unit>) aLambdaS909S0100000_25, (Function1<? super Throwable, Unit>) 63);
                uGColdStartApiManager.getClass();
                UGColdStartApiManager.LIZ(aLambdaS498S0200000_25);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ta.dig1.coi5", "gfri1digta", "java/lang/Exception", ProfileManager.VERSION);
                onFailed.invoke(e);
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getFriendDiggTask: throw = ");
                sb2.append(e);
                campaignLogger2.e("CoinCollectFriendDiggTaskConnector", StringBuilderCache.release(sb2));
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$45(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        String str;
        String strLIZ;
        Integer numLIZLLL;
        String strLJ;
        String str2;
        String strLIZJ;
        int iIntValue;
        String strLIZ2;
        C1136690fZo c1136690fZo = (C1136690fZo) aCallableS412S0100000_25.l0;
        Integer numLJII = c1136690fZo.LJII();
        AssistantGuideStyle assistantGuideStyle = AssistantGuideStyle.PENDANT_LOTTIE_GUIDE;
        int style = assistantGuideStyle.getStyle();
        String str3 = "pendant";
        if (numLJII != null && numLJII.intValue() == style) {
            str = "pendant";
        } else {
            IHomePageDLiteTabService iHomePageDLiteTabService = C1144030fle.LIZ;
            if (iHomePageDLiteTabService.isLuckyBagBottomEntrance()) {
                str = "bottom";
            } else if (!iHomePageDLiteTabService.isLuckyBagRightFirstEntrance()) {
                str = "";
            } else {
                str = "top_right";
            }
        }
        C1137050faO c1137050faOLJ = c1136690fZo.LJ();
        Map<String, String> mapLIZIZ = null;
        if (c1137050faOLJ != null) {
            strLIZ = c1137050faOLJ.LIZ();
        } else {
            strLIZ = null;
        }
        boolean zIsNonNullOrEmpty = StringUtilsKt.isNonNullOrEmpty(strLIZ);
        Integer numLJII2 = c1136690fZo.LJII();
        int style2 = assistantGuideStyle.getStyle();
        if (numLJII2 == null || numLJII2.intValue() != style2) {
            if (zIsNonNullOrEmpty) {
                str3 = "complex";
            } else {
                str3 = "simple";
            }
        }
        C1137940fbp c1137940fbpLJIIIIZZ = c1136690fZo.LJIIIIZZ();
        if (c1137940fbpLJIIIIZZ != null) {
            numLIZLLL = c1137940fbpLJIIIIZZ.LIZLLL();
        } else {
            numLIZLLL = null;
        }
        String strValueOf = String.valueOf(numLIZLLL);
        C1137940fbp c1137940fbpLJIIIIZZ2 = c1136690fZo.LJIIIIZZ();
        if (c1137940fbpLJIIIIZZ2 == null || (strLJ = c1137940fbpLJIIIIZZ2.LJ()) == null) {
            strLJ = "";
        }
        C1137940fbp c1137940fbpLJIIIIZZ3 = c1136690fZo.LJIIIIZZ();
        if (c1137940fbpLJIIIIZZ3 != null) {
            mapLIZIZ = c1137940fbpLJIIIIZZ3.LIZIZ();
        }
        String str4 = XTTLogIdInterceptor.a;
        if (str4 == null) {
            str4 = "";
        }
        if (!Intrinsics.areEqual(c1136690fZo.LJIILJJIL(), Boolean.TRUE)) {
            str2 = "";
        } else {
            str2 = "quit_retain_scene";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("position", str);
        eventMapBuilderNewBuilder.appendParam("type", str3);
        eventMapBuilderNewBuilder.appendParam("task_id", strValueOf);
        eventMapBuilderNewBuilder.appendParam("log_id", str4);
        eventMapBuilderNewBuilder.appendParam("task_name", strLJ);
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_EXTRA, mapLIZIZ);
        C1137920fbn c1137920fbnLJI = c1136690fZo.LJI();
        if (c1137920fbnLJI == null || (strLIZJ = c1137920fbnLJI.LIZJ()) == null) {
            strLIZJ = "";
        }
        eventMapBuilderNewBuilder.appendParam("main_text", strLIZJ);
        if (strLIZ == null) {
            strLIZ = "";
        }
        eventMapBuilderNewBuilder.appendParam("sec_text", strLIZ);
        Integer numLIZJ = c1136690fZo.LIZJ();
        if (numLIZJ != null) {
            iIntValue = numLIZJ.intValue();
        } else {
            iIntValue = 0;
        }
        eventMapBuilderNewBuilder.appendParam("version_id", String.valueOf(iIntValue));
        C1137920fbn c1137920fbnLJI2 = c1136690fZo.LJI();
        if (c1137920fbnLJI2 == null || (strLIZ2 = c1137920fbnLJI2.LIZ()) == null) {
            strLIZ2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("amount", strLIZ2);
        Map<String, String> mapLJIIIZ = c1136690fZo.LJIIIZ();
        if (mapLJIIIZ != null) {
            for (Map.Entry<String, String> entry : mapLJIIIZ.entrySet()) {
                if (entry.getKey().length() > 0) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (value == null) {
                        value = "";
                    }
                    eventMapBuilderNewBuilder.appendParam(key, value);
                }
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("luckybag_assistant_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dylite_assistant.mob.DyliteAssistantBizMobHelper", "com.ss.android.ugc.aweme.dylite_assistant.mob.DyliteAssistantBizMobHelper", "doOnAssistantClickEvent", "(Lcom/ss/android/ugc/aweme/dylite_assistant/model/DyliteAssistantModel;)V", "0");
        C1137850fbg.LIZJ("click");
        C1137850fbg.LIZLLL("open", (C1136690fZo) aCallableS412S0100000_25.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$46(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        String str;
        String strLIZ;
        Integer numLIZLLL;
        String strLJ;
        String str2;
        String strLIZJ;
        int iIntValue;
        String strLIZ2;
        C1136690fZo c1136690fZo = (C1136690fZo) aCallableS412S0100000_25.l0;
        Integer numLJII = c1136690fZo.LJII();
        AssistantGuideStyle assistantGuideStyle = AssistantGuideStyle.PENDANT_LOTTIE_GUIDE;
        int style = assistantGuideStyle.getStyle();
        String str3 = "pendant";
        if (numLJII != null && numLJII.intValue() == style) {
            str = "pendant";
        } else {
            IHomePageDLiteTabService iHomePageDLiteTabService = C1144030fle.LIZ;
            if (iHomePageDLiteTabService.isLuckyBagBottomEntrance()) {
                str = "bottom";
            } else if (!iHomePageDLiteTabService.isLuckyBagRightFirstEntrance()) {
                str = "";
            } else {
                str = "top_right";
            }
        }
        C1137050faO c1137050faOLJ = c1136690fZo.LJ();
        Map<String, String> mapLIZIZ = null;
        if (c1137050faOLJ != null) {
            strLIZ = c1137050faOLJ.LIZ();
        } else {
            strLIZ = null;
        }
        boolean zIsNonNullOrEmpty = StringUtilsKt.isNonNullOrEmpty(strLIZ);
        Integer numLJII2 = c1136690fZo.LJII();
        int style2 = assistantGuideStyle.getStyle();
        if (numLJII2 == null || numLJII2.intValue() != style2) {
            if (zIsNonNullOrEmpty) {
                str3 = "complex";
            } else {
                str3 = "simple";
            }
        }
        C1137940fbp c1137940fbpLJIIIIZZ = c1136690fZo.LJIIIIZZ();
        if (c1137940fbpLJIIIIZZ != null) {
            numLIZLLL = c1137940fbpLJIIIIZZ.LIZLLL();
        } else {
            numLIZLLL = null;
        }
        String strValueOf = String.valueOf(numLIZLLL);
        C1137940fbp c1137940fbpLJIIIIZZ2 = c1136690fZo.LJIIIIZZ();
        if (c1137940fbpLJIIIIZZ2 == null || (strLJ = c1137940fbpLJIIIIZZ2.LJ()) == null) {
            strLJ = "";
        }
        C1137940fbp c1137940fbpLJIIIIZZ3 = c1136690fZo.LJIIIIZZ();
        if (c1137940fbpLJIIIIZZ3 != null) {
            mapLIZIZ = c1137940fbpLJIIIIZZ3.LIZIZ();
        }
        String str4 = XTTLogIdInterceptor.a;
        if (str4 == null) {
            str4 = "";
        }
        if (!Intrinsics.areEqual(c1136690fZo.LJIILJJIL(), Boolean.TRUE)) {
            str2 = "";
        } else {
            str2 = "quit_retain_scene";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("position", str);
        eventMapBuilderNewBuilder.appendParam("type", str3);
        eventMapBuilderNewBuilder.appendParam("task_id", strValueOf);
        eventMapBuilderNewBuilder.appendParam("log_id", str4);
        eventMapBuilderNewBuilder.appendParam("task_name", strLJ);
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_EXTRA, mapLIZIZ);
        C1137920fbn c1137920fbnLJI = c1136690fZo.LJI();
        if (c1137920fbnLJI == null || (strLIZJ = c1137920fbnLJI.LIZJ()) == null) {
            strLIZJ = "";
        }
        eventMapBuilderNewBuilder.appendParam("main_text", strLIZJ);
        if (strLIZ == null) {
            strLIZ = "";
        }
        eventMapBuilderNewBuilder.appendParam("sec_text", strLIZ);
        Integer numLIZJ = c1136690fZo.LIZJ();
        if (numLIZJ != null) {
            iIntValue = numLIZJ.intValue();
        } else {
            iIntValue = 0;
        }
        eventMapBuilderNewBuilder.appendParam("version_id", String.valueOf(iIntValue));
        C1137920fbn c1137920fbnLJI2 = c1136690fZo.LJI();
        if (c1137920fbnLJI2 == null || (strLIZ2 = c1137920fbnLJI2.LIZ()) == null) {
            strLIZ2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("amount", strLIZ2);
        Map<String, String> mapLJIIIZ = c1136690fZo.LJIIIZ();
        if (mapLJIIIZ != null) {
            for (Map.Entry<String, String> entry : mapLJIIIZ.entrySet()) {
                if (entry.getKey().length() > 0) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (value == null) {
                        value = "";
                    }
                    eventMapBuilderNewBuilder.appendParam(key, value);
                }
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("luckybag_assistant_close", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dylite_assistant.mob.DyliteAssistantBizMobHelper", "com.ss.android.ugc.aweme.dylite_assistant.mob.DyliteAssistantBizMobHelper", "doOnAssistantCloseEvent", "(Lcom/ss/android/ugc/aweme/dylite_assistant/model/DyliteAssistantModel;)V", "0");
        C1137850fbg.LIZJ("close");
        C1137850fbg.LIZLLL("close", (C1136690fZo) aCallableS412S0100000_25.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$47(ACallableS412S0100000_25 aCallableS412S0100000_25) {
        String str;
        String strLIZ;
        Integer numLIZLLL;
        String strLJ;
        Map<String, String> mapLIZIZ;
        String str2;
        String strLIZJ;
        int iIntValue;
        String strLIZ2;
        C1137850fbg.LIZJ++;
        C1136690fZo c1136690fZo = (C1136690fZo) aCallableS412S0100000_25.l0;
        Integer numLJII = c1136690fZo.LJII();
        AssistantGuideStyle assistantGuideStyle = AssistantGuideStyle.PENDANT_LOTTIE_GUIDE;
        int style = assistantGuideStyle.getStyle();
        String str3 = "pendant";
        if (numLJII != null && numLJII.intValue() == style) {
            str = "pendant";
        } else {
            IHomePageDLiteTabService iHomePageDLiteTabService = C1144030fle.LIZ;
            if (iHomePageDLiteTabService.isLuckyBagBottomEntrance()) {
                str = "bottom";
            } else if (!iHomePageDLiteTabService.isLuckyBagRightFirstEntrance()) {
                str = "";
            } else {
                str = "top_right";
            }
        }
        C1137050faO c1137050faOLJ = c1136690fZo.LJ();
        if (c1137050faOLJ != null) {
            strLIZ = c1137050faOLJ.LIZ();
        } else {
            strLIZ = null;
        }
        boolean zIsNonNullOrEmpty = StringUtilsKt.isNonNullOrEmpty(strLIZ);
        Integer numLJII2 = c1136690fZo.LJII();
        int style2 = assistantGuideStyle.getStyle();
        if (numLJII2 == null || numLJII2.intValue() != style2) {
            if (zIsNonNullOrEmpty) {
                str3 = "complex";
            } else {
                str3 = "simple";
            }
        }
        C1137940fbp c1137940fbpLJIIIIZZ = c1136690fZo.LJIIIIZZ();
        if (c1137940fbpLJIIIIZZ != null) {
            numLIZLLL = c1137940fbpLJIIIIZZ.LIZLLL();
        } else {
            numLIZLLL = null;
        }
        String strValueOf = String.valueOf(numLIZLLL);
        C1137940fbp c1137940fbpLJIIIIZZ2 = c1136690fZo.LJIIIIZZ();
        if (c1137940fbpLJIIIIZZ2 == null || (strLJ = c1137940fbpLJIIIIZZ2.LJ()) == null) {
            strLJ = "";
        }
        C1137940fbp c1137940fbpLJIIIIZZ3 = c1136690fZo.LJIIIIZZ();
        if (c1137940fbpLJIIIIZZ3 != null) {
            mapLIZIZ = c1137940fbpLJIIIIZZ3.LIZIZ();
        } else {
            mapLIZIZ = null;
        }
        String str4 = XTTLogIdInterceptor.a;
        if (str4 == null) {
            str4 = "";
        }
        if (!Intrinsics.areEqual(c1136690fZo.LJIILJJIL(), Boolean.TRUE)) {
            str2 = "";
        } else {
            str2 = "quit_retain_scene";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("position", str);
        eventMapBuilderNewBuilder.appendParam("type", str3);
        eventMapBuilderNewBuilder.appendParam("task_id", strValueOf);
        eventMapBuilderNewBuilder.appendParam("log_id", str4);
        eventMapBuilderNewBuilder.appendParam("task_name", strLJ);
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_EXTRA, mapLIZIZ);
        C1137920fbn c1137920fbnLJI = c1136690fZo.LJI();
        if (c1137920fbnLJI == null || (strLIZJ = c1137920fbnLJI.LIZJ()) == null) {
            strLIZJ = "";
        }
        eventMapBuilderNewBuilder.appendParam("main_text", strLIZJ);
        if (strLIZ == null) {
            strLIZ = "";
        }
        eventMapBuilderNewBuilder.appendParam("sec_text", strLIZ);
        Integer numLIZJ = c1136690fZo.LIZJ();
        if (numLIZJ != null) {
            iIntValue = numLIZJ.intValue();
        } else {
            iIntValue = 0;
        }
        eventMapBuilderNewBuilder.appendParam("version_id", String.valueOf(iIntValue));
        C1137920fbn c1137920fbnLJI2 = c1136690fZo.LJI();
        if (c1137920fbnLJI2 == null || (strLIZ2 = c1137920fbnLJI2.LIZ()) == null) {
            strLIZ2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("amount", strLIZ2);
        Map<String, String> mapLJIIIZ = c1136690fZo.LJIIIZ();
        if (mapLJIIIZ != null) {
            for (Map.Entry<String, String> entry : mapLJIIIZ.entrySet()) {
                if (entry.getKey().length() > 0) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (value == null) {
                        value = "";
                    }
                    eventMapBuilderNewBuilder.appendParam(key, value);
                }
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("luckybag_assistant_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dylite_assistant.mob.DyliteAssistantBizMobHelper", "com.ss.android.ugc.aweme.dylite_assistant.mob.DyliteAssistantBizMobHelper", "doOnAssistantShowEvent", "(Lcom/ss/android/ugc/aweme/dylite_assistant/model/DyliteAssistantModel;)V", "0");
        C1137850fbg.LIZJ("show");
        C1137850fbg.LIZLLL(null, (C1136690fZo) aCallableS412S0100000_25.l0);
        return Unit.INSTANCE;
    }

    public ACallableS412S0100000_25(Function0 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public ACallableS412S0100000_25(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public ACallableS412S0100000_25(Context context, BulletOptimizeConfig bulletOptimizeConfig, int i) {
        this.$t = i;
        this.l0 = bulletOptimizeConfig;
    }
}
