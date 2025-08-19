package X;

import com.bytedance.android.ug.expore.LowMauUserOptServiceImpl;
import com.bytedance.android.ug.expore.widget.TaskPageWidgetLegoTask;
import com.bytedance.android.ug.expore.widget.TaskPageWidgetServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.GameCenterServiceImpl;
import com.ss.android.ugc.aweme.LauncherTaskService;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.popview.forcelogin.FetchForceLoginConfigTask;
import com.ss.android.ugc.aweme.account.credential.component.FetchAccountCredentialLoadGuidePopLegoTask;
import com.ss.android.ugc.aweme.account.experiment.AccountOverseasEmailCodeLoginAbilityExperiment;
import com.ss.android.ugc.aweme.account.lego.AccountAppBootCntLoggerTask;
import com.ss.android.ugc.aweme.account.lego.AccountHighPriorityTask;
import com.ss.android.ugc.aweme.account.lego.FetchUserInfoRequest;
import com.ss.android.ugc.aweme.account.region.FetchOverseaLoginConfigTask;
import com.ss.android.ugc.aweme.account.ui.theme.FetchThemeConfigTask;
import com.ss.android.ugc.aweme.app.InitAllServiceDefaultImpl;
import com.ss.android.ugc.aweme.base.ui.anchor.AnchorsServiceImpl;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.IAntiAddictionLegoService;
import com.ss.android.ugc.aweme.compliance.protection.serviceimpl.AntiAddictionLegoService;
import com.ss.android.ugc.aweme.crossplatform.prefetch.HybridPrefetchTask;
import com.ss.android.ugc.aweme.degrade.experiment.AwemeLiveDegradeAB;
import com.ss.android.ugc.aweme.experiment.AnrLegoLockOptExperiment;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.switchnet.SwitchNetTask;
import com.ss.android.ugc.aweme.feed.viewholder.preload.LivePreviewPreloadTask;
import com.ss.android.ugc.aweme.feed.volume.PlaySmartVolumeTask;
import com.ss.android.ugc.aweme.homepage.tetris.task.MALegoTaskComponent;
import com.ss.android.ugc.aweme.homepage.tetris.task.UpdateDeviceScoreTask;
import com.ss.android.ugc.aweme.homepage.ui.toast.DmtToastMonitorTask;
import com.ss.android.ugc.aweme.homepage.ui.toast.ToastReplaceTask;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.legoImp.request.idle.LiveInitRequest;
import com.ss.android.ugc.aweme.legoImp.task.FastBootFinshTask;
import com.ss.android.ugc.aweme.legoImp.task.FeedSkipTask;
import com.ss.android.ugc.aweme.legoImp.task.InitCloudMessageTask;
import com.ss.android.ugc.aweme.legoImp.task.KitaTask;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.util.LivePluginPreloadTask;
import com.ss.android.ugc.aweme.main.smartclient.SmartClientLiteInitTask;
import com.ss.android.ugc.aweme.main.smartclient.SmartClientTask;
import com.ss.android.ugc.aweme.memory.MemoryStateTask;
import com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.requesttask.idle.AbSdkCommonRequest;
import com.ss.android.ugc.aweme.requesttask.idle.CheckOuterTestGuideRequest;
import com.ss.android.ugc.aweme.requesttask.normal.PlayableUploadThirdAppInfoRequest;
import com.ss.android.ugc.aweme.requesttask.sparse.LocalFeWsChannelCreateRequest;
import com.ss.android.ugc.aweme.service.UGHomepageService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.zlink.UGHomepageServiceImpl;
import com.ss.android.ugc.flow.api.IFlowBizService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j18, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1268950j18 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v140, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v154, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v156, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v169, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r4v0, types: [T, com.ss.android.ugc.aweme.lego.Lego$Transaction] */
    /* JADX WARN: Type inference failed for: r7v1, types: [T, kotlin.Unit] */
    public static Lego.Transaction LIZ(boolean z) {
        FetchOverseaLoginConfigTask fetchOverseaLoginConfigTask;
        UGHomepageService uGHomepageServiceLIZ;
        IAntiAddictionLegoService iAntiAddictionLegoServiceLIZIZ;
        FetchAccountCredentialLoadGuidePopLegoTask fetchAccountCredentialLoadGuidePopLegoTask;
        LegoTask legoTask;
        List<LegoComponent> listLLLLLJIL;
        T t2 = 0;
        t2 = 0;
        if (z) {
            MALegoTaskComponent.b = null;
        }
        if (MALegoTaskComponent.b == null) {
            ?? Transaction = Lego.INSTANCE.transaction("MainOnCreateBeforeSuper");
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                MALegoTaskComponent.a.getClass();
                IFlowBizService.Companion companion = IFlowBizService.Companion;
                boolean zLJIIL = companion.get().LJIIL();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#addFlowTask isFlowEnable: ");
                sb.append(zLJIIL);
                ALog.i("MALegoTaskComponent", StringBuilderCache.release(sb));
                if (zLJIIL) {
                    Transaction.add(companion.get().LJIIIZ());
                }
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            if (!((Boolean) AnrLegoLockOptExperiment.LIZ.getValue()).booleanValue()) {
                AccountProxyService.accountLegoTaskService().getClass();
                Transaction.add(new AccountHighPriorityTask());
            }
            AccountProxyService.accountLegoTaskService().getClass();
            FetchThemeConfigTask fetchThemeConfigTask = FetchThemeConfigTask.a;
            Intrinsics.checkNotNullExpressionValue(fetchThemeConfigTask, "fetchThemeConfigTask(...)");
            Transaction.add(fetchThemeConfigTask);
            AccountProxyService.accountLegoTaskService().getClass();
            FetchForceLoginConfigTask fetchForceLoginConfigTask = FetchForceLoginConfigTask.a;
            Intrinsics.checkNotNullExpressionValue(fetchForceLoginConfigTask, "fetchForceLoginConfigTask(...)");
            Transaction.add(fetchForceLoginConfigTask);
            AccountProxyService.accountLegoTaskService().getClass();
            if ((C797210V8y.LIZIZ.enable() || (((Boolean) AccountOverseasEmailCodeLoginAbilityExperiment.LIZ.getValue()).booleanValue() && !IPadCommonServiceDelegate.INSTANCE.isPad())) && (fetchOverseaLoginConfigTask = FetchOverseaLoginConfigTask.a) != null) {
                Transaction.add(fetchOverseaLoginConfigTask);
            }
            AccountProxyService.accountLegoTaskService().getClass();
            Transaction.add(new AccountAppBootCntLoggerTask());
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope2.getHasMatched()) {
                CallResult callResult2 = callScope2.getCallResult();
                C1BKR.LIZIZ.LJIIL(Transaction);
                callResult2.value = Unit.INSTANCE;
            }
            callScope2.getCallResult();
            IMLVideoChannelService.LIZ.getClass();
            C1268960j19.LIZ().LJJIIJZLJL(Transaction);
            CallScope callScope3 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope3.getHasMatched()) {
                CallResult callResult3 = callScope3.getCallResult();
                C1AI0.LIZIZ.addLearningCacheTask(Transaction);
                callResult3.value = Unit.INSTANCE;
            }
            callScope3.getCallResult();
            Transaction.add(LauncherTaskService.LJIIIIZZ().LIZ());
            Transaction.add(LauncherTaskService.LJIIIIZZ().LIZIZ());
            Transaction.add(LauncherTaskService.LJIIIIZZ().LIZJ());
            Transaction.add(LauncherTaskService.LJIIIIZZ().LJFF());
            Transaction.add(new HybridPrefetchTask());
            PoiServiceImpl.LLJJJJLIIL().LJIIZILJ(Transaction);
            Transaction.add(new SmartClientLiteInitTask());
            Transaction.add(new SmartClientTask());
            Transaction.add(FamiliarTabService.INSTANCE.cachePreloadService().LJII());
            CallScope callScope4 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope4.getHasMatched()) {
                CallResult callResult4 = callScope4.getCallResult();
                C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
                Transaction.add(c2401111IsM.LJJIIZI());
                Transaction.add(c2401111IsM.LJJIII());
                Transaction.add(c2401111IsM.LLFII());
                Transaction.add(c2401111IsM.LLLLLIL());
                Transaction.add(c2401111IsM.LJZI());
                Transaction.add(c2401111IsM.LJIILLIIL());
                Transaction.add(c2401111IsM.LLJJJJLIIL());
                callResult4.value = Transaction;
            }
            callScope4.getCallResult();
            Transaction.add(LauncherTaskService.LJIIIIZZ().LJII());
            Transaction.add(LauncherTaskService.LJIIIIZZ().LIZLLL());
            CallScope callScope5 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope5.getHasMatched()) {
                CallResult callResult5 = callScope5.getCallResult();
                Iterator<T> it = C2401111IsM.LIZIZ.LLJL().iterator();
                while (it.hasNext()) {
                    Transaction.add((LegoTask) it.next());
                }
                if (!AwemeLiveDegradeAB.LIZ("live_task_degrade")) {
                    LivePluginPreloadTask livePluginPreloadTaskLJJJJJ = LiveOuterService.LLLLLLIL().LJJJJJ();
                    Intrinsics.checkNotNullExpressionValue(livePluginPreloadTaskLJJJJJ, "provideLivePluginPreloadTask(...)");
                    Transaction.add(livePluginPreloadTaskLJJJJJ);
                }
                callResult5.value = Unit.INSTANCE;
            }
            callScope5.getCallResult();
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null && (listLLLLLJIL = iLiveOuterServiceLLLLLLIL.LLLLLJIL()) != null) {
                for (LegoComponent legoComponent : listLLLLLJIL) {
                    Intrinsics.checkNotNull(legoComponent);
                    Transaction.add(legoComponent);
                }
            }
            CallScope callScope6 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope6.getHasMatched()) {
                CallResult callResult6 = callScope6.getCallResult();
                Transaction.add(C2401111IsM.LIZIZ.LJJJJL());
                callResult6.value = Transaction;
            }
            callScope6.getCallResult();
            LegoTask initGameCenterTask = GameCenterServiceImpl.LIZIZ().getInitGameCenterTask();
            Intrinsics.checkNotNullExpressionValue(initGameCenterTask, "getInitGameCenterTask(...)");
            Transaction.add(initGameCenterTask);
            Iterator<T> it2 = C2397141Ilx.LIZIZ.LJJJJZ().iterator();
            while (it2.hasNext()) {
                Transaction.add((LegoComponent) it2.next());
            }
            Iterator<T> it3 = FamiliarTabService.INSTANCE.cachePreloadService().LJIIJJI().iterator();
            while (it3.hasNext()) {
                Transaction.add((LegoComponent) it3.next());
            }
            Transaction.add(new PlaySmartVolumeTask());
            Transaction.add(new KitaTask());
            InitCloudMessageTask initCloudMessageTaskLJIJJ = InitAllServiceDefaultImpl.LJJI().LJIJJ();
            Intrinsics.checkNotNullExpressionValue(initCloudMessageTaskLJIJJ, "getInitCloudMessageTask(...)");
            Transaction.add(initCloudMessageTaskLJIJJ);
            Transaction.add(new ToastReplaceTask());
            Transaction.add(new SwitchNetTask());
            AtomicBoolean atomicBoolean = DmtToastMonitorTask.a;
            if (LowMauUserOptServiceImpl.LJIIIIZZ().LJ()) {
                Transaction.add(new DmtToastMonitorTask());
            }
            if (!((Boolean) AnrLegoLockOptExperiment.LIZ.getValue()).booleanValue()) {
                Transaction.add(new MemoryStateTask());
            }
            LegoTask legoTaskLJ = C2319041FjH.LIZIZ.LJ();
            if (legoTaskLJ != null) {
                Transaction.add(legoTaskLJ);
            }
            CallScope callScope7 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult7 = callScope7.getCallResult();
            TaskPageWidgetLegoTask legoTask2 = TaskPageWidgetServiceImpl.LJFF().getLegoTask();
            if (legoTask2 != null) {
                Transaction.add(legoTask2);
            }
            ?? r7 = Unit.INSTANCE;
            callResult7.value = r7;
            callScope7.setHasMatched(true);
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope7.getHasMatched()) {
                callScope7.getCallResult().value = r7;
            }
            callScope7.getCallResult();
            CallScope callScope8 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope8.getHasMatched()) {
                CallResult callResult8 = callScope8.getCallResult();
                MALegoTaskComponent.a.getClass();
                IExternalService orNull = IExternalService.Companion.getOrNull();
                if (orNull != null) {
                    LegoComponent benchmarkInitComponent = orNull.benchmarkInitService().getBenchmarkInitComponent();
                    Transaction.add(benchmarkInitComponent);
                    if ((benchmarkInitComponent instanceof LegoTask) && (legoTask = (LegoTask) benchmarkInitComponent) != null) {
                        WorkType workTypeType = legoTask.type();
                        Intrinsics.checkNotNullExpressionValue(workTypeType, "type(...)");
                        Transaction.add(new UpdateDeviceScoreTask(workTypeType));
                    }
                }
                callResult8.value = r7;
            }
            callScope8.getCallResult();
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(UGHomepageService.class, false);
            if (serviceFromMap != null) {
                uGHomepageServiceLIZ = (UGHomepageService) serviceFromMap;
            } else {
                uGHomepageServiceLIZ = UGHomepageServiceImpl.LIZ();
            }
            Transaction.add(uGHomepageServiceLIZ.getZlinkInitRequest());
            AccountProxyService.accountLegoTaskService().getClass();
            Transaction.add(new FetchUserInfoRequest());
            CommentService.LIZ.getClass();
            Transaction.add(CommentServiceImpl.LLLL().LLLJ());
            Transaction.add(new AbSdkCommonRequest());
            Transaction.add(new PlayableUploadThirdAppInfoRequest());
            Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(IAntiAddictionLegoService.class, false);
            if (serviceFromMap2 != null) {
                iAntiAddictionLegoServiceLIZIZ = (IAntiAddictionLegoService) serviceFromMap2;
            } else {
                iAntiAddictionLegoServiceLIZIZ = AntiAddictionLegoService.LIZIZ();
            }
            Transaction.add(iAntiAddictionLegoServiceLIZIZ.LIZ());
            Transaction.add(new LocalFeWsChannelCreateRequest());
            if (!AwemeLiveDegradeAB.LIZ("live_task_degrade")) {
                LiveInitRequest liveInitRequestLLJILJILJ = LiveOuterService.LLLLLLIL().LLJILJILJ();
                Intrinsics.checkNotNullExpressionValue(liveInitRequestLLJILJILJ, "provideLiveInitRequest(...)");
                Transaction.add(liveInitRequestLLJILJILJ);
            }
            AccountProxyService.accountLegoTaskService().getClass();
            if (C01AN.LIZ && AccountProxyService.get().userService().isLogin() && (fetchAccountCredentialLoadGuidePopLegoTask = FetchAccountCredentialLoadGuidePopLegoTask.a) != null) {
                Transaction.add(fetchAccountCredentialLoadGuidePopLegoTask);
            }
            CallScope callScope9 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope9.getHasMatched()) {
                CallResult callResult9 = callScope9.getCallResult();
                ILiveOuterService iLiveOuterServiceLLLLLLIL2 = LiveOuterService.LLLLLLIL();
                if (iLiveOuterServiceLLLLLLIL2 != null) {
                    iLiveOuterServiceLLLLLLIL2.LJJJJIZL();
                    LivePreviewPreloadTask livePreviewPreloadTask = LivePreviewPreloadTask.a;
                    if (livePreviewPreloadTask != null) {
                        Transaction.add(livePreviewPreloadTask);
                        t2 = Transaction;
                    }
                }
                callResult9.value = t2;
            }
            callScope9.getCallResult();
            if (C1102470egc.LIZ.LIZIZ()) {
                Transaction.add(new FeedSkipTask());
            }
            Transaction.add(AnchorsServiceImpl.LIZ().getAnchorListRequest());
            Transaction.add(new CheckOuterTestGuideRequest());
            CallScope callScope10 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope10.getHasMatched()) {
                CallResult callResult10 = callScope10.getCallResult();
                C2401111IsM c2401111IsM2 = C2401111IsM.LIZIZ;
                Transaction.add(c2401111IsM2.LLLLILI());
                Transaction.add(c2401111IsM2.LJLZ());
                callResult10.value = Transaction;
            }
            callScope10.getCallResult();
            Transaction.add(new FastBootFinshTask());
            MALegoTaskComponent.b = Transaction;
            return Transaction;
        }
        Lego.Transaction transaction = MALegoTaskComponent.b;
        Intrinsics.checkNotNull(transaction);
        return transaction;
    }
}
