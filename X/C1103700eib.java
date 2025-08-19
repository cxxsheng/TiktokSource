package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.task.commonmodule.commontemplate.countdowntimer.impl.CountDownTimerComponent;
import com.ss.android.ugc.aweme.task.commontask.videotask.impl.VideoTaskCacheImpl;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.aweme.task.core.api.ITaskService;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.aweme.task.utils.ThreadPoolUtils;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import kotlin.jvm.internal.ALambdaS103S1000000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eib, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103700eib implements C1ILN {
    public final /* synthetic */ CountDownTimerComponent LIZ;

    @Override // X.C1ILN
    public final void onStopped() {
        ALog.i("CountDownTimerComponent2", "timer stop");
    }

    @Override // X.C1ILN
    public final void onFinish() {
        ITask iTask = this.LIZ.LIZIZ;
        if (iTask != null) {
            if (iTask instanceof InterfaceC1103810eim) {
                ((InterfaceC1103810eim) iTask).LJI(0L);
            }
            ITaskService iTaskServiceLJJII = TaskServiceImpl.LJJII();
            if (iTaskServiceLJJII != null) {
                iTaskServiceLJJII.LJJI(iTask);
            }
        }
        InterfaceC1103710eic interfaceC1103710eic = this.LIZ.LJI;
        if (interfaceC1103710eic != null) {
            interfaceC1103710eic.LJFF();
        }
        ALog.i("CountDownTimerComponent2", "timer finish");
    }

    @Override // X.C1ILN
    public final void onStart() {
        CountDownTimerComponent countDownTimerComponent = this.LIZ;
        ITask iTask = countDownTimerComponent.LIZIZ;
        if (iTask instanceof InterfaceC1103810eim) {
            ((InterfaceC1103810eim) iTask).LJI(countDownTimerComponent.LIZJ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("timer start：");
        sb.append(this.LIZ.LIZJ);
        ALog.i("CountDownTimerComponent2", StringBuilderCache.release(sb));
        CountDownTimerComponent countDownTimerComponent2 = this.LIZ;
        long j = countDownTimerComponent2.LIZJ;
        InterfaceC1103710eic interfaceC1103710eic = countDownTimerComponent2.LJI;
        if (interfaceC1103710eic != null) {
            interfaceC1103710eic.LJIIL(j, countDownTimerComponent2.LJ);
        }
    }

    @Override // X.C1ILN
    public final void onPause() {
        int iLIZ;
        C1103760eih c1103760eihLIZIZ;
        C1103750eig c1103750eigLIZ;
        String strLIZIZ;
        C1103760eih c1103760eihLIZIZ2;
        C1103750eig c1103750eigLIZ2;
        ITask iTask = this.LIZ.LIZIZ;
        if (iTask != null && (iTask instanceof InterfaceC1102410egW)) {
            InterfaceC1102410egW interfaceC1102410egW = (InterfaceC1102410egW) iTask;
            C1103720eid c1103720eidLJIJI = interfaceC1102410egW.LIZLLL().LJIJI();
            if (c1103720eidLJIJI != null && (c1103760eihLIZIZ2 = c1103720eidLJIJI.LIZIZ()) != null && (c1103750eigLIZ2 = c1103760eihLIZIZ2.LIZ()) != null) {
                iLIZ = c1103750eigLIZ2.LIZ();
                if (iLIZ > 0) {
                }
            } else {
                iLIZ = 1;
            }
            C1103720eid c1103720eidLJIJI2 = interfaceC1102410egW.LIZLLL().LJIJI();
            if (c1103720eidLJIJI2 != null && (c1103760eihLIZIZ = c1103720eidLJIJI2.LIZIZ()) != null && (c1103750eigLIZ = c1103760eihLIZIZ.LIZ()) != null && (strLIZIZ = c1103750eigLIZ.LIZIZ()) != null) {
                VideoTaskCacheImpl videoTaskCacheImpl = VideoTaskCacheImpl.LIZ;
                String taskKey = interfaceC1102410egW.getTaskKey();
                videoTaskCacheImpl.getClass();
                Intrinsics.checkNotNullParameter(taskKey, "taskKey");
                try {
                    Keva keva = VideoTaskCacheImpl.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("last_show_time_");
                    sb.append(taskKey);
                    String string = keva.getString(StringBuilderCache.release(sb), "");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    if (string.length() > 0) {
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd");
                        if ((simpleDateFormat.parse(simpleDateFormat.format(Calendar.getInstance().getTime())).getTime() - simpleDateFormat.parse(string).getTime()) / 86400000 >= iLIZ) {
                            VideoTaskCacheImpl.LJIIIIZZ(taskKey);
                        }
                    } else {
                        VideoTaskCacheImpl.LJIIIIZZ(taskKey);
                    }
                    ThreadPoolUtils threadPoolUtils = ThreadPoolUtils.INSTANCE;
                    ALambdaS103S1000000_4 aLambdaS103S1000000_4 = new ALambdaS103S1000000_4(strLIZIZ, 6);
                    threadPoolUtils.getClass();
                    ThreadPoolUtils.LJ(aLambdaS103S1000000_4);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.com20.vid4.im.vid50", "canspautoa", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("VideoTaskCacheImpl", "exception when canShowPauseToast " + e);
                }
            }
        }
        ALog.i("CountDownTimerComponent2", "timer pause");
    }

    public C1103700eib(CountDownTimerComponent countDownTimerComponent) {
        this.LIZ = countDownTimerComponent;
    }

    @Override // X.C1ILN
    public final void onTick(long j) {
        CountDownTimerComponent countDownTimerComponent = this.LIZ;
        countDownTimerComponent.LIZJ = j;
        InterfaceC1103710eic interfaceC1103710eic = countDownTimerComponent.LJI;
        if (interfaceC1103710eic != null) {
            interfaceC1103710eic.LIZLLL(j);
        }
        CountDownTimerComponent countDownTimerComponent2 = this.LIZ;
        ITask iTask = countDownTimerComponent2.LIZIZ;
        if (iTask instanceof InterfaceC1103810eim) {
            ((InterfaceC1103810eim) iTask).LJI(countDownTimerComponent2.LIZJ);
        }
        CountDownTimerComponent countDownTimerComponent3 = this.LIZ;
        InterfaceC1103710eic interfaceC1103710eic2 = countDownTimerComponent3.LJI;
        if (interfaceC1103710eic2 != null) {
            interfaceC1103710eic2.LJIIL(j, countDownTimerComponent3.LJ);
        }
    }
}
