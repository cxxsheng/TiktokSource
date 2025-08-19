package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapphost.ubasicbase.stark.download.base.DownloadState;
import com.minigame.merge.miniapphost.ubasicbase.stark.download.impl.ADownloadTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JMi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C494930JMi {
    public volatile ConcurrentMap<String, ADownloadTask> LIZ = new ConcurrentHashMap();
    public final ExecutorService LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(10);

    public final ADownloadTask LIZIZ(String str) {
        if (((ConcurrentHashMap) this.LIZ).containsKey(str)) {
            return (ADownloadTask) ((ConcurrentHashMap) this.LIZ).get(str);
        }
        return null;
    }

    public final void LIZ(ADownloadTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        task.setInternalCallback(new InterfaceC494980JMn() { // from class: X.0JMj
            @Override // X.InterfaceC494980JMn
            public final void onDownloadPaused(ADownloadTask aDownloadTask, long j, long j2) {
            }

            @Override // X.InterfaceC494980JMn
            public final void onDownloadProgress(ADownloadTask task2, long j, long j2) {
                Intrinsics.checkNotNullParameter(task2, "task");
            }

            @Override // X.InterfaceC494980JMn
            public final void onDownloadStart(ADownloadTask task2) {
                Intrinsics.checkNotNullParameter(task2, "task");
            }

            @Override // X.InterfaceC494980JMn
            public final void onDownloadSuccess(ADownloadTask task2) {
                Intrinsics.checkNotNullParameter(task2, "task");
                try {
                    C494930JMi c494930JMi = this.a;
                    String taskId = task2.getTaskId();
                    c494930JMi.getClass();
                    try {
                        ((ConcurrentHashMap) c494930JMi.LIZ).remove(taskId);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.do.im.ado1", "rem", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.mi.me.min1.ubasicbase.sta.do.im.ADownloadControl$enqueue$1", "odowsu", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }

            @Override // X.InterfaceC494980JMn
            public final void onDownloadError(ADownloadTask aDownloadTask, int i, String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                if (aDownloadTask != null) {
                    try {
                        if (aDownloadTask.getTotalSize() > 0 && aDownloadTask.getLoadedSize() > 0 && (aDownloadTask.getLoadedSize() * 100) / aDownloadTask.getTotalSize() > 5) {
                            return;
                        }
                        aDownloadTask.cancel$minigame_basic_release();
                        C494930JMi c494930JMi = this.a;
                        String taskId = aDownloadTask.getTaskId();
                        c494930JMi.getClass();
                        try {
                            ((ConcurrentHashMap) c494930JMi.LIZ).remove(taskId);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.do.im.ado1", "rem", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.mi.me.min1.ubasicbase.sta.do.im.ADownloadControl$enqueue$1", "onDownloadError", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }
            }
        });
        if (!((ConcurrentHashMap) this.LIZ).containsKey(task.getTaskId())) {
            ((ConcurrentHashMap) this.LIZ).put(task.getTaskId(), task);
        }
        if (task.getTaskState() == DownloadState.IDLE) {
            final ALambdaS842S0100000_11 aLambdaS842S0100000_11 = new ALambdaS842S0100000_11(task, 474);
            this.LIZIZ.execute(new Runnable(aLambdaS842S0100000_11) { // from class: X.0JMk
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS842S0100000_11, "function");
                    this.a = aLambdaS842S0100000_11;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        }
    }
}
