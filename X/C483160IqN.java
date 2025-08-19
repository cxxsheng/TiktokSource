package X;

import android.app.Application;
import com.bytedance.bdp.app.interactgame.core.InteractGameContextCreator;
import com.bytedance.bdp.app.interactgame.process.manager.InteractLaunchInfoPool;
import com.bytedance.bdp.app.interactgame.util.InteractStartUpModeHelper;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.core.AppCommonInitializer;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.core.MiniAppInitParam;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.process.manager.base.ILaunchPool;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import com.tt.miniapp.process.manager.base.ProcessManager;
import com.tt.miniapp.process.manager.base.ProcessMonitor;
import com.tt.miniapp.process.manager.base.ProcessStatusListener;
import com.tt.miniapp.process.manager.base.ProcessType;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IqN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C483160IqN {
    public static final C483160IqN LIZ = new C483160IqN();
    public static volatile boolean LIZIZ;

    public final synchronized boolean LIZ(MiniAppInitParam initParam) {
        Intrinsics.checkNotNullParameter(initParam, "initParam");
        if (LIZIZ) {
            return true;
        }
        try {
            LIZIZ = new AppCommonInitializer() { // from class: X.0IqL
                @Override // com.bytedance.bdp.app.miniapp.core.AppCommonInitializer
                public final void initMiniProcess(Application application) throws Exception {
                    Intrinsics.checkNotNullParameter(application, "application");
                    super.initMiniProcess(application);
                }

                @Override // com.bytedance.bdp.app.miniapp.core.AppCommonInitializer
                public final void initAllProcess(Application application, boolean z) throws Exception {
                    Intrinsics.checkNotNullParameter(application, "application");
                    super.initAllProcess(application, z);
                    ProcessManager.setInteractLaunchPool(new ILaunchPool() { // from class: X.0Iqf
                        @Override // com.tt.miniapp.process.manager.base.ILaunchPool
                        public final void addStatusListener(ProcessStatusListener listener) {
                            Intrinsics.checkNotNullParameter(listener, "listener");
                        }

                        @Override // com.tt.miniapp.process.manager.base.ILaunchPool
                        public final void removeStatusListener(ProcessStatusListener listener) {
                            Intrinsics.checkNotNullParameter(listener, "listener");
                        }

                        @Override // com.tt.miniapp.process.manager.base.ILaunchPool
                        public final void finishAllAppAndKillProcess() {
                            ILaunchPool.DefaultImpls.finishAllAppAndKillProcess(this);
                        }

                        @Override // com.tt.miniapp.process.manager.base.ILaunchPool
                        public final boolean hasSubProcessExist() {
                            return InteractLaunchInfoPool.LIZJ().isProcessExist();
                        }

                        @Override // com.tt.miniapp.process.manager.base.ILaunchPool
                        public final Integer[] supportTechType() {
                            return new Integer[]{16};
                        }

                        @Override // com.tt.miniapp.process.manager.base.ILaunchPool
                        public final void finishAllApp() {
                            synchronized (InteractLaunchInfoPool.LIZIZ) {
                                for (C485290Ito c485290Ito : InteractLaunchInfoPool.LJII) {
                                    c485290Ito.forceRelease();
                                }
                                for (C485770Iua c485770Iua : InteractLaunchInfoPool.LJIIIIZZ) {
                                    c485770Iua.forceRelease();
                                }
                            }
                            BdpLogger.i("InteractLaunchInfoPool", "finishAllApp");
                        }

                        @Override // com.tt.miniapp.process.manager.base.ILaunchPool
                        public final LaunchInfo getBindLaunchInfo(String appId) {
                            Intrinsics.checkNotNullParameter(appId, "appId");
                            return InteractLaunchInfoPool.LIZLLL(appId);
                        }

                        @Override // com.tt.miniapp.process.manager.base.ILaunchPool
                        public final ProcessMonitor getProcessMonitorWithProcessIdentify(String processIdentify) {
                            Intrinsics.checkNotNullParameter(processIdentify, "processIdentify");
                            if (Intrinsics.areEqual(InteractLaunchInfoPool.LIZJ().processIdentity, processIdentify)) {
                                return InteractLaunchInfoPool.LIZJ();
                            }
                            return null;
                        }

                        @Override // com.tt.miniapp.process.manager.base.ILaunchPool
                        public final ProcessMonitor getProcessMonitorWithProcessName(String processName) {
                            Intrinsics.checkNotNullParameter(processName, "processName");
                            if (Intrinsics.areEqual(InteractLaunchInfoPool.LIZJ().processName, processName)) {
                                return InteractLaunchInfoPool.LIZJ();
                            }
                            return null;
                        }

                        @Override // com.tt.miniapp.process.manager.base.ILaunchPool
                        public final LaunchInfo bindLaunchInfo(ProcessType processType, MiniAppLaunchConfig launchConfig, SchemaInfo schema) {
                            Intrinsics.checkNotNullParameter(processType, "processType");
                            Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
                            Intrinsics.checkNotNullParameter(schema, "schema");
                            return InteractLaunchInfoPool.LIZIZ(processType, launchConfig, schema);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:13:0x005b  */
                        @Override // com.tt.miniapp.process.manager.base.ILaunchPool
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final com.tt.miniapp.process.manager.base.LaunchInfo bindLaunchInfoByActivity(java.lang.Class<? extends android.app.Activity> r7, com.tt.miniapp.process.manager.base.ProcessType r8, com.tt.miniapp.launch.MiniAppLaunchConfig r9, com.bytedance.bdp.bdpbase.schema.SchemaInfo r10) {
                            /*
                                r6 = this;
                                java.lang.String r0 = "activity"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                                java.lang.String r0 = "processType"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                                java.lang.String r0 = "launchConfig"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                                java.lang.String r0 = "schema"
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                                com.bytedance.bdp.app.interactgame.process.manager.InteractLaunchInfoPool r0 = com.bytedance.bdp.app.interactgame.process.manager.InteractLaunchInfoPool.LIZ
                                java.lang.String r0 = r7.getName()
                                int r0 = r0.length()
                                r2 = 1
                                if (r0 < r2) goto L5b
                                java.lang.String r3 = r7.getName()
                                java.lang.String r0 = "activity.name"
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
                                java.lang.String r0 = r7.getName()
                                int r1 = r0.length()
                                int r1 = r1 - r2
                                java.lang.String r0 = r7.getName()
                                int r0 = r0.length()
                                java.lang.String r1 = r3.substring(r1, r0)
                                java.lang.String r0 = "substring(...)"
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                                java.lang.String r0 = "0"
                                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                                if (r0 == 0) goto L51
                                r5 = 0
                            L4d:
                                java.lang.Object r4 = com.bytedance.bdp.app.interactgame.process.manager.InteractLaunchInfoPool.LIZIZ
                                monitor-enter(r4)
                                goto L5d
                            L51:
                                java.lang.String r0 = "1"
                                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                                if (r0 == 0) goto L5b
                                r5 = 1
                                goto L4d
                            L5b:
                                r5 = -1
                                goto L4d
                            L5d:
                                int[] r1 = X.C482880Ipv.LIZ     // Catch: java.lang.Throwable -> La6
                                int r0 = r8.ordinal()     // Catch: java.lang.Throwable -> La6
                                r1 = r1[r0]     // Catch: java.lang.Throwable -> La6
                                if (r1 == r2) goto L83
                                r0 = 2
                                if (r1 != r0) goto L6d
                                X.0Iua[] r1 = com.bytedance.bdp.app.interactgame.process.manager.InteractLaunchInfoPool.LJIIIIZZ     // Catch: java.lang.Throwable -> La6
                                goto L85
                            L6d:
                                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> La6
                                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> La6
                                java.lang.String r0 = "interact can not support processType:"
                                r1.append(r0)     // Catch: java.lang.Throwable -> La6
                                r1.append(r8)     // Catch: java.lang.Throwable -> La6
                                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> La6
                                r2.<init>(r0)     // Catch: java.lang.Throwable -> La6
                                throw r2     // Catch: java.lang.Throwable -> La6
                            L83:
                                X.0Ito[] r1 = com.bytedance.bdp.app.interactgame.process.manager.InteractLaunchInfoPool.LJII     // Catch: java.lang.Throwable -> La6
                            L85:
                                r3 = 0
                                if (r5 < 0) goto La4
                                int r0 = r1.length     // Catch: java.lang.Throwable -> La6
                                if (r5 >= r0) goto La4
                                r2 = r1[r5]     // Catch: java.lang.Throwable -> La6
                                java.lang.String r1 = r2.getBindAppId()     // Catch: java.lang.Throwable -> La6
                                if (r1 == 0) goto L9f
                                java.lang.String r0 = r10.getAppId()     // Catch: java.lang.Throwable -> La6
                                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> La6
                                if (r0 != 0) goto L9f
                                monitor-exit(r4)
                                return r3
                            L9f:
                                r2.bindSchema(r9, r10)     // Catch: java.lang.Throwable -> La6
                                monitor-exit(r4)
                                return r2
                            La4:
                                monitor-exit(r4)
                                return r3
                            La6:
                                r0 = move-exception
                                monitor-exit(r4)
                                throw r0
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C483340Iqf.bindLaunchInfoByActivity(java.lang.Class, com.tt.miniapp.process.manager.base.ProcessType, com.tt.miniapp.launch.MiniAppLaunchConfig, com.bytedance.bdp.bdpbase.schema.SchemaInfo):com.tt.miniapp.process.manager.base.LaunchInfo");
                        }
                    });
                    C486530Ivo.LIZIZ(application, z);
                }

                @Override // com.bytedance.bdp.app.miniapp.core.AppCommonInitializer
                public final void initMainProcess(Application application, MiniAppInitParam initParam2) throws Exception {
                    Intrinsics.checkNotNullParameter(application, "application");
                    Intrinsics.checkNotNullParameter(initParam2, "initParam");
                    super.initMainProcess(application, initParam2);
                    Lazy lazy = InteractStartUpModeHelper.LIZ;
                    String strLIZIZ = InteractStartUpModeHelper.LIZIZ(initParam2.LIZIZ(), initParam2.LIZ(), 2);
                    boolean zPreloadEmptyProcessOnInit = ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).preloadEmptyProcessOnInit();
                    if (zPreloadEmptyProcessOnInit) {
                        if (Intrinsics.areEqual(strLIZIZ, "child_shared")) {
                            InteractLaunchInfoPool interactLaunchInfoPool = InteractLaunchInfoPool.LIZ;
                            BdpTask.Builder builder = new BdpTask.Builder();
                            builder.delayedMillis(0);
                            builder.runnable(new C0IYZ(application));
                            builder.start();
                            return;
                        }
                        if (!Intrinsics.areEqual(strLIZIZ, "host")) {
                            return;
                        }
                        AppContextManager.preloadContext(InteractGameContextCreator.LIZ.getValue(), "", "", null);
                        return;
                    }
                    BdpLogger.i("InteractAppIniter", "miniapp init without preload process...", strLIZIZ, Boolean.valueOf(zPreloadEmptyProcessOnInit));
                }
            }.init(initParam);
            LIZIZ = true;
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.int4.co.int70", "in", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("InteractAppIniter", "init error:", th);
            return LIZIZ;
        }
    }
}
