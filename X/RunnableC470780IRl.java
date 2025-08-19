package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0IRl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC470780IRl implements Runnable {
    public static final RunnableC470780IRl a = new RunnableC470780IRl();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        C19946012uF.LIZ(new Runnable() { // from class: X.0IRg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                C470720IRf c470720IRf = C470720IRf.LIZ;
                if (!C470720IRf.LIZLLL) {
                    synchronized (c470720IRf) {
                        if (!C470720IRf.LIZLLL) {
                            C470720IRf.LIZLLL = true;
                        }
                    }
                }
                C470720IRf.LJII = false;
                for (C470740IRh c470740IRhPoll = C470720IRf.LJIIIIZZ.poll(); c470740IRhPoll != null; c470740IRhPoll = C470720IRf.LJIIIIZZ.poll()) {
                    int i = c470740IRhPoll.LIZ;
                    ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay = null;
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i == 4) {
                                    C470720IRf.LIZ.onEventReal(c470740IRhPoll.LIZIZ);
                                }
                            } else {
                                C470720IRf c470720IRf2 = C470720IRf.LIZ;
                                long jLJII = c470740IRhPoll.LIZIZ.LJII("now");
                                C0IRZ c0irz = C0IRZ.LIZ;
                                C470720IRf.LIZ(jLJII, LiveAudienceAvatarConfig.DEFAULT);
                            }
                        } else {
                            C470720IRf c470720IRf3 = C470720IRf.LIZ;
                            C19948512ue c19948512ue = c470740IRhPoll.LIZIZ;
                            long jLJII2 = c19948512ue.LJII("now");
                            long jLJII3 = c19948512ue.LJII("foregroundDuration");
                            ScheduledFuture<?> scheduledFuture = C470760IRj.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onAppBackground timerTaskDelay:");
                            if (C470760IRj.LIZIZ != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            sb.append(z);
                            StringBuilderCache.release(sb);
                            ScheduledFuture<?> scheduledFuture2 = C470760IRj.LIZIZ;
                            if (scheduledFuture2 != null) {
                                scheduledFuture2.cancel(false);
                                C470760IRj.LIZIZ = null;
                            }
                            C0IRZ.LIZ.LIZ(jLJII2);
                            C0IRZ.LJII.LIZ(jLJII3, "stay_time");
                            C0IRZ.LJI.storeInt("daily_rpt_cnt", C0IRZ.LJ);
                            C470720IRf.LIZ(jLJII2, "terminate");
                        }
                    } else {
                        C470720IRf c470720IRf4 = C470720IRf.LIZ;
                        C19948512ue c19948512ue2 = c470740IRhPoll.LIZIZ;
                        long jLJII4 = c19948512ue2.LJII("now");
                        c19948512ue2.LJII("backgroundDuration");
                        ScheduledFuture<?> scheduledFuture3 = C470760IRj.LIZIZ;
                        ScheduledExecutorService scheduledExecutorServiceLIZLLL = C20011913Bq.LIZLLL();
                        if (scheduledExecutorServiceLIZLLL != null) {
                            RunnableC470800IRn runnableC470800IRn = C470760IRj.LIZJ;
                            long j = C470760IRj.LIZ;
                            scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceLIZLLL.scheduleWithFixedDelay(runnableC470800IRn, j, j, TimeUnit.MILLISECONDS);
                        }
                        C470760IRj.LIZIZ = scheduledFutureScheduleWithFixedDelay;
                        C0IRZ.LIZ.LIZ(jLJII4);
                        C470720IRf.LIZ(jLJII4, "init");
                    }
                }
            }
        });
    }
}
