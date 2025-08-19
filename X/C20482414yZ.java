package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14yZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20482414yZ {
    public static PthreadTimer LIZJ;
    public static C20482514ya LIZLLL;
    public static final float LJ;
    public static final C20482414yZ LJFF = new C20482414yZ();
    public static final CopyOnWriteArraySet<InterfaceC20483514yk> LIZ = new CopyOnWriteArraySet<>();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    static {
        float f = 1.0f;
        LJ = 1.0f;
        SharePrefHelper sharePrefHelper = SharePrefHelper.getInstance();
        if (sharePrefHelper.LIZ != null) {
            sharePrefHelper.LIZIZ("timer_interval_ts");
            f = sharePrefHelper.LIZ.getFloat("timer_interval_ts", 1.0f);
        }
        LJ = f;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.14ya] */
    public static void LIZIZ() {
        try {
            if (LIZ.isEmpty()) {
                LuckyDogLogger.i("LuckyCountDownTimer", "timerTriggers is null");
                return;
            }
            if (LIZLLL == null) {
                LuckyDogLogger.i("LuckyCountDownTimer", "timerTask is null");
                LIZLLL = new TransmitTimerTask() { // from class: X.14ya
                    public CallbackRunnable _d_p;

                    @Override // java.util.TimerTask, java.lang.Runnable
                    public final void run() {
                        try {
                            StackCarrier.replay(this);
                            Iterator<InterfaceC20483514yk> it = C20482414yZ.LIZ.iterator();
                            Intrinsics.checkExpressionValueIsNotNull(it, "timerTriggers.iterator()");
                            while (it.hasNext()) {
                                it.next().LIZLLL(C20482414yZ.LJ);
                            }
                        } finally {
                            StackCarrier.restore(this);
                        }
                    }
                };
            }
            if (LIZJ == null) {
                LuckyDogLogger.i("LuckyCountDownTimer", "timer is null");
                LIZJ = new PthreadTimer("luckydog_new_timer");
            }
            PthreadTimer pthreadTimer = LIZJ;
            if (pthreadTimer == null) {
                Intrinsics.throwNpe();
            }
            C20482514ya c20482514ya = LIZLLL;
            long j = (long) (LJ * 1000);
            pthreadTimer.schedule(c20482514ya, j, j);
            LIZIZ.set(true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.newTimer.tim19.LuckyCountDownTimer", "startTimer", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("LuckyCountDownTimer", th.getMessage());
        }
    }

    public final synchronized void LIZ(InterfaceC20483514yk interfaceC20483514yk) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerTask() task = ");
        sb.append(interfaceC20483514yk.getClass().getSimpleName());
        LuckyDogLogger.i("LuckyCountDownTimer", StringBuilderCache.release(sb));
        CopyOnWriteArraySet<InterfaceC20483514yk> copyOnWriteArraySet = LIZ;
        if (!copyOnWriteArraySet.contains(interfaceC20483514yk)) {
            copyOnWriteArraySet.add(interfaceC20483514yk);
            LuckyDogLogger.i("LuckyCountDownTimer", "registerTask add success");
        }
        if (!LIZIZ.get()) {
            LuckyDogLogger.i("LuckyCountDownTimer", "registerTask() start timer");
            LIZIZ();
        }
    }

    public final synchronized void LIZJ(InterfaceC20483514yk interfaceC20483514yk) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unregisterTask() task = ");
        sb.append(interfaceC20483514yk.getClass().getSimpleName());
        LuckyDogLogger.i("LuckyCountDownTimer", StringBuilderCache.release(sb));
        CopyOnWriteArraySet<InterfaceC20483514yk> copyOnWriteArraySet = LIZ;
        copyOnWriteArraySet.remove(interfaceC20483514yk);
        if (copyOnWriteArraySet.isEmpty()) {
            LuckyDogLogger.i("LuckyCountDownTimer", "unregisterTask() timerTriggers is empty");
            LIZIZ.set(false);
            PthreadTimer pthreadTimer = LIZJ;
            if (pthreadTimer != null) {
                pthreadTimer.cancel();
            }
            LIZJ = null;
            C20482514ya c20482514ya = LIZLLL;
            if (c20482514ya != null) {
                c20482514ya.cancel();
            }
            LIZLLL = null;
        }
    }
}
