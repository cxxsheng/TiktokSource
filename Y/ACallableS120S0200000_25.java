package Y;

import X.AbstractC1107270eoM;
import X.C03UM;
import X.C1105470elS;
import X.C1106340emr;
import X.C1106490en6;
import X.C1125800fIF;
import X.C1125810fIG;
import X.C1125850fIK;
import X.C1125860fIL;
import X.C1125980fIX;
import X.C1126610fJY;
import X.C1135420fXl;
import X.C319080CVz;
import X.C779860Ubl;
import X.C856600XcF;
import X.InterfaceC1102410egW;
import X.InterfaceC1106330emq;
import X.InterfaceC1109000er9;
import X.InterfaceC784100Uib;
import Y.ACallableS29S0400000_25;
import android.content.Context;
import android.os.Handler;
import bolts.Task;
import com.bytedance.android.ug.legacy.bargain.BargainStartupDialogTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeServerTimeServiceImpl;
import com.ss.android.ugc.aweme.dylite_assistant.conflict.AssistantConflictImpl;
import com.ss.android.ugc.aweme.dylite_assistant.trigger.AssistantComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomCreatorCoinModule;
import com.ss.android.ugc.aweme.goldbooster_api.time.IServerTimeService;
import com.ss.android.ugc.aweme.lottie.LottieFileManager;
import com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskCacheImpl;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.coin.task.CoinTaskManager;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import com.ss.android.ugc.luckybird.api.ILuckybirdService;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant_base.dylite_video_task.DyliteVideoTaskViewDelegate;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhancePendantExperiment;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceVideoInfoManager;
import com.ss.android.ugc.pendant_base.enhance_pendant.feed.EnhancePendantComponent;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class ACallableS120S0200000_25 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    public static final Object call$6(ACallableS120S0200000_25 aCallableS120S0200000_25) {
        ((CoinShareManagerServiceImpl) aCallableS120S0200000_25.l0).onCoinFollowTaskSuccess((C1105470elS) aCallableS120S0200000_25.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS120S0200000_25 aCallableS120S0200000_25) {
        InterfaceC1109000er9 interfaceC1109000er9 = ((BargainStartupDialogTask) aCallableS120S0200000_25.l0).g;
        if (interfaceC1109000er9 == null) {
            ((C856600XcF) aCallableS120S0200000_25.l1).LIZJ();
            return null;
        }
        interfaceC1109000er9.LJ((C856600XcF) aCallableS120S0200000_25.l1);
        return null;
    }

    public static final Object call$1(ACallableS120S0200000_25 aCallableS120S0200000_25) {
        final Pair<Boolean, String> pairLIZLLL;
        AssistantComponent assistantComponent = (AssistantComponent) aCallableS120S0200000_25.l0;
        AssistantConflictImpl assistantConflictImpl = assistantComponent.j;
        if (assistantConflictImpl != null) {
            pairLIZLLL = assistantConflictImpl.LIZLLL(assistantComponent.a);
        } else {
            pairLIZLLL = null;
        }
        Handler handler = (Handler) ((AssistantComponent) aCallableS120S0200000_25.l0).f9650t.getValue();
        final Function1 function1 = (Function1) aCallableS120S0200000_25.l1;
        return Boolean.valueOf(handler.post(new Runnable() { // from class: X.01U6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                function1.invoke(pairLIZLLL);
            }
        }));
    }

    public static final Object call$2(ACallableS120S0200000_25 aCallableS120S0200000_25) {
        ((FeedBottomCreatorCoinModule) aCallableS120S0200000_25.l0).getUiManager().setVisibility(FeedBottomCreatorCoinModule.class, 8);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getBottomBarInPublishedVideos failed: ");
        sb.append((Exception) aCallableS120S0200000_25.l1);
        ALog.e("CreatorFCoin", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS120S0200000_25 aCallableS120S0200000_25) {
        String strLJ = ((C1125850fIK) aCallableS120S0200000_25.l0).LJ();
        String str = "";
        if (strLJ == null) {
            strLJ = "";
        }
        String strLIZJ = ((C1125850fIK) aCallableS120S0200000_25.l0).LIZJ();
        if (strLIZJ != null) {
            str = strLIZJ;
        }
        new LottieFileManager("dy_big_award_lottie", strLJ, str).LJIIJ((Context) aCallableS120S0200000_25.l1, AFLambdaS353S0000000_1.get$arr$(463));
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS120S0200000_25 aCallableS120S0200000_25) {
        Function0 function0 = (Function0) aCallableS120S0200000_25.l0;
        if (function0 != null) {
            function0.invoke();
        }
        CoinTaskManager coinTaskManager = (CoinTaskManager) aCallableS120S0200000_25.l1;
        CoinTaskManager.LIZIZ(coinTaskManager, false, new ALambdaS909S0100000_25(coinTaskManager, 254), 15);
        AbstractC1107270eoM abstractC1107270eoM = ((CoinTaskManager) aCallableS120S0200000_25.l1).b;
        if (abstractC1107270eoM != null) {
            abstractC1107270eoM.a = false;
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS120S0200000_25 aCallableS120S0200000_25) {
        int iLIZJ;
        final C1126610fJY c1126610fJY = (C1126610fJY) aCallableS120S0200000_25.l0;
        final C1125800fIF c1125800fIF = (C1125800fIF) aCallableS120S0200000_25.l1;
        c1126610fJY.getClass();
        if (C03UM.LIZ(1, "key_big_award_daily_task_finished")) {
            C1125860fIL c1125860fILLIZLLL = c1125800fIF.LIZLLL();
            if (c1125860fILLIZLLL != null) {
                iLIZJ = c1125860fILLIZLLL.LIZJ();
            } else {
                iLIZJ = 0;
            }
            c1126610fJY.LIZ.LIZ(new C1125810fIG(2, c1125800fIF, "", c1125860fILLIZLLL, "finish_all_task", 8));
            ((Handler) c1126610fJY.LIZJ.getValue()).postDelayed(new Runnable() { // from class: X.0fJe
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c1126610fJY.LIZ.LIZ(new C1125810fIG(6, c1125800fIF, "", (C1125860fIL) null, (String) null, 8));
                }
            }, iLIZJ * 1000);
        } else {
            c1126610fJY.LIZ.LIZ(new C1125810fIG(6, c1125800fIF, "", (C1125860fIL) null, (String) null, 8));
        }
        return Unit.INSTANCE;
    }

    public static final Object call$8(ACallableS120S0200000_25 aCallableS120S0200000_25) {
        ArrayList arrayList = new ArrayList();
        EnhancePendantComponent enhancePendantComponent = (EnhancePendantComponent) aCallableS120S0200000_25.l0;
        List list = (List) aCallableS120S0200000_25.l1;
        String requestId = enhancePendantComponent.j;
        int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(list);
        while (true) {
            if (-1 >= lastIndex) {
                break;
            }
            if (((Aweme) list.get(lastIndex)).getRequestId() != null && !((Aweme) list.get(lastIndex)).getRequestId().equals("")) {
                if (!Intrinsics.areEqual(((Aweme) list.get(lastIndex)).getRequestId(), enhancePendantComponent.j)) {
                    requestId = ((Aweme) list.get(lastIndex)).getRequestId();
                    arrayList.add(list.get(lastIndex));
                } else {
                    enhancePendantComponent.j = requestId;
                    break;
                }
            }
            lastIndex--;
        }
        if (EnhancePendantExperiment.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EnhancePendantComponent, handleLoadMore listsize=");
            sb.append(arrayList.size());
            C1135420fXl.LIZ(StringBuilderCache.release(sb));
            EnhanceVideoInfoManager.LIZIZ(arrayList);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$7(ACallableS120S0200000_25 aCallableS120S0200000_25) {
        String strLIZIZ;
        String strLIZJ;
        int iIntValue;
        long jLongValue;
        long jLJIIIIZZ;
        long jLongValue2;
        int i;
        C319080CVz c319080CVzLJ;
        C319080CVz c319080CVzLJ2;
        C319080CVz c319080CVzLJ3;
        String taskKey;
        String taskKey2;
        Long l;
        Integer numLIZ = null;
        if (DyliteVideoTaskViewDelegate.curTask != null && DyliteVideoTaskViewDelegate.curTaskListener != null) {
            InterfaceC1102410egW interfaceC1102410egW = DyliteVideoTaskViewDelegate.curTask;
            if (interfaceC1102410egW != null) {
                taskKey = interfaceC1102410egW.getTaskKey();
            } else {
                taskKey = null;
            }
            if (!Intrinsics.areEqual(taskKey, ((InterfaceC1102410egW) aCallableS120S0200000_25.l0).getTaskKey())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("old task is replaced, old=");
                InterfaceC1102410egW interfaceC1102410egW2 = DyliteVideoTaskViewDelegate.curTask;
                if (interfaceC1102410egW2 != null) {
                    taskKey2 = interfaceC1102410egW2.getTaskKey();
                } else {
                    taskKey2 = null;
                }
                sb.append(taskKey2);
                sb.append(", new=");
                sb.append(((InterfaceC1102410egW) aCallableS120S0200000_25.l0).getTaskKey());
                sb.append(", time=");
                IServerTimeService iServerTimeServiceLIZJ = DowngradeServerTimeServiceImpl.LIZJ();
                if (iServerTimeServiceLIZJ != null) {
                    iServerTimeServiceLIZJ.getServerTime();
                    l = 0L;
                } else {
                    l = null;
                }
                sb.append(l);
                C779860Ubl.LIZLLL("DyliteVideoTaskView", StringBuilderCache.release(sb));
                ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
                InterfaceC1102410egW interfaceC1102410egW3 = DyliteVideoTaskViewDelegate.curTask;
                Intrinsics.checkNotNull(interfaceC1102410egW3);
                InterfaceC784100Uib interfaceC784100Uib = DyliteVideoTaskViewDelegate.curTaskListener;
                Intrinsics.checkNotNull(interfaceC784100Uib);
                iTaskServiceLJJII.LJIJI(interfaceC1102410egW3, interfaceC784100Uib);
                if (LuckyBirdServiceImpl.LIZ().LJIJJLI()) {
                    InterfaceC1106330emq interfaceC1106330emq = (InterfaceC1106330emq) GoldPendantService.INSTANCE.query(InterfaceC1106330emq.class);
                    if (interfaceC1106330emq != null) {
                        interfaceC1106330emq.LLILL();
                    }
                } else {
                    ILuckybirdService iLuckybirdServiceLIZ = LuckyBirdServiceImpl.LIZ();
                    if (iLuckybirdServiceLIZ != null) {
                        iLuckybirdServiceLIZ.LJ();
                        C1125980fIX.LIZ.LIZJ();
                    }
                }
            }
        }
        final InterfaceC1102410egW interfaceC1102410egW4 = (InterfaceC1102410egW) aCallableS120S0200000_25.l0;
        DyliteVideoTaskViewDelegate.curTask = interfaceC1102410egW4;
        DyliteVideoTaskViewDelegate.curTaskListener = new InterfaceC784100Uib() { // from class: X.0ei2
            @Override // X.InterfaceC784100Uib
            public final void LIZ(ITask.State originState, ITask.State destState) {
                Intrinsics.checkNotNullParameter(originState, "originState");
                Intrinsics.checkNotNullParameter(destState, "destState");
                Task.call(new ACallableS29S0400000_25(destState, this, interfaceC1102410egW4, originState, 3), Task.UI_THREAD_EXECUTOR);
            }
        };
        C1106490en6 c1106490en6LIZLLL = interfaceC1102410egW4.LIZLLL().LIZLLL();
        if (c1106490en6LIZLLL != null && (c319080CVzLJ3 = c1106490en6LIZLLL.LJ()) != null) {
            strLIZIZ = c319080CVzLJ3.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        C1106490en6 c1106490en6LIZLLL2 = ((InterfaceC1102410egW) aCallableS120S0200000_25.l0).LIZLLL().LIZLLL();
        if (c1106490en6LIZLLL2 != null && (c319080CVzLJ2 = c1106490en6LIZLLL2.LJ()) != null) {
            strLIZJ = c319080CVzLJ2.LIZJ();
        } else {
            strLIZJ = null;
        }
        C1106490en6 c1106490en6LIZLLL3 = ((InterfaceC1102410egW) aCallableS120S0200000_25.l0).LIZLLL().LIZLLL();
        if (c1106490en6LIZLLL3 != null && (c319080CVzLJ = c1106490en6LIZLLL3.LJ()) != null) {
            numLIZ = c319080CVzLJ.LIZ();
        }
        ((DyliteVideoTaskViewDelegate) aCallableS120S0200000_25.l1).taskProgressReporter = new C1106340emr(strLIZIZ, strLIZJ);
        DyliteVideoTaskViewDelegate dyliteVideoTaskViewDelegate = (DyliteVideoTaskViewDelegate) aCallableS120S0200000_25.l1;
        boolean z = false;
        boolean z2 = false;
        z = false;
        if (numLIZ != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 0;
        }
        dyliteVideoTaskViewDelegate.pollingDurationMs = Long.valueOf(iIntValue * 1000);
        if (((InterfaceC1102410egW) aCallableS120S0200000_25.l0).LIZJ() && ((InterfaceC1102410egW) aCallableS120S0200000_25.l0).LJIIIIZZ() > 0) {
            jLJIIIIZZ = ((InterfaceC1102410egW) aCallableS120S0200000_25.l0).LJIIIIZZ();
        } else {
            Long lLIZJ = ((InterfaceC1102410egW) aCallableS120S0200000_25.l0).LIZLLL().LIZJ();
            if (lLIZJ != null) {
                jLongValue = lLIZJ.longValue();
            } else {
                jLongValue = 0;
            }
            jLJIIIIZZ = jLongValue * 1000;
        }
        Long lLIZJ2 = ((InterfaceC1102410egW) aCallableS120S0200000_25.l0).LIZLLL().LIZJ();
        if (lLIZJ2 != null) {
            jLongValue2 = lLIZJ2.longValue();
        } else {
            jLongValue2 = 0;
        }
        long j = jLongValue2 * 1000;
        Long l2 = ((DyliteVideoTaskViewDelegate) aCallableS120S0200000_25.l1).pollingDurationMs;
        if (l2 != null && l2.longValue() > 0) {
            long j2 = j - jLJIIIIZZ;
            ((DyliteVideoTaskViewDelegate) aCallableS120S0200000_25.l1).lastReportProgress = j2 - (j2 % l2.longValue());
        }
        ITaskService iTaskServiceLJJII2 = TaskServiceImpl.LJJII();
        InterfaceC1102410egW interfaceC1102410egW5 = (InterfaceC1102410egW) aCallableS120S0200000_25.l0;
        InterfaceC784100Uib interfaceC784100Uib2 = DyliteVideoTaskViewDelegate.curTaskListener;
        Intrinsics.checkNotNull(interfaceC784100Uib2);
        iTaskServiceLJJII2.LJIIJJI(interfaceC1102410egW5, interfaceC784100Uib2);
        if (LuckyBirdServiceImpl.LIZ().LJIJJLI()) {
            InterfaceC1106330emq interfaceC1106330emq2 = (InterfaceC1106330emq) GoldPendantService.INSTANCE.query(InterfaceC1106330emq.class);
            if (interfaceC1106330emq2 != null) {
                z2 = true;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("dyliteVideoTaskManager.isPendantCreate=");
            sb2.append(z2);
            ALog.i("DyliteVideoTaskView", StringBuilderCache.release(sb2));
            i = z2;
            if (interfaceC1106330emq2 != null) {
                interfaceC1106330emq2.LLILLJJLI((InterfaceC1102410egW) aCallableS120S0200000_25.l0);
                i = z2;
            }
        } else {
            ILuckybirdService iLuckybirdServiceLIZ2 = LuckyBirdServiceImpl.LIZ();
            if (iLuckybirdServiceLIZ2 != null && iLuckybirdServiceLIZ2.LJIIIZ()) {
                z = true;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("luckybirdService.isPendantCreate=");
            sb3.append(z);
            ALog.i("DyliteVideoTaskView", StringBuilderCache.release(sb3));
            i = z;
            if (iLuckybirdServiceLIZ2 != null) {
                iLuckybirdServiceLIZ2.LJ();
                C1125980fIX.LIZ.LJ((InterfaceC1102410egW) aCallableS120S0200000_25.l0);
                i = z;
            }
        }
        VideoTaskCacheImpl.LIZ.getClass();
        VideoTaskCacheImpl.LJII();
        String taskKey3 = ((InterfaceC1102410egW) aCallableS120S0200000_25.l0).getTaskKey();
        String strLIZLLL = ((InterfaceC1102410egW) aCallableS120S0200000_25.l0).LJII().LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        boolean zLIZJ = ((InterfaceC1102410egW) aCallableS120S0200000_25.l0).LIZJ();
        Intrinsics.checkNotNullParameter(taskKey3, "taskKey");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("task_key", taskKey3);
        eventMapBuilderNewBuilder.appendParam("activity_id", strLIZLLL);
        eventMapBuilderNewBuilder.appendParam("is_from_cache", zLIZJ ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_new_pendant", !LuckyBirdServiceImpl.LIZ().LJIJJLI() ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_pendant_create", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_video_task_create", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.pendant_base.dylite_video_task.DyliteVideoTaskTechAppLog", "com.ss.android.ugc.pendant_base.dylite_video_task.DyliteVideoTaskTechAppLog", "mobTaskCreate", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "0");
        return Unit.INSTANCE;
    }

    public ACallableS120S0200000_25(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
