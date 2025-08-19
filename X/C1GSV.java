package X;

import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.poi.PoiLiveServiceDelegate;
import com.ss.android.ugc.aweme.poi.virgo.TaskStatusAction;
import com.ss.android.ugc.aweme.poi.virgo.VirgoStrategyType;
import com.ss.android.ugc.aweme.poi.virgo.model.Scheduled;
import com.ss.android.ugc.aweme.virgo.VirgoServiceImpl;
import com.ss.android.ugc.aweme.virgo.biz.Rule;
import com.ss.android.ugc.aweme.virgo.biz.Strategy;
import com.ss.android.ugc.aweme.virgo.biz.Task;
import com.ss.android.ugc.aweme.virgo.biz.Timing;
import com.ss.android.ugc.aweme.virgo.biz.platform.PlatformManager;
import com.ss.android.ugc.aweme.virgo.tasker.TaskManagerImpl;
import com.ss.android.ugc.aweme.virgo.tasker.config.Stage;
import com.ss.android.ugc.aweme.virgo.tasker.utils.TaskerTrackManager;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS63S1000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.1GSV, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GSV {
    public static IStrategyService LIZ;
    public static final Map<String, List<InterfaceC2336721GSd>> LIZIZ = new LinkedHashMap();

    /* JADX WARN: Type inference failed for: r0v19, types: [X.1GSc] */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.1GSW] */
    public static void LIZIZ() {
        ?? r4 = new Object() { // from class: X.1GSW
            public final List<C0JXZ> LIZIZ() {
                ArrayList arrayList = new ArrayList();
                for (Object obj : PoiLiveServiceDelegate.LJIL().LJIJ()) {
                    if (obj instanceof C0JXZ) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }

            public final void LIZ(C2336711GSc iEventTrigger) {
                Intrinsics.checkNotNullParameter(iEventTrigger, "iEventTrigger");
                PoiLiveServiceDelegate.LJIL().LJIIJJI(iEventTrigger);
            }
        };
        try {
            if (!TaskManagerImpl.LJI) {
                r4.LIZ(new InterfaceC2336921GSx() { // from class: X.1GSc
                    @Override // X.InterfaceC2336921GSx
                    public final void LIZ(C20300514Oq section) {
                        String strJoinToString$default;
                        String strJoinToString$default2;
                        String str;
                        List<InterfaceC2336721GSd> listLIZ;
                        Intrinsics.checkNotNullParameter(section, "section");
                        TaskManagerImpl.LJFF = section;
                        Stage stage = TaskManagerImpl.LIZIZ.get(section.LIZ);
                        if (stage != null) {
                            for (InterfaceC2336721GSd interfaceC2336721GSd : stage.LIZ()) {
                                ThreadUtils.LIZJ(interfaceC2336721GSd.LIZ(), new RunnableC2336781GSj(interfaceC2336721GSd));
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Trigger: ");
                        sb.append(section.LIZ);
                        sb.append(" ---> ready_to_run: ");
                        Stage stage2 = TaskManagerImpl.LIZIZ.get(section.LIZ);
                        String str2 = null;
                        if (stage2 != null && (listLIZ = stage2.LIZ()) != null) {
                            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listLIZ, null, null, null, 0, null, null, 63, null);
                        } else {
                            strJoinToString$default = null;
                        }
                        sb.append(strJoinToString$default);
                        sb.append(" ---> ready_clean: ");
                        ConcurrentHashMap<String, Stage> concurrentHashMap = TaskManagerImpl.LIZJ;
                        Stage stage3 = concurrentHashMap.get(section.LIZ);
                        if (stage3 != null) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.addAll(stage3.LIZ);
                            strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null);
                        } else {
                            strJoinToString$default2 = null;
                        }
                        sb.append(strJoinToString$default2);
                        TaskerTrackManager.LIZ("tasker_module", StringBuilderCache.release(sb), null);
                        C20300514Oq c20300514Oq = TaskManagerImpl.LJFF;
                        if (c20300514Oq != null) {
                            str2 = c20300514Oq.LIZ;
                        }
                        Stage stage4 = (Stage) TypeIntrinsics.asMutableMap(concurrentHashMap).remove(str2);
                        if (stage4 != null) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.addAll(stage4.LIZ);
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                InterfaceC2336721GSd interfaceC2336721GSd2 = (InterfaceC2336721GSd) it.next();
                                stage4.LIZIZ(interfaceC2336721GSd2);
                                Stage stage5 = TaskManagerImpl.LIZIZ.get(interfaceC2336721GSd2.LIZIZ().LIZ);
                                if (stage5 != null) {
                                    stage5.LIZIZ(interfaceC2336721GSd2);
                                }
                                Pair[] pairArr = new Pair[1];
                                if (Intrinsics.areEqual(str2, interfaceC2336721GSd2.LJFF().LIZ)) {
                                    str = "discard_by_invalid_section";
                                } else {
                                    str = "discard_by_reset_delay";
                                }
                                pairArr[0] = TuplesKt.to("discard_tag", str);
                                interfaceC2336721GSd2.LJ(TaskStatusAction.DISCARD, MapsKt__MapsKt.mutableMapOf(pairArr));
                            }
                        }
                    }
                });
                ArrayList arrayList = (ArrayList) TaskManagerImpl.LIZLLL;
                arrayList.add(TaskManagerImpl.LJ);
                arrayList.addAll(r4.LIZIZ());
                TaskManagerImpl.LJI = true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vir.tas47.tas48", "in", "java/lang/Exception", ProfileManager.VERSION);
            TaskerTrackManager.LIZJ(e, "init_tasker");
            TaskManagerImpl.LJI = false;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(PoiLiveServiceDelegate.LJIL().LJIILJJIL());
        try {
            IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
            LIZ = iStrategyService;
            if (iStrategyService != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    VirgoServiceImpl.LJIIIIZZ().LJ(str, VirgoStrategyType.Smart, new ALambdaS63S1000000_12(str, 178));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("smart sdk init end ");
                sb.append(arrayList2);
                ALog.d("PoiPreloadManager", StringBuilderCache.release(sb));
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vir.biz.vir2", "in", "java/lang/Exception", ProfileManager.VERSION);
            TaskerTrackManager.LIZJ(e2, "virgo_init");
        }
        Map<String, String> mapLJFF = PoiLiveServiceDelegate.LJIL().LJFF();
        if (mapLJFF != null) {
            String str2 = mapLJFF.get("base_url");
            String str3 = mapLJFF.get(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
            if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                PlatformManager.LIZ(str2, str3);
            }
        }
    }

    public static List LIZ(String str, Strategy strategy, boolean z) {
        List<Timing> timingList;
        int iHashCode;
        String key;
        Scheduled scheduledValueOf;
        C20300514Oq c20300514Oq;
        C20300514Oq c20300514Oq2;
        long delay;
        Map<String, Object> params;
        String scheduled;
        Rule rule = strategy.getRule();
        if (rule != null && (timingList = rule.getTimingList()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(timingList, 10));
            for (Timing timing : timingList) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(timing.hashCode());
                sb.append('_');
                Task task = strategy.getTask();
                if (task != null) {
                    iHashCode = task.hashCode();
                } else {
                    iHashCode = 0;
                }
                sb.append(iHashCode);
                String strRelease = StringBuilderCache.release(sb);
                Task task2 = strategy.getTask();
                String str2 = "";
                if (task2 == null || (key = task2.getKey()) == null) {
                    key = "";
                }
                C1GSY c1gsy = new C1GSY(key);
                Task task3 = strategy.getTask();
                C20300514Oq c20300514Oq3 = null;
                if (task3 != null && (scheduled = task3.getScheduled()) != null) {
                    scheduledValueOf = Scheduled.valueOf(scheduled);
                } else {
                    scheduledValueOf = null;
                }
                String endFrequencyTiming = timing.getEndFrequencyTiming();
                if (endFrequencyTiming != null) {
                    c20300514Oq = new C20300514Oq(endFrequencyTiming);
                } else {
                    c20300514Oq = null;
                }
                String timing2 = timing.getTiming();
                if (timing2 != null) {
                    c20300514Oq2 = new C20300514Oq(timing2);
                } else {
                    c20300514Oq2 = null;
                }
                int priority = timing.getPriority();
                Task task4 = strategy.getTask();
                if (task4 != null) {
                    delay = task4.getDelay();
                } else {
                    delay = 0;
                }
                long delay2 = timing.getDelay();
                String endDelayTiming = timing.getEndDelayTiming();
                if (endDelayTiming != null) {
                    c20300514Oq3 = new C20300514Oq(endDelayTiming);
                }
                int frequency = timing.getFrequency();
                boolean z2 = !z;
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("factor_key", str);
                String key2 = strategy.getKey();
                if (key2 != null) {
                    str2 = key2;
                }
                pairArr[1] = TuplesKt.to("rule_key", str2);
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                Task task5 = strategy.getTask();
                if (task5 != null && (params = task5.getParams()) != null) {
                    mapMutableMapOf.putAll(params);
                }
                arrayList.add(new C2336691GSa(strRelease, scheduledValueOf, c1gsy, c20300514Oq, c20300514Oq2, priority, delay, delay2, c20300514Oq3, frequency, z2, mapMutableMapOf));
            }
            List list = CollectionsKt___CollectionsKt.toList(arrayList);
            if (list != null) {
                return list;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(java.lang.String r7, java.util.Map r8, boolean r9) {
        /*
            r6 = 0
            r5 = 1
            if (r8 == 0) goto Lc
            boolean r0 = r8.isEmpty()     // Catch: java.lang.Exception -> L94
            if (r0 != 0) goto Lc
            r0 = 0
            goto Ld
        Lc:
            r0 = 1
        Ld:
            java.lang.String r4 = "virgo_parse_module"
            if (r0 == 0) goto L18
            java.lang.String r1 = "factor value is null"
            r0 = 0
            com.ss.android.ugc.aweme.virgo.tasker.utils.TaskerTrackManager.LIZ(r4, r1, r0)     // Catch: java.lang.Exception -> L94
            return r6
        L18:
            com.google.gson.Gson r2 = com.bytedance.android.live.GsonHelper.get()     // Catch: java.lang.Exception -> L94
            java.lang.String r1 = r8.toString()     // Catch: java.lang.Exception -> L94
            java.lang.Class<com.ss.android.ugc.aweme.virgo.biz.Strategy> r0 = com.ss.android.ugc.aweme.virgo.biz.Strategy.class
            java.lang.Object r1 = r2.fromJson(r1, r0)     // Catch: java.lang.Exception -> L94
            java.lang.String r0 = "fromJson(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L94
            com.ss.android.ugc.aweme.virgo.biz.Strategy r1 = (com.ss.android.ugc.aweme.virgo.biz.Strategy) r1     // Catch: java.lang.Exception -> L94
            java.util.List r2 = LIZ(r7, r1, r9)     // Catch: java.lang.Exception -> L94
            boolean r0 = r2.isEmpty()     // Catch: java.lang.Exception -> L94
            if (r0 == 0) goto L58
            java.lang.String r3 = "task timings is empty"
            r0 = 2
            kotlin.Pair[] r2 = new kotlin.Pair[r0]     // Catch: java.lang.Exception -> L94
            java.lang.String r0 = "key"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r7)     // Catch: java.lang.Exception -> L94
            r2[r6] = r0     // Catch: java.lang.Exception -> L94
            java.lang.String r1 = "value"
            java.lang.String r0 = r8.toString()     // Catch: java.lang.Exception -> L94
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)     // Catch: java.lang.Exception -> L94
            r2[r5] = r0     // Catch: java.lang.Exception -> L94
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r2)     // Catch: java.lang.Exception -> L94
            com.ss.android.ugc.aweme.virgo.tasker.utils.TaskerTrackManager.LIZ(r4, r3, r0)     // Catch: java.lang.Exception -> L94
            return r6
        L58:
            java.util.Map<java.lang.String, java.util.List<X.1GSd>> r0 = X.C1GSV.LIZIZ     // Catch: java.lang.Exception -> L94
            java.lang.Object r0 = r0.remove(r7)     // Catch: java.lang.Exception -> L94
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Exception -> L94
            if (r0 == 0) goto L7a
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Exception -> L94
        L66:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Exception -> L94
            if (r0 == 0) goto L7a
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Exception -> L94
            X.1GSd r0 = (X.InterfaceC2336721GSd) r0     // Catch: java.lang.Exception -> L94
            java.lang.String r0 = r0.key()     // Catch: java.lang.Exception -> L94
            com.ss.android.ugc.aweme.virgo.tasker.TaskManagerImpl.LIZLLL(r0)     // Catch: java.lang.Exception -> L94
            goto L66
        L7a:
            java.util.Map<java.lang.String, java.util.List<X.1GSd>> r0 = X.C1GSV.LIZIZ     // Catch: java.lang.Exception -> L94
            r0.put(r7, r2)     // Catch: java.lang.Exception -> L94
            java.util.Iterator r1 = r2.iterator()     // Catch: java.lang.Exception -> L94
        L83:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Exception -> L94
            if (r0 == 0) goto L93
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Exception -> L94
            X.1GSd r0 = (X.InterfaceC2336721GSd) r0     // Catch: java.lang.Exception -> L94
            com.ss.android.ugc.aweme.virgo.tasker.TaskManagerImpl.LIZIZ(r0)     // Catch: java.lang.Exception -> L94
            goto L83
        L93:
            return r5
        L94:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.vir.biz.vir2"
            java.lang.String r2 = "urul"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = "update_rule"
            com.ss.android.ugc.aweme.virgo.tasker.utils.TaskerTrackManager.LIZJ(r4, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1GSV.LIZJ(java.lang.String, java.util.Map, boolean):boolean");
    }
}
