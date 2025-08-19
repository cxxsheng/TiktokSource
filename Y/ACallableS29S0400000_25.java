package Y;

import X.C1102600egp;
import X.C1102620egr;
import X.C1102690egy;
import X.C1103350ei2;
import X.C1103550eiM;
import X.C1103920eix;
import X.C1106490en6;
import X.C1125850fIK;
import X.C1125980fIX;
import X.C779860Ubl;
import X.InterfaceC1102410egW;
import X.InterfaceC1106330emq;
import android.content.Context;
import android.widget.RemoteViews;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lottie.LottieFileManager;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.campaign.coin.task.common.EmptyTaskException;
import com.ss.android.ugc.campaign.coin.task.digg.CoinCollectFriendDiggTaskConnector;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.luckybird.api.ILuckybirdService;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant_base.dylite_video_task.DyliteVideoTaskViewDelegate;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS248S0300000_25;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class ACallableS29S0400000_25 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS29S0400000_25 aCallableS29S0400000_25) {
        String strLJ = ((C1125850fIK) aCallableS29S0400000_25.l0).LJ();
        if (strLJ == null) {
            strLJ = "";
        }
        String strLIZJ = ((C1125850fIK) aCallableS29S0400000_25.l0).LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        LottieFileManager lottieFileManager = new LottieFileManager("dy_big_award_lottie", strLJ, strLIZJ);
        Context context = (Context) aCallableS29S0400000_25.l1;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) aCallableS29S0400000_25.l2;
        String strLIZJ2 = ((C1125850fIK) aCallableS29S0400000_25.l0).LIZJ();
        if (strLIZJ2 == null) {
            strLIZJ2 = "";
        }
        lottieFileManager.LIZIZ(context, lottieAnimationView, "data.json", strLIZJ2, new ALambdaS248S0300000_25((C1125850fIK) aCallableS29S0400000_25.l0, (C1125850fIK) aCallableS29S0400000_25.l2, (LottieAnimationView) aCallableS29S0400000_25.l3, (Function1<? super Boolean, Unit>) 18));
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS29S0400000_25 aCallableS29S0400000_25) {
        if (((C1102620egr) aCallableS29S0400000_25.l0).LJI) {
            C1102620egr c1102620egr = (C1102620egr) aCallableS29S0400000_25.l0;
            CoinCollectFriendDiggTaskConnector coinCollectFriendDiggTaskConnector = c1102620egr.LJFF;
            if (coinCollectFriendDiggTaskConnector != null) {
                coinCollectFriendDiggTaskConnector.LIZ((C1102600egp) aCallableS29S0400000_25.l1, new ALambdaS498S0200000_25((Function2) aCallableS29S0400000_25.l3, (Function2<? super C1102690egy, ? super Boolean, Unit>) c1102620egr, (C1102620egr) 64), false, new ALambdaS909S0100000_25((Function1) aCallableS29S0400000_25.l2, (Function1<? super RemoteViews, Unit>) 257));
                return Unit.INSTANCE;
            }
            return null;
        }
        CampaignLogger.INSTANCE.e("CoinFriendDiggTaskManager", "onFailed FRIEND_DIGG_TASK_ID");
        Function1 function1 = (Function1) aCallableS29S0400000_25.l2;
        if (function1 != null) {
            function1.invoke(new EmptyTaskException("collect_friend_like"));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$2(ACallableS29S0400000_25 aCallableS29S0400000_25) {
        C1102620egr c1102620egr;
        CoinCollectFriendDiggTaskConnector coinCollectFriendDiggTaskConnector;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Task.callInBackground diggTaskEnabled ");
        sb.append(((C1102620egr) aCallableS29S0400000_25.l0).LJI);
        campaignLogger.d("CoinFriendDiggTaskManager", StringBuilderCache.release(sb));
        if (((C1102620egr) aCallableS29S0400000_25.l0).LJI && (coinCollectFriendDiggTaskConnector = (c1102620egr = (C1102620egr) aCallableS29S0400000_25.l0).LJFF) != null) {
            coinCollectFriendDiggTaskConnector.LIZIZ((C1102600egp) aCallableS29S0400000_25.l1, new ALambdaS498S0200000_25(c1102620egr, (C1102620egr) aCallableS29S0400000_25.l2, (Function1<? super C1102690egy, Unit>) 65), false, new ALambdaS909S0100000_25((Function1) aCallableS29S0400000_25.l3, (Function1<? super RemoteViews, Unit>) 258));
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS29S0400000_25 aCallableS29S0400000_25) {
        String taskKey;
        String taskKey2;
        Integer numLJFF;
        Integer numValueOf;
        Map<String, String> mapLIZLLL;
        List<Integer> listLJII;
        Set<Map.Entry<String, String>> setEntrySet;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTaskStateChange, curTask=");
        InterfaceC1102410egW interfaceC1102410egW = DyliteVideoTaskViewDelegate.curTask;
        Integer numLJFF2 = null;
        if (interfaceC1102410egW != null) {
            taskKey = interfaceC1102410egW.getTaskKey();
        } else {
            taskKey = null;
        }
        sb.append(taskKey);
        sb.append(", task=");
        sb.append(((InterfaceC1102410egW) aCallableS29S0400000_25.l0).getTaskKey());
        C779860Ubl.LIZJ("DyliteVideoTaskView", StringBuilderCache.release(sb));
        InterfaceC1102410egW interfaceC1102410egW2 = DyliteVideoTaskViewDelegate.curTask;
        if (interfaceC1102410egW2 != null) {
            taskKey2 = interfaceC1102410egW2.getTaskKey();
        } else {
            taskKey2 = null;
        }
        if (Intrinsics.areEqual(taskKey2, ((InterfaceC1102410egW) aCallableS29S0400000_25.l0).getTaskKey())) {
            ITask.State state = (ITask.State) aCallableS29S0400000_25.l1;
            ITask.State state2 = ITask.State.ERROR;
            if (state == state2 || state == ITask.State.SUBMITTED) {
                TaskServiceImpl.LJJII().LJIJI((InterfaceC1102410egW) aCallableS29S0400000_25.l0, (C1103350ei2) aCallableS29S0400000_25.l2);
                DyliteVideoTaskViewDelegate.curTask = null;
                DyliteVideoTaskViewDelegate.curTaskListener = null;
            }
            if (((ITask.State) aCallableS29S0400000_25.l1) == state2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onError, originState=");
                sb2.append((ITask.State) aCallableS29S0400000_25.l3);
                sb2.append(", destState=");
                sb2.append((ITask.State) aCallableS29S0400000_25.l1);
                C779860Ubl.LIZIZ("DyliteVideoTaskView", StringBuilderCache.release(sb2));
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
            if (((ITask.State) aCallableS29S0400000_25.l1) == ITask.State.SUBMITTED) {
                C779860Ubl.LIZJ("DyliteVideoTaskView", "taskFinish, try start next task");
                String strLJI = ((InterfaceC1102410egW) aCallableS29S0400000_25.l0).LJII().LJI();
                String str = "";
                if (strLJI == null) {
                    strLJI = "";
                }
                C1106490en6 c1106490en6LIZLLL = ((InterfaceC1102410egW) aCallableS29S0400000_25.l0).LIZLLL().LIZLLL();
                if (c1106490en6LIZLLL != null) {
                    numLJFF = c1106490en6LIZLLL.LJFF();
                } else {
                    numLJFF = null;
                }
                Long lLIZJ = ((InterfaceC1102410egW) aCallableS29S0400000_25.l0).LIZLLL().LIZJ();
                if (lLIZJ != null) {
                    numValueOf = Integer.valueOf((int) lLIZJ.longValue());
                } else {
                    numValueOf = null;
                }
                C1106490en6 c1106490en6LIZLLL2 = ((InterfaceC1102410egW) aCallableS29S0400000_25.l0).LIZLLL().LIZLLL();
                if (c1106490en6LIZLLL2 != null) {
                    mapLIZLLL = c1106490en6LIZLLL2.LIZLLL();
                } else {
                    mapLIZLLL = null;
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("campaign_task_id", strLJI);
                eventMapBuilderNewBuilder.appendParam("stage", numLJFF);
                eventMapBuilderNewBuilder.appendParam("duration", numValueOf);
                if (mapLIZLLL != null && (setEntrySet = mapLIZLLL.entrySet()) != null) {
                    Iterator<T> it = setEntrySet.iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        String str2 = (String) entry.getKey();
                        String str3 = (String) entry.getValue();
                        if (str2.length() > 0 && str3.length() > 0) {
                            eventMapBuilderNewBuilder.appendParam(str2, str3);
                        }
                    }
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("micro_game_watch_video_task_exit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.pendant_base.dylite_video_task.DyliteVideoTaskAppLog", "com.ss.android.ugc.pendant_base.dylite_video_task.DyliteVideoTaskAppLog", "mobTaskExit", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/Map;)V", "0");
                C1106490en6 c1106490en6LIZLLL3 = ((InterfaceC1102410egW) aCallableS29S0400000_25.l0).LIZLLL().LIZLLL();
                if (c1106490en6LIZLLL3 != null) {
                    listLJII = c1106490en6LIZLLL3.LJII();
                } else {
                    listLJII = null;
                }
                C1106490en6 c1106490en6LIZLLL4 = ((InterfaceC1102410egW) aCallableS29S0400000_25.l0).LIZLLL().LIZLLL();
                if (c1106490en6LIZLLL4 != null) {
                    numLJFF2 = c1106490en6LIZLLL4.LJFF();
                }
                if (listLJII != null && (!listLJII.isEmpty()) && numLJFF2 != null && CollectionsKt__CollectionsKt.getIndices(listLJII).contains(numLJFF2.intValue())) {
                    int iIntValue = listLJII.get(numLJFF2.intValue()).intValue();
                    int iIntValue2 = numLJFF2.intValue() + 1;
                    C1103550eiM c1103550eiMLIZLLL = ((InterfaceC1102410egW) aCallableS29S0400000_25.l0).LIZLLL();
                    c1103550eiMLIZLLL.LJIJJLI(Long.valueOf(iIntValue));
                    C1106490en6 c1106490en6LIZLLL5 = c1103550eiMLIZLLL.LIZLLL();
                    if (c1106490en6LIZLLL5 != null) {
                        c1106490en6LIZLLL5.LJIIIIZZ(Integer.valueOf(iIntValue2));
                    }
                    C1103920eix c1103920eixLIZ = C1103920eix.LIZ(((InterfaceC1102410egW) aCallableS29S0400000_25.l0).LJII());
                    c1103920eixLIZ.LJIIJ(c1103550eiMLIZLLL);
                    if (LuckyBirdServiceImpl.LIZ().LJIJJLI()) {
                        InterfaceC1106330emq interfaceC1106330emq2 = (InterfaceC1106330emq) GoldPendantService.INSTANCE.query(InterfaceC1106330emq.class);
                        if (interfaceC1106330emq2 != null) {
                            interfaceC1106330emq2.LLJLL(GsonUtil.toJson(c1103920eixLIZ));
                        }
                    } else {
                        LuckyBirdServiceImpl.LIZ().LJ();
                        C1125980fIX.LIZ.LJI(GsonUtil.toJson(c1103920eixLIZ));
                    }
                } else if (LuckyBirdServiceImpl.LIZ().LJIJJLI()) {
                    InterfaceC1106330emq interfaceC1106330emq3 = (InterfaceC1106330emq) GoldPendantService.INSTANCE.query(InterfaceC1106330emq.class);
                    if (interfaceC1106330emq3 != null) {
                        interfaceC1106330emq3.LLIL();
                    }
                } else {
                    LuckyBirdServiceImpl.LIZ().LJ();
                    C1125980fIX.LIZ.LJFF();
                }
                String taskKey3 = ((InterfaceC1102410egW) aCallableS29S0400000_25.l0).getTaskKey();
                String strLIZLLL = ((InterfaceC1102410egW) aCallableS29S0400000_25.l0).LJII().LIZLLL();
                if (strLIZLLL != null) {
                    str = strLIZLLL;
                }
                boolean zLIZJ = ((InterfaceC1102410egW) aCallableS29S0400000_25.l0).LIZJ();
                Intrinsics.checkNotNullParameter(taskKey3, "taskKey");
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("task_key", taskKey3);
                eventMapBuilderNewBuilder2.appendParam("activity_id", str);
                eventMapBuilderNewBuilder2.appendParam("is_from_cache", zLIZJ ? 1 : 0);
                eventMapBuilderNewBuilder2.appendParam("is_new_pendant", !LuckyBirdServiceImpl.LIZ().LJIJJLI() ? 1 : 0);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_video_task_finish", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.pendant_base.dylite_video_task.DyliteVideoTaskTechAppLog", "com.ss.android.ugc.pendant_base.dylite_video_task.DyliteVideoTaskTechAppLog", "mobTaskFinish", "(Ljava/lang/String;Ljava/lang/String;Z)V", "0");
            }
        }
        return Unit.INSTANCE;
    }

    public ACallableS29S0400000_25(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj3;
        this.l1 = obj;
        this.l2 = obj2;
        this.l3 = obj4;
    }
}
