package X;

import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.PlayerEnginePoolExemptExp;
import com.ss.android.ugc.aweme.lego.utils.ProcessUtils;
import com.ss.android.ugc.bytex.pthread.base.convergence.core.ExemptThreadFactory;
import com.ss.android.ugc.bytex.pthread.base.convergence.helper.NewThreadPoolHelper;
import java.io.File;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

@ABKey("thread_convergence_ab")
/* renamed from: X.0iD2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1237890iD2 {
    public static volatile InterfaceC1237880iD1 LIZIZ;
    public static final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"har-service", "startliveio", "rips-session-list", "RedPointManager"});
    public static float LIZJ = 1.0f;

    public static void LIZJ() {
        Task.callInBackground(new Callable() { // from class: X.01Ry
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ThreadConvergenceAB", 1);
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("thread_convergence_ab_new", ABManager.getInstance().getIntValue(true, "thread_convergence_ab", 31744, 0));
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("thread_convergence_count_ab", ABManager.getInstance().getIntValue(true, "thread_convergence_count_ab", 31744, 65568));
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong("thread_dredge_interval_ab", ABManager.getInstance().getLongValue(true, "thread_dredge_interval_ab", 31744, 0L));
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong("thread_serious_block_ab", ABManager.getInstance().getLongValue(true, "thread_serious_block_ab", 31744, 5000L));
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong("thread_scheduled_keep_alive_time_new", ABManager.getInstance().getLongValue(true, "thread_scheduled_keep_alive_time", 31744, 1000L));
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeBoolean("thread_block_monitor_ab", ABManager.getInstance().getBooleanValue(true, "thread_block_monitor_ab", 31744, false));
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                if (ProcessUtils.isMainProcess(appContextManager.getApplicationContext())) {
                    boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "thread_filter_keva_ab", 31744, false);
                    try {
                        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(appContextManager.getApplicationContext()) + "/kevafilter.cfg");
                        if (booleanValue) {
                            if (!file.exists()) {
                                file.createNewFile();
                            }
                        } else if (file.exists()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.thr10", "u", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                Intrinsics.checkNotNull(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo);
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("thread_convergence_2", ABManager.getInstance().getIntValue(true, "thread_convergence_2", 31744, 0));
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong("pivotal_thread_config", ABManager.getInstance().getLongValue(true, "pivotal_thread_config", 31744, 10054864050550L));
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("thread_prestart_count", ABManager.getInstance().getIntValue(true, "thread_prestart_count", 31744, 48));
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("resource_thread_keep_alive_time_ab", ABManager.getInstance().getIntValue(true, "resource_thread_keep_alive_time_ab", 31744, 60060060));
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("resource_thread_dredge_config", ABManager.getInstance().getIntValue(true, "resource_thread_dredge_config", 31744, 1010101010));
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("fold_buffer_config", ABManager.getInstance().getIntValue(true, "fold_buffer_config", 31744, -1));
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("thread_convergence_opt_config", ABManager.getInstance().getIntValue(true, "thread_convergence_opt_config", 31744, 0));
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("thread_concurrency_exp", ABManager.getInstance().getIntValue(true, "thread_concurrency_exp", 31744, 0));
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("buffer_size_config", ABManager.getInstance().getIntValue(true, "buffer_size_config", 31744, 0));
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeBoolean("handler_thread_reuse_v2", ABManager.getInstance().getBooleanValue(true, "handler_thread_reuse_v2", 31744, false));
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("buffer_thread_priority", ABManager.getInstance().getIntValue(true, "buffer_thread_priority", 31744, 20));
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeBoolean("thread_lifecycle_observer", ABManager.getInstance().getBooleanValue(true, "super_thread_lifecycle_observer", 31744, false));
                return Unit.INSTANCE;
            }
        });
    }

    public static ThreadPoolExecutor LIZ() {
        if ((((Number) PlayerEnginePoolExemptExp.LIZ.getValue()).intValue() & 1) == 1) {
            ThreadPoolExecutor threadPoolExecutorNewThreadPool = NewThreadPoolHelper.INSTANCE.newThreadPool(5, 5, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ExemptThreadFactory("engine", false, false), new ThreadPoolExecutor.AbortPolicy());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(threadPoolExecutorNewThreadPool, true);
            return threadPoolExecutorNewThreadPool;
        }
        return null;
    }

    public static Executor LIZIZ(int i, long j) {
        ThreadPoolExecutor threadPoolExecutorNewThreadPool = NewThreadPoolHelper.INSTANCE.newThreadPool(0, i, j, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ExemptThreadFactory("pivotal-pool", false, true), new RejectedExecutionHandler() { // from class: X.0IFK
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                throw new RuntimeException("reject handler");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(threadPoolExecutorNewThreadPool, true);
        return threadPoolExecutorNewThreadPool;
    }
}
