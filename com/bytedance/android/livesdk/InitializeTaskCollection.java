package com.bytedance.android.livesdk;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.initialize.IWTOSingleTask;
import com.bytedance.android.live.initialize.IWTOTask;
import com.bytedance.android.live.initialize.WTOExecutePeriod;
import com.bytedance.android.live.initialize.WTOPriorityType;
import com.bytedance.android.live.initialize.WTOThreadType;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.init.AiServiceTask;
import com.bytedance.android.livesdk.init.BMFInitTask;
import com.bytedance.android.livesdk.init.EffectUpdateTask;
import com.bytedance.android.livesdk.init.FeatureServiceTask;
import com.bytedance.android.livesdk.init.GeckoInitTask;
import com.bytedance.android.livesdk.init.I18nInitTask;
import com.bytedance.android.livesdk.init.IMProxyInitTask;
import com.bytedance.android.livesdk.init.InternalServiceInitTask;
import com.bytedance.android.livesdk.init.LightenInitTask;
import com.bytedance.android.livesdk.init.LynxInitTask;
import com.bytedance.android.livesdk.init.MessageZstdInitTask;
import com.bytedance.android.livesdk.init.ProtoDecoderInjectTask;
import com.bytedance.android.livesdk.init.PushSettingInitTask;
import com.bytedance.android.livesdk.init.SDKServiceInitTask;
import com.bytedance.android.livesdk.init.TaskManagerInitTask;
import com.bytedance.android.livesdk.init.TraceFuseInitTask;
import com.bytedance.android.livesdk.init.UnifyMessageInitTask;
import com.bytedance.android.livesdk.init.UplinkInitTask;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.android.livesdkapi.init.LiveInitializeSettingConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class InitializeTaskCollection {
    public static final InitializeTaskCollection INSTANCE = new InitializeTaskCollection();

    public final void collectionTasks(CopyOnWriteArrayList<IWTOTask> tasks) {
        IWTOTask iWTOTask;
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        LiveInitializeSettingConfig liveInitializeSettingConfigOptimizeConfig = LiveInitAssistant.INSTANCE.optimizeConfig();
        tasks.add(new IWTOSingleTask() { // from class: X.1GJd
            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final String taskBusinessInfo() {
                return "WTO_LiveSDKServiceInjectTask";
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final int taskID() {
                return 27;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOExecutePeriod taskExecutePeriod() {
                return WTOExecutePeriod.LAUNCH.INSTANCE;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOPriorityType taskPriorityType() {
                return WTOPriorityType.SCHEDULE;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOThreadType taskThreadType() {
                return WTOThreadType.WorkerThread;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean cancelable() {
                return IWTOSingleTask.DefaultImpls.cancelable(this);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean isEffective() {
                return IWTOSingleTask.DefaultImpls.isEffective(this);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final List<Integer> taskCategoryList() {
                return new ArrayList();
            }

            @Override // com.bytedance.android.live.initialize.IWTOSingleTask
            public final List<Integer> taskDependencies() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final void run() {
                TTLiveSDKContext.safeCallStaticMethod("com.bytedance.android.live.misc.LiveService$$livesdk", "registerService", new Object[0]);
            }
        });
        tasks.add(new IWTOSingleTask() { // from class: X.1GJc
            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final String taskBusinessInfo() {
                return "WTO_LiveHybridImplInjectTask";
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final int taskID() {
                return 26;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOExecutePeriod taskExecutePeriod() {
                return WTOExecutePeriod.LAUNCH.INSTANCE;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOPriorityType taskPriorityType() {
                return WTOPriorityType.SCHEDULE;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOThreadType taskThreadType() {
                return WTOThreadType.WorkerThread;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean cancelable() {
                return IWTOSingleTask.DefaultImpls.cancelable(this);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean isEffective() {
                return IWTOSingleTask.DefaultImpls.isEffective(this);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final List<Integer> taskCategoryList() {
                return new ArrayList();
            }

            @Override // com.bytedance.android.live.initialize.IWTOSingleTask
            public final List<Integer> taskDependencies() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final void run() {
                TTLiveSDKContext.safeCallStaticMethod("com.bytedance.android.live.misc.LiveService$$livehybridimpl", "registerService", new Object[0]);
            }
        });
        tasks.add(new IWTOSingleTask() { // from class: X.1GJZ
            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final String taskBusinessInfo() {
                return "WTO_LiveModuleListInjectTask";
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final int taskID() {
                return 21;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOExecutePeriod taskExecutePeriod() {
                return WTOExecutePeriod.LAUNCH.INSTANCE;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOPriorityType taskPriorityType() {
                return WTOPriorityType.SCHEDULE;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOThreadType taskThreadType() {
                return WTOThreadType.WorkerThread;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean cancelable() {
                return IWTOSingleTask.DefaultImpls.cancelable(this);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean isEffective() {
                return IWTOSingleTask.DefaultImpls.isEffective(this);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final List<Integer> taskCategoryList() {
                return new ArrayList();
            }

            @Override // com.bytedance.android.live.initialize.IWTOSingleTask
            public final List<Integer> taskDependencies() {
                return CollectionsKt__CollectionsKt.mutableListOf(27);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final void run() {
                for (String str : TTLiveSDKContext.moduleList) {
                    System.currentTimeMillis();
                    if (!Intrinsics.areEqual(str, "livehybridimpl") && !Intrinsics.areEqual(str, "livesdk")) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("com.bytedance.android.live.misc.LiveService$$");
                        sb.append(str);
                        TTLiveSDKContext.safeCallStaticMethod(StringBuilderCache.release(sb), "registerService", new Object[0]);
                    }
                }
            }
        });
        tasks.add(new IWTOSingleTask() { // from class: X.1GJa
            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final String taskBusinessInfo() {
                return "WTO_LivePlayerInjectTask";
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final int taskID() {
                return 24;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOExecutePeriod taskExecutePeriod() {
                return WTOExecutePeriod.LAUNCH.INSTANCE;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOPriorityType taskPriorityType() {
                return WTOPriorityType.SCHEDULE;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOThreadType taskThreadType() {
                return WTOThreadType.WorkerThread;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean cancelable() {
                return IWTOSingleTask.DefaultImpls.cancelable(this);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean isEffective() {
                return IWTOSingleTask.DefaultImpls.isEffective(this);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final List<Integer> taskCategoryList() {
                return new ArrayList();
            }

            @Override // com.bytedance.android.live.initialize.IWTOSingleTask
            public final List<Integer> taskDependencies() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final void run() {
                TTLiveSDKContext.initLiveMiddleLayer(C1606010rmm.LIZIZ);
                TTLiveSDKContext.initLivePlayer();
            }
        });
        tasks.add(new IWTOSingleTask() { // from class: X.1GJz
            public final /* synthetic */ C1GK0 LIZ = new C1GK0(new UplinkInitTask(), WTOExecutePeriod.LAUNCH.INSTANCE, WTOPriorityType.SCHEDULE, WTOThreadType.WorkerThread);

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final void run() {
                this.LIZ.run();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final String taskBusinessInfo() {
                return this.LIZ.taskBusinessInfo();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final int taskID() {
                return this.LIZ.taskID();
            }

            @Override // com.bytedance.android.live.initialize.IWTOSingleTask
            public final List<Integer> taskDependencies() {
                return this.LIZ.LJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOExecutePeriod taskExecutePeriod() {
                return this.LIZ.LIZIZ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOPriorityType taskPriorityType() {
                return this.LIZ.LIZJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOThreadType taskThreadType() {
                return this.LIZ.LIZLLL;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean cancelable() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.cancelable(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean isEffective() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.isEffective(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final List<Integer> taskCategoryList() {
                this.LIZ.getClass();
                return new ArrayList();
            }
        });
        tasks.add(new IWTOSingleTask() { // from class: X.1GJg
            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final String taskBusinessInfo() {
                return "WTO_LivePerfPopupServiceInjectTask";
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final int taskID() {
                return 23;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOExecutePeriod taskExecutePeriod() {
                return WTOExecutePeriod.LAUNCH.INSTANCE;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOPriorityType taskPriorityType() {
                return WTOPriorityType.SCHEDULE;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOThreadType taskThreadType() {
                return WTOThreadType.WorkerThread;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean cancelable() {
                return IWTOSingleTask.DefaultImpls.cancelable(this);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean isEffective() {
                return IWTOSingleTask.DefaultImpls.isEffective(this);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final void run() {
                TTLiveSDKContext.safeNewEmptyInstance("com.bytedance.android.live.performance.PerfToolsService");
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final List<Integer> taskCategoryList() {
                return new ArrayList();
            }

            @Override // com.bytedance.android.live.initialize.IWTOSingleTask
            public final List<Integer> taskDependencies() {
                return CollectionsKt__CollectionsKt.emptyList();
            }
        });
        tasks.add(new IWTOSingleTask() { // from class: X.1GJp
            public final /* synthetic */ C1GK0 LIZ = new C1GK0(new EffectUpdateTask(), WTOExecutePeriod.LAUNCH.INSTANCE, WTOPriorityType.SCHEDULE, WTOThreadType.WorkerThread);

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final void run() {
                this.LIZ.run();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final String taskBusinessInfo() {
                return this.LIZ.taskBusinessInfo();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final int taskID() {
                return this.LIZ.taskID();
            }

            @Override // com.bytedance.android.live.initialize.IWTOSingleTask
            public final List<Integer> taskDependencies() {
                return this.LIZ.LJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOExecutePeriod taskExecutePeriod() {
                return this.LIZ.LIZIZ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOPriorityType taskPriorityType() {
                return this.LIZ.LIZJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOThreadType taskThreadType() {
                return this.LIZ.LIZLLL;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean cancelable() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.cancelable(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean isEffective() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.isEffective(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final List<Integer> taskCategoryList() {
                this.LIZ.getClass();
                return new ArrayList();
            }
        });
        tasks.add(new IWTOSingleTask() { // from class: X.1GJs
            public final /* synthetic */ C1GK0 LIZ = new C1GK0(new IMProxyInitTask(), WTOExecutePeriod.LAUNCH.INSTANCE, WTOPriorityType.SCHEDULE, WTOThreadType.WorkerThread);

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final void run() {
                this.LIZ.run();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final String taskBusinessInfo() {
                return this.LIZ.taskBusinessInfo();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final int taskID() {
                return this.LIZ.taskID();
            }

            @Override // com.bytedance.android.live.initialize.IWTOSingleTask
            public final List<Integer> taskDependencies() {
                return this.LIZ.LJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOExecutePeriod taskExecutePeriod() {
                return this.LIZ.LIZIZ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOPriorityType taskPriorityType() {
                return this.LIZ.LIZJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOThreadType taskThreadType() {
                return this.LIZ.LIZLLL;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean cancelable() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.cancelable(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean isEffective() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.isEffective(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final List<Integer> taskCategoryList() {
                this.LIZ.getClass();
                return new ArrayList();
            }
        });
        tasks.add(new IWTOSingleTask() { // from class: X.1GJw
            public final /* synthetic */ C1GK0 LIZ = new C1GK0(new PushSettingInitTask(), WTOExecutePeriod.LAUNCH.INSTANCE, WTOPriorityType.SCHEDULE, WTOThreadType.WorkerThread);

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final void run() {
                this.LIZ.run();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final String taskBusinessInfo() {
                return this.LIZ.taskBusinessInfo();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final int taskID() {
                return this.LIZ.taskID();
            }

            @Override // com.bytedance.android.live.initialize.IWTOSingleTask
            public final List<Integer> taskDependencies() {
                return this.LIZ.LJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOExecutePeriod taskExecutePeriod() {
                return this.LIZ.LIZIZ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOPriorityType taskPriorityType() {
                return this.LIZ.LIZJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOThreadType taskThreadType() {
                return this.LIZ.LIZLLL;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean cancelable() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.cancelable(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean isEffective() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.isEffective(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final List<Integer> taskCategoryList() {
                this.LIZ.getClass();
                return new ArrayList();
            }
        });
        tasks.add(new IWTOSingleTask() { // from class: X.1GJx
            public final /* synthetic */ C1GK0 LIZ = new C1GK0(new TraceFuseInitTask(), WTOExecutePeriod.LAUNCH.INSTANCE, WTOPriorityType.SCHEDULE, WTOThreadType.WorkerThread);

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final void run() {
                this.LIZ.run();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final String taskBusinessInfo() {
                return this.LIZ.taskBusinessInfo();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final int taskID() {
                return this.LIZ.taskID();
            }

            @Override // com.bytedance.android.live.initialize.IWTOSingleTask
            public final List<Integer> taskDependencies() {
                return this.LIZ.LJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOExecutePeriod taskExecutePeriod() {
                return this.LIZ.LIZIZ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOPriorityType taskPriorityType() {
                return this.LIZ.LIZJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOThreadType taskThreadType() {
                return this.LIZ.LIZLLL;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean cancelable() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.cancelable(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean isEffective() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.isEffective(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final List<Integer> taskCategoryList() {
                this.LIZ.getClass();
                return new ArrayList();
            }
        });
        tasks.add(new IWTOSingleTask() { // from class: X.1GJy
            public final /* synthetic */ C1GK0 LIZ = new C1GK0(new UnifyMessageInitTask(), WTOExecutePeriod.LAUNCH.INSTANCE, WTOPriorityType.SCHEDULE, WTOThreadType.WorkerThread);

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final void run() {
                this.LIZ.run();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final String taskBusinessInfo() {
                return this.LIZ.taskBusinessInfo();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final int taskID() {
                return this.LIZ.taskID();
            }

            @Override // com.bytedance.android.live.initialize.IWTOSingleTask
            public final List<Integer> taskDependencies() {
                return this.LIZ.LJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOExecutePeriod taskExecutePeriod() {
                return this.LIZ.LIZIZ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOPriorityType taskPriorityType() {
                return this.LIZ.LIZJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOThreadType taskThreadType() {
                return this.LIZ.LIZLLL;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean cancelable() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.cancelable(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean isEffective() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.isEffective(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final List<Integer> taskCategoryList() {
                this.LIZ.getClass();
                return new ArrayList();
            }
        });
        tasks.add(new IWTOSingleTask() { // from class: X.1GJo
            public final /* synthetic */ C1GK0 LIZ = new C1GK0(new BMFInitTask(), WTOExecutePeriod.LAUNCH.INSTANCE, WTOPriorityType.SCHEDULE, WTOThreadType.WorkerThread);

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final void run() {
                this.LIZ.run();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final String taskBusinessInfo() {
                return this.LIZ.taskBusinessInfo();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final int taskID() {
                return this.LIZ.taskID();
            }

            @Override // com.bytedance.android.live.initialize.IWTOSingleTask
            public final List<Integer> taskDependencies() {
                return this.LIZ.LJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOExecutePeriod taskExecutePeriod() {
                return this.LIZ.LIZIZ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOPriorityType taskPriorityType() {
                return this.LIZ.LIZJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOThreadType taskThreadType() {
                return this.LIZ.LIZLLL;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean cancelable() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.cancelable(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean isEffective() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.isEffective(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final List<Integer> taskCategoryList() {
                this.LIZ.getClass();
                return new ArrayList();
            }
        });
        tasks.add(new IWTOSingleTask() { // from class: X.1GJv
            public final /* synthetic */ C1GK0 LIZ = new C1GK0(new MessageZstdInitTask(), WTOExecutePeriod.LAUNCH.INSTANCE, WTOPriorityType.SCHEDULE, WTOThreadType.WorkerThread);

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final void run() {
                this.LIZ.run();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final String taskBusinessInfo() {
                return this.LIZ.taskBusinessInfo();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final int taskID() {
                return this.LIZ.taskID();
            }

            @Override // com.bytedance.android.live.initialize.IWTOSingleTask
            public final List<Integer> taskDependencies() {
                return this.LIZ.LJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOExecutePeriod taskExecutePeriod() {
                return this.LIZ.LIZIZ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOPriorityType taskPriorityType() {
                return this.LIZ.LIZJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOThreadType taskThreadType() {
                return this.LIZ.LIZLLL;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean cancelable() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.cancelable(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean isEffective() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.isEffective(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final List<Integer> taskCategoryList() {
                this.LIZ.getClass();
                return new ArrayList();
            }
        });
        tasks.add(new IWTOSingleTask() { // from class: X.1GJr
            public final /* synthetic */ C1GK0 LIZ = new C1GK0(new I18nInitTask(), WTOExecutePeriod.LAUNCH.INSTANCE, WTOPriorityType.SCHEDULE, WTOThreadType.WorkerThread);

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final void run() {
                this.LIZ.run();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final String taskBusinessInfo() {
                return this.LIZ.taskBusinessInfo();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final int taskID() {
                return this.LIZ.taskID();
            }

            @Override // com.bytedance.android.live.initialize.IWTOSingleTask
            public final List<Integer> taskDependencies() {
                return this.LIZ.LJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOExecutePeriod taskExecutePeriod() {
                return this.LIZ.LIZIZ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOPriorityType taskPriorityType() {
                return this.LIZ.LIZJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOThreadType taskThreadType() {
                return this.LIZ.LIZLLL;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean cancelable() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.cancelable(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean isEffective() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.isEffective(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final List<Integer> taskCategoryList() {
                this.LIZ.getClass();
                return new ArrayList();
            }
        });
        tasks.add(new IWTOSingleTask() { // from class: X.1GJu
            public final /* synthetic */ C1GK0 LIZ = new C1GK0(new LightenInitTask(), WTOExecutePeriod.LAUNCH.INSTANCE, WTOPriorityType.SCHEDULE, WTOThreadType.WorkerThread);

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final void run() {
                this.LIZ.run();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final String taskBusinessInfo() {
                return this.LIZ.taskBusinessInfo();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final int taskID() {
                return this.LIZ.taskID();
            }

            @Override // com.bytedance.android.live.initialize.IWTOSingleTask
            public final List<Integer> taskDependencies() {
                return this.LIZ.LJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOExecutePeriod taskExecutePeriod() {
                return this.LIZ.LIZIZ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOPriorityType taskPriorityType() {
                return this.LIZ.LIZJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOThreadType taskThreadType() {
                return this.LIZ.LIZLLL;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean cancelable() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.cancelable(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean isEffective() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.isEffective(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final List<Integer> taskCategoryList() {
                this.LIZ.getClass();
                return new ArrayList();
            }
        });
        tasks.add(new IWTOSingleTask() { // from class: X.1GJm
            public final /* synthetic */ C1GK0 LIZ = new C1GK0(new TaskManagerInitTask(), WTOExecutePeriod.LAUNCH.INSTANCE, WTOPriorityType.SCHEDULE, WTOThreadType.WorkerThread);

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final void run() {
                this.LIZ.run();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final String taskBusinessInfo() {
                return this.LIZ.taskBusinessInfo();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final int taskID() {
                return this.LIZ.taskID();
            }

            @Override // com.bytedance.android.live.initialize.IWTOSingleTask
            public final List<Integer> taskDependencies() {
                return this.LIZ.LJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOExecutePeriod taskExecutePeriod() {
                return this.LIZ.LIZIZ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOPriorityType taskPriorityType() {
                return this.LIZ.LIZJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOThreadType taskThreadType() {
                return this.LIZ.LIZLLL;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean cancelable() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.cancelable(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean isEffective() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.isEffective(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final List<Integer> taskCategoryList() {
                this.LIZ.getClass();
                return new ArrayList();
            }
        });
        tasks.add(new IWTOSingleTask() { // from class: X.1GJj
            public final /* synthetic */ C1GK0 LIZ = new C1GK0(new ProtoDecoderInjectTask(), WTOExecutePeriod.LAUNCH.INSTANCE, WTOPriorityType.SCHEDULE, WTOThreadType.WorkerThread);

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final void run() {
                this.LIZ.run();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final String taskBusinessInfo() {
                return this.LIZ.taskBusinessInfo();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final int taskID() {
                return this.LIZ.taskID();
            }

            @Override // com.bytedance.android.live.initialize.IWTOSingleTask
            public final List<Integer> taskDependencies() {
                return this.LIZ.LJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOExecutePeriod taskExecutePeriod() {
                return this.LIZ.LIZIZ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOPriorityType taskPriorityType() {
                return this.LIZ.LIZJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOThreadType taskThreadType() {
                return this.LIZ.LIZLLL;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean cancelable() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.cancelable(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean isEffective() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.isEffective(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final List<Integer> taskCategoryList() {
                this.LIZ.getClass();
                return new ArrayList();
            }
        });
        tasks.add(new IWTOSingleTask() { // from class: X.1GJt
            public final /* synthetic */ C1GK0 LIZ = new C1GK0(new InternalServiceInitTask(), WTOExecutePeriod.LAUNCH.INSTANCE, WTOPriorityType.SCHEDULE, WTOThreadType.WorkerThread);

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final void run() {
                this.LIZ.run();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final String taskBusinessInfo() {
                return this.LIZ.taskBusinessInfo();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final int taskID() {
                return this.LIZ.taskID();
            }

            @Override // com.bytedance.android.live.initialize.IWTOSingleTask
            public final List<Integer> taskDependencies() {
                return this.LIZ.LJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOExecutePeriod taskExecutePeriod() {
                return this.LIZ.LIZIZ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOPriorityType taskPriorityType() {
                return this.LIZ.LIZJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOThreadType taskThreadType() {
                return this.LIZ.LIZLLL;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean cancelable() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.cancelable(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean isEffective() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.isEffective(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final List<Integer> taskCategoryList() {
                this.LIZ.getClass();
                return new ArrayList();
            }
        });
        tasks.add(new IWTOSingleTask() { // from class: X.1GJn
            public final /* synthetic */ C1GK0 LIZ = new C1GK0(new LynxInitTask(), WTOExecutePeriod.LAUNCH.INSTANCE, WTOPriorityType.SCHEDULE, WTOThreadType.WorkerThread);

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final void run() {
                this.LIZ.run();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final String taskBusinessInfo() {
                return this.LIZ.taskBusinessInfo();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final int taskID() {
                return this.LIZ.taskID();
            }

            @Override // com.bytedance.android.live.initialize.IWTOSingleTask
            public final List<Integer> taskDependencies() {
                return this.LIZ.LJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOExecutePeriod taskExecutePeriod() {
                return this.LIZ.LIZIZ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOPriorityType taskPriorityType() {
                return this.LIZ.LIZJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOThreadType taskThreadType() {
                return this.LIZ.LIZLLL;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean cancelable() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.cancelable(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean isEffective() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.isEffective(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final List<Integer> taskCategoryList() {
                this.LIZ.getClass();
                return new ArrayList();
            }
        });
        tasks.add(new IWTOSingleTask() { // from class: X.1GJq
            public final /* synthetic */ C1GK0 LIZ = new C1GK0(new GeckoInitTask(), WTOExecutePeriod.LAUNCH.INSTANCE, WTOPriorityType.SCHEDULE, WTOThreadType.WorkerThread);

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final void run() {
                this.LIZ.run();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final String taskBusinessInfo() {
                return this.LIZ.taskBusinessInfo();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final int taskID() {
                return this.LIZ.taskID();
            }

            @Override // com.bytedance.android.live.initialize.IWTOSingleTask
            public final List<Integer> taskDependencies() {
                return this.LIZ.LJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOExecutePeriod taskExecutePeriod() {
                return this.LIZ.LIZIZ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOPriorityType taskPriorityType() {
                return this.LIZ.LIZJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOThreadType taskThreadType() {
                return this.LIZ.LIZLLL;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean cancelable() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.cancelable(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean isEffective() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.isEffective(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final List<Integer> taskCategoryList() {
                this.LIZ.getClass();
                return new ArrayList();
            }
        });
        if (liveInitializeSettingConfigOptimizeConfig.getStrategyOptimizerOpt()) {
            tasks.add(new IWTOSingleTask() { // from class: X.1GJb
                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final String taskBusinessInfo() {
                    return "WTO_LiveStreamStrateyOptimizerTask";
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final int taskID() {
                    return 19;
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final void run() {
                    TTLiveSDKContext.initStreamStrategyOptimizer();
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final WTOExecutePeriod taskExecutePeriod() {
                    return WTOExecutePeriod.LAUNCH.INSTANCE;
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final WTOPriorityType taskPriorityType() {
                    return WTOPriorityType.SCHEDULE;
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final WTOThreadType taskThreadType() {
                    return WTOThreadType.WorkerThread;
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final boolean cancelable() {
                    return IWTOSingleTask.DefaultImpls.cancelable(this);
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final boolean isEffective() {
                    return IWTOSingleTask.DefaultImpls.isEffective(this);
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final List<Integer> taskCategoryList() {
                    return new ArrayList();
                }

                @Override // com.bytedance.android.live.initialize.IWTOSingleTask
                public final List<Integer> taskDependencies() {
                    return CollectionsKt__CollectionsKt.emptyList();
                }
            });
        }
        if (liveInitializeSettingConfigOptimizeConfig.getFeatureInitOpt()) {
            tasks.add(new IWTOSingleTask() { // from class: X.1GJl
                public final /* synthetic */ C1GK0 LIZ = new C1GK0(new FeatureServiceTask(), WTOExecutePeriod.LAUNCH.INSTANCE, WTOPriorityType.SCHEDULE, WTOThreadType.WorkerThread);

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final void run() {
                    this.LIZ.run();
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final String taskBusinessInfo() {
                    return this.LIZ.taskBusinessInfo();
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final int taskID() {
                    return this.LIZ.taskID();
                }

                @Override // com.bytedance.android.live.initialize.IWTOSingleTask
                public final List<Integer> taskDependencies() {
                    return this.LIZ.LJ;
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final WTOExecutePeriod taskExecutePeriod() {
                    return this.LIZ.LIZIZ;
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final WTOPriorityType taskPriorityType() {
                    return this.LIZ.LIZJ;
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final WTOThreadType taskThreadType() {
                    return this.LIZ.LIZLLL;
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final boolean cancelable() {
                    C1GK0 c1gk0 = this.LIZ;
                    c1gk0.getClass();
                    return IWTOSingleTask.DefaultImpls.cancelable(c1gk0);
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final boolean isEffective() {
                    C1GK0 c1gk0 = this.LIZ;
                    c1gk0.getClass();
                    return IWTOSingleTask.DefaultImpls.isEffective(c1gk0);
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final List<Integer> taskCategoryList() {
                    this.LIZ.getClass();
                    return new ArrayList();
                }
            });
        }
        if (liveInitializeSettingConfigOptimizeConfig.getAiInitOpt()) {
            tasks.add(new IWTOSingleTask() { // from class: X.1GJk
                public final /* synthetic */ C1GK0 LIZ = new C1GK0(new AiServiceTask(), WTOExecutePeriod.LAUNCH.INSTANCE, WTOPriorityType.SCHEDULE, WTOThreadType.WorkerThread);

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final void run() {
                    this.LIZ.run();
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final String taskBusinessInfo() {
                    return this.LIZ.taskBusinessInfo();
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final int taskID() {
                    return this.LIZ.taskID();
                }

                @Override // com.bytedance.android.live.initialize.IWTOSingleTask
                public final List<Integer> taskDependencies() {
                    return this.LIZ.LJ;
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final WTOExecutePeriod taskExecutePeriod() {
                    return this.LIZ.LIZIZ;
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final WTOPriorityType taskPriorityType() {
                    return this.LIZ.LIZJ;
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final WTOThreadType taskThreadType() {
                    return this.LIZ.LIZLLL;
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final boolean cancelable() {
                    C1GK0 c1gk0 = this.LIZ;
                    c1gk0.getClass();
                    return IWTOSingleTask.DefaultImpls.cancelable(c1gk0);
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final boolean isEffective() {
                    C1GK0 c1gk0 = this.LIZ;
                    c1gk0.getClass();
                    return IWTOSingleTask.DefaultImpls.isEffective(c1gk0);
                }

                @Override // com.bytedance.android.live.initialize.IWTOTask
                public final List<Integer> taskCategoryList() {
                    this.LIZ.getClass();
                    return new ArrayList();
                }
            });
        }
        tasks.add(new IWTOSingleTask() { // from class: X.1GJi
            public final /* synthetic */ C1GK0 LIZ = new C1GK0(new SDKServiceInitTask(C1606010rmm.LIZIZ), WTOExecutePeriod.LAUNCH.INSTANCE, WTOPriorityType.SCHEDULE, WTOThreadType.WorkerThread);

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final void run() {
                this.LIZ.run();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final String taskBusinessInfo() {
                return this.LIZ.taskBusinessInfo();
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final int taskID() {
                return this.LIZ.taskID();
            }

            @Override // com.bytedance.android.live.initialize.IWTOSingleTask
            public final List<Integer> taskDependencies() {
                return this.LIZ.LJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOExecutePeriod taskExecutePeriod() {
                return this.LIZ.LIZIZ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOPriorityType taskPriorityType() {
                return this.LIZ.LIZJ;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final WTOThreadType taskThreadType() {
                return this.LIZ.LIZLLL;
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean cancelable() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.cancelable(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final boolean isEffective() {
                C1GK0 c1gk0 = this.LIZ;
                c1gk0.getClass();
                return IWTOSingleTask.DefaultImpls.isEffective(c1gk0);
            }

            @Override // com.bytedance.android.live.initialize.IWTOTask
            public final List<Integer> taskCategoryList() {
                this.LIZ.getClass();
                return new ArrayList();
            }
        });
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.LiveFeedProtoInjectTask").getConstructor(new Class[0]).newInstance(new Object[0]);
            if ((objNewInstance instanceof IWTOTask) && (iWTOTask = (IWTOTask) objNewInstance) != null) {
                tasks.add(iWTOTask);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ini23", "col5tas", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("InitializeTaskCollection", "collect feed task error");
        }
    }
}
