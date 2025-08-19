package X;

import X.C2319321Fjj;
import X.C440040H7f;
import X.C457380Hpt;
import X.C457700HqP;
import X.C458010Hqu;
import Y.AConsumerS137S0100000_50;
import android.content.Context;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.plugin.Plugin;
import com.bytedance.morpheus.mira.MiraMorpheusHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.lego.ProcessType;
import com.ss.android.ugc.aweme.lego.TriggerType;
import com.ss.android.ugc.aweme.lego.WorkType;
import com.ss.android.ugc.aweme.plugin.autodownload.model.DownloadOnDemandStruct;
import com.ss.android.ugc.aweme.plugin.autodownload.v2.control.PluginOrderAlgo;
import com.ss.android.ugc.aweme.plugin.common.util.PluginLogger;
import com.ss.android.ugc.aweme.plugin.experiment.PluginPreDownloadBeforeHostOptV2;
import com.ss.android.ugc.aweme.plugin.trace.PluginStateRegistry;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.Worker;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fk0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2319491Fk0 {
    public static volatile boolean LIZ;
    public static volatile boolean LIZJ;
    public static volatile C2319331Fjk LIZIZ = new C2319331Fjk();
    public static final Object LIZLLL = new Object();
    public static final Object LJ = new Object();
    public static final String LJFF = "AutoPluginManagerV2";

    public static void LIZ(final boolean z) {
        String str = LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiraPluginServiceImpl fetchPluginConfigs, fromRemote: ");
        sb.append(z);
        PluginLogger.LIZLLL(str, StringBuilderCache.release(sb));
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        Intrinsics.checkNotNull(iOExecutor);
        if (z) {
            final long jMax = Math.max(0L, (Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL - (System.currentTimeMillis() - C2320111Fl0.LJ().LIZIZ)) + 5000);
            Task.delay(jMax).continueWith(new Continuation() { // from class: X.13Dq
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    PluginLogger.LIZLLL(C2319491Fk0.LJFF, "MiraPluginServiceImpl internalFetchPluginConfigs v2, fromRemote: " + z);
                    C2319491Fk0.LIZIZ(true, false);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("delay_fetch_interval", jMax);
                    eventMapBuilderNewBuilder.appendParam("agree_privacy_policy", Boolean.valueOf(PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("mira_fetch_plugins_from_push", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.plugin.autodownload.v2.control.AutoPluginManagerV2", "com.ss.android.ugc.aweme.plugin.autodownload.v2.control.AutoPluginManagerV2$asyncPluginConfigs$1", "then", "(Lbolts/Task;)Ljava/lang/Void;", "0");
                    return null;
                }
            }, iOExecutor);
        } else {
            Task.call(new Callable() { // from class: X.13Dr
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    String str2 = C2319491Fk0.LJFF;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MiraPluginServiceImpl internalFetchPluginConfigs v2, fromRemote: ");
                    sb2.append(z);
                    PluginLogger.LIZLLL(str2, StringBuilderCache.release(sb2));
                    C2319491Fk0.LIZIZ(false, false);
                    return null;
                }
            }, iOExecutor);
        }
    }

    public static void LIZJ(boolean z) {
        boolean zLIZIZ;
        int i;
        boolean zLIZJ;
        C2319331Fjk c2319331Fjk;
        PluginLogger.LIZLLL(LJFF, "start to fetch all plugins config");
        C2319531Fk4.LIZ().getClass();
        for (C2319521Fk3 c2319521Fk3 : ((ConcurrentHashMap) C2319531Fk4.LIZLLL).values()) {
            if (c2319521Fk3.LJII < 1) {
                c2319521Fk3.LJII = -1;
            }
        }
        DownloadOnDemandStruct downloadOnDemandStructLIZ = C3197015s.LIZ();
        if (downloadOnDemandStructLIZ == null) {
            zLIZIZ = C3197015s.LIZJ;
        } else {
            zLIZIZ = downloadOnDemandStructLIZ.LIZIZ();
        }
        if (zLIZIZ) {
            C2320141Fl3.LIZIZ().LIZIZ = MiraMorpheusHelper.DownloadType.QUEUE;
            PluginLogger.LIZLLL(LJFF, "use serial download");
        } else {
            C2320141Fl3.LIZIZ().LIZIZ = MiraMorpheusHelper.DownloadType.CONCURRENCE;
            PluginLogger.LIZLLL(LJFF, "use parallel download");
        }
        LIZ = z;
        if (LIZ) {
            i = 2;
        } else {
            i = 1;
        }
        C2319531Fk4.LIZ().LIZ = i;
        C1289440jYB.LIZ(i, null, "start");
        if (LIZ) {
            C2320111Fl0.LJ().LJIIIIZZ = false;
            C2320111Fl0 c2320111Fl0LJ = C2320111Fl0.LJ();
            if (c2320111Fl0LJ.LIZ != null) {
                MiraLogger.LIZ(C2320111Fl0.LJIIIZ, "syncFetchPlugins start");
                new RunnableC2320091Fky(c2320111Fl0LJ, 0).run();
            }
        } else {
            C2320111Fl0 c2320111Fl0LJ2 = C2320111Fl0.LJ();
            if (c2320111Fl0LJ2.LIZ != null) {
                MiraLogger.LIZ(C2320111Fl0.LJIIIZ, "syncFetchPlugins start");
                new RunnableC2320091Fky(c2320111Fl0LJ2, 0).run();
            }
        }
        C1289440jYB.LIZ(i, null, "end");
        PluginStateRegistry pluginStateRegistry = PluginStateRegistry.LIZ;
        PluginStateRegistry.LIZJ("");
        if (!C2320111Fl0.LJ().LJIIIIZZ) {
            C2319531Fk4.LIZ().getClass();
            for (C2319521Fk3 c2319521Fk32 : ((ConcurrentHashMap) C2319531Fk4.LIZLLL).values()) {
                if (c2319521Fk32.LJII < 1) {
                    c2319521Fk32.LJII = -2;
                }
            }
        }
        if (ABManager.getInstance().getBooleanValue(true, "plugin_pre_download_before_host", 31744, false)) {
            PluginLogger.LIZLLL(LJFF, "sort PreDownload");
            List<C2320221FlB> list = C2320111Fl0.LJ().LIZJ;
            Intrinsics.checkNotNullExpressionValue(list, "getPreDownloadPluginList(...)");
            synchronized (list) {
                HashMap map = new HashMap();
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    C2320221FlB c2320221FlB = (C2320221FlB) it.next();
                    map.put(c2320221FlB.LIZ, c2320221FlB);
                }
                copyOnWriteArrayList.clear();
                PluginOrderAlgo pluginOrderAlgo = PluginOrderAlgo.LIZ;
                Set setKeySet = map.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                pluginOrderAlgo.getClass();
                List listLJI = PluginOrderAlgo.LJI(setKeySet);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJI, 10));
                Iterator it2 = listLJI.iterator();
                while (it2.hasNext()) {
                    arrayList.add((C2320221FlB) map.get((String) it2.next()));
                }
                copyOnWriteArrayList.addAll(arrayList);
            }
        }
        if (!C2319651FkG.LIZJ()) {
            String str = LJFF;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start to handle auto-plugins: openOnDemandExp: ");
            DownloadOnDemandStruct downloadOnDemandStructLIZ2 = C3197015s.LIZ();
            if (downloadOnDemandStructLIZ2 == null) {
                zLIZJ = C3197015s.LIZIZ;
            } else {
                zLIZJ = downloadOnDemandStructLIZ2.LIZJ();
            }
            sb.append(zLIZJ);
            PluginLogger.LIZLLL(str, StringBuilderCache.release(sb));
            if (LIZ) {
                C2319531Fk4.LIZ().getClass();
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C2319531Fk4.LIZLLL;
                Set setKeySet2 = concurrentHashMap.keySet();
                if (!setKeySet2.isEmpty()) {
                    Hive hive = Hive.INSTANCE;
                    Object objFirst = CollectionsKt___CollectionsKt.first(setKeySet2);
                    Intrinsics.checkNotNullExpressionValue(objFirst, "first(...)");
                    String targetPackageName = (String) objFirst;
                    hive.getClass();
                    Intrinsics.checkNotNullParameter(targetPackageName, "targetPackageName");
                    C2319051FjI c2319051FjILIZIZ = Hive.LIZ().LIZIZ(targetPackageName, null);
                    c2319051FjILIZIZ.LIZIZ = null;
                    c2319051FjILIZIZ.LIZJ = 1;
                    C2319531Fk4.LIZ().getClass();
                    for (String str2 : concurrentHashMap.keySet()) {
                        Intrinsics.checkNotNull(str2);
                        c2319051FjILIZIZ.LJ(str2);
                    }
                    c2319051FjILIZIZ.requireByUser("from push");
                }
            } else if ((!C385001Uv.LJ("ab_repo_cold_boot").LIZ("plugin_sub_process_opt", "com/ss/android/ugc/aweme/plugin/experiment/PluginSubProcessOpt", "default", false) || C709802j7.LIZIZ()) && (c2319331Fjk = LIZIZ) != null) {
                c2319331Fjk.LIZ();
            }
            if (ABManager.getInstance().getBooleanValue(true, "plugin_pre_download_before_host", 31744, false) || PluginPreDownloadBeforeHostOptV2.LIZ().LIZJ()) {
                AppMonitor.INSTANCE.getActivityStoppedOb().subscribe(new AConsumerS137S0100000_50((Function1) AFLambdaS410S0000000_50.get$arr$(76), 0));
                if (PluginPreDownloadBeforeHostOptV2.LIZ().LJFF()) {
                    Lego.Transaction transaction = Lego.INSTANCE.transaction();
                    transaction.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.plugin.autodownload.v2.control.PreDownloadTrigger$registerPreDownload$1
                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
                        public final /* synthetic */ Worker.Result doWork() {
                            return LegoTask.CC.$default$doWork(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ Condition getCondition() {
                            return LegoTask.CC.$default$getCondition(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ int getPriority() {
                            return LegoTask.CC.$default$getPriority(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ ResourceType getResourceType() {
                            return LegoTask.CC.$default$getResourceType(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ ScheduleType getScheduleType() {
                            return LegoTask.CC.$default$getScheduleType(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask
                        public final /* synthetic */ int getState() {
                            return LegoTask.CC.$default$getState(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ Worker getWorker() {
                            LegoComponent.CC.$default$getWorker(this);
                            return this;
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                        public final /* synthetic */ String key() {
                            return getClass().getSimpleName();
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask
                        public final /* synthetic */ ProcessType process() {
                            return ProcessType.MAIN;
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask
                        public final /* synthetic */ boolean serialExecute() {
                            return LegoTask.CC.$default$serialExecute(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                        public final /* synthetic */ int targetProcess() {
                            return LegoComponent.CC.$default$targetProcess(this);
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                        public final /* synthetic */ TriggerType triggerType() {
                            return TriggerType.TASK_BOOT_FINISH;
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask
                        public final WorkType type() {
                            return WorkType.APP_BACKGROUND;
                        }

                        @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                        public final void run(Context context) {
                            C2319321Fjj.LIZ();
                        }
                    });
                    transaction.commit();
                }
            }
        }
        if (!C2319651FkG.LIZ) {
            Lego.Transaction transaction2 = Lego.INSTANCE.transaction();
            transaction2.add(new LegoTask() { // from class: com.ss.android.ugc.aweme.plugin.v2.util.PluginUtils$triggerCleanTask$1
                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Worker
                public final /* synthetic */ Worker.Result doWork() {
                    return LegoTask.CC.$default$doWork(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Condition getCondition() {
                    return LegoTask.CC.$default$getCondition(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ int getPriority() {
                    return LegoTask.CC.$default$getPriority(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ResourceType getResourceType() {
                    return LegoTask.CC.$default$getResourceType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ ScheduleType getScheduleType() {
                    return LegoTask.CC.$default$getScheduleType(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ int getState() {
                    return LegoTask.CC.$default$getState(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ Worker getWorker() {
                    LegoComponent.CC.$default$getWorker(this);
                    return this;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent, com.ss.android.ugc.nimbleworker.Task
                public final /* synthetic */ String key() {
                    return getClass().getSimpleName();
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ ProcessType process() {
                    return ProcessType.MAIN;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final /* synthetic */ boolean serialExecute() {
                    return LegoTask.CC.$default$serialExecute(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ int targetProcess() {
                    return LegoComponent.CC.$default$targetProcess(this);
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoComponent
                public final /* synthetic */ TriggerType triggerType() {
                    return TriggerType.TASK_BOOT_FINISH;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask
                public final WorkType type() {
                    return WorkType.APP_BACKGROUND;
                }

                @Override // com.ss.android.ugc.aweme.lego.LegoTask, com.ss.android.ugc.aweme.lego.LegoComponent
                public final void run(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    C458010Hqu.LIZIZ().getClass();
                    if (C440040H7f.LIZJ(Mira.LIZ) && C457700HqP.LIZ().LIZLLL.LJII) {
                        C457380Hpt.LIZIZ.schedule(new Runnable() { // from class: X.0HrY
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                final List<Plugin> listLJI2 = C458010Hqu.LIZIZ().LJI();
                                if (((ArrayList) listLJI2).size() > 0) {
                                    if (C458640Hrv.LIZ == null) {
                                        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(Mira.LIZ), "plugins");
                                        C458640Hrv.LIZ = file;
                                        C458640Hrv.LIZIZ(file);
                                    }
                                    File[] fileArrListFiles = new File(C458640Hrv.LIZ.getPath()).listFiles(new FileFilter() { // from class: X.0HrX
                                        @Override // java.io.FileFilter
                                        public final boolean accept(File file2) {
                                            String absolutePath;
                                            if (file2 != null && (absolutePath = file2.getAbsolutePath()) != null) {
                                                Iterator it3 = listLJI2.iterator();
                                                while (it3.hasNext()) {
                                                    if (absolutePath.endsWith(((Plugin) it3.next()).a)) {
                                                        return false;
                                                    }
                                                }
                                                return true;
                                            }
                                            return true;
                                        }
                                    });
                                    if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                                        for (File file2 : fileArrListFiles) {
                                            C21714919rs.LIZ(file2);
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("PluginDeleteRunnable delete undeclared plugin : ");
                                            sb2.append(file2.getAbsolutePath());
                                            MiraLogger.LIZIZ("mira/init", StringBuilderCache.release(sb2), null);
                                        }
                                    }
                                }
                            }
                        }, 120L, TimeUnit.SECONDS);
                        MiraLogger.LIZJ("mira/init", "PluginManager schedule delete plugin after 120s");
                    }
                }
            });
            transaction2.commit();
            C2319721FkN.LJI("AutoPluginManagerV2 try to delete unable plugins when app into background", true);
            C2319651FkG.LIZ = true;
        }
    }

    public static void LIZIZ(boolean z, boolean z2) {
        if (C2320111Fl0.LJ().LJIIIIZZ && !z) {
            PluginLogger.LIZJ(LJFF, "already requested, skip~");
            return;
        }
        if (!z && !z2) {
            if (LIZJ) {
                return;
            }
            synchronized (LIZLLL) {
                if (LIZJ) {
                    return;
                } else {
                    LIZJ = true;
                }
            }
        }
        synchronized (LJ) {
            if (C2320111Fl0.LJ().LJIIIIZZ && !z) {
                return;
            }
            synchronized (LIZLLL) {
                LIZJ = true;
            }
            try {
                LIZJ(z);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.plu.aut16.v2.con7.aut62", "fetplucon21", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            synchronized (LIZLLL) {
                LIZJ = false;
            }
        }
    }
}
