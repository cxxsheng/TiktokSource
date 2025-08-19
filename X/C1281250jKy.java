package X;

import Y.AObjectS318S0100000_27;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.legoImp.task.TTWebViewInitTask;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.0jKy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1281250jKy implements InterfaceC1281260jKz {
    public final /* synthetic */ TTWebViewInitTask LIZ;

    public C1281250jKy(TTWebViewInitTask tTWebViewInitTask) {
        this.LIZ = tTWebViewInitTask;
    }

    public final void LIZ(Runnable runnable, TTWebSdk.ScheduleTaskType scheduleTaskType) {
        int i = C1281320jL5.LIZIZ[scheduleTaskType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    ((ConcurrentLinkedQueue) this.LIZ.LIZJ.a).add(runnable);
                }
            } else {
                ((ConcurrentLinkedQueue) this.LIZ.LIZIZ.a).add(runnable);
            }
        } else {
            ((ConcurrentLinkedQueue) this.LIZ.LIZ.a).add(runnable);
        }
        this.LIZ.LIZ();
    }

    public final void LIZIZ(Runnable runnable, TTWebSdk.TaskType taskType) {
        try {
            int i = C1281320jL5.LIZ[taskType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        ThreadPoolHelper.getDefaultExecutor().execute(runnable);
                        return;
                    } else {
                        ThreadPoolHelper.getSerialExecutor().execute(runnable);
                        return;
                    }
                }
                AwemePaasTargetUtilsKt.call(new AObjectS318S0100000_27(runnable, 11));
                return;
            }
            ThreadPoolHelper.getIOExecutor().execute(runnable);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.TTWebViewInitTask$5", "postTask", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
