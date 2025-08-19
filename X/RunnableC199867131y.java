package X;

import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.ml.infra.TriggerEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.131y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class RunnableC199867131y implements Runnable, InterfaceC19936012sd {
    public CallbackRunnable _d_p;
    public final C199866131x a;
    public final TriggerEvent b;
    public ScheduledFuture<?> c;

    public final void LIZ() {
        C19946012uF.LIZ(new Runnable() { // from class: X.1321
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ScheduledFuture<?> scheduledFuture = this.a.c;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
            }
        });
        this.c = null;
        if (this.b.getOnlyRunInFront()) {
            SmartServiceManager.Companion.instance().LIZLLL("app_background", this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.a.LIZJ) {
            return;
        }
        C19948512ue c19948512ue = new C19948512ue();
        if (this.a.LIZIZ(this.b, c19948512ue)) {
            this.a.LIZ(this.b, c19948512ue);
        }
        if (this.b.getRunTimes() >= this.b.getRepeatCnt()) {
            C20011913Bq.LIZIZ(32L, new Runnable() { // from class: X.1323
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ();
                }
            });
        }
    }

    public RunnableC199867131y(C199866131x entry, TriggerEvent triggerEvent) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(triggerEvent, "triggerEvent");
        this.a = entry;
        this.b = triggerEvent;
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, "app_background") && this.b.getOnlyRunInFront()) {
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay = null;
            if (AppMonitor.INSTANCE.isAppBackground()) {
                ScheduledFuture<?> scheduledFuture = this.c;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.c = null;
                return;
            }
            if (this.c != null || this.b.getRunTimes() >= this.b.getRepeatCnt()) {
                return;
            }
            ScheduledExecutorService scheduledExecutorServiceLIZLLL = C20011913Bq.LIZLLL();
            if (scheduledExecutorServiceLIZLLL != null) {
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceLIZLLL.scheduleWithFixedDelay(this, this.b.getDelay(), this.b.getInterval(), TimeUnit.MILLISECONDS);
            }
            this.c = scheduledFutureScheduleWithFixedDelay;
        }
    }
}
