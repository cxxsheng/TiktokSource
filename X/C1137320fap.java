package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckybird.commonability.timer.TimerState;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.PlayVideoTask$updateCountDownData$1;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0fap, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1137320fap {
    public InterfaceC1137460fb3 LIZ;
    public long LIZIZ;
    public long LIZJ;
    public final String LIZLLL;
    public float LJ;
    public long LJFF;
    public ScheduledFuture<?> LJI;
    public TimerState LJII;
    public final Lazy LJIIIIZZ;

    public final void LIZLLL() {
        LJII();
        this.LIZ = null;
    }

    public final boolean LIZJ() {
        if (this.LJII == TimerState.RUNNING) {
            return true;
        }
        return false;
    }

    public final synchronized void LIZ() {
        C1137170faa.LIZ(4, "CountDownTimer", "Cancelling scheduled task");
        ScheduledFuture<?> scheduledFuture = this.LJI;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        this.LJI = null;
    }

    public final void LJII() {
        TimerState timerState = this.LJII;
        TimerState timerState2 = TimerState.STOPPED;
        if (timerState != timerState2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Timer stopping, state transitioning from ");
            sb.append(this.LJII);
            sb.append(" to STOPPED");
            C1137170faa.LIZ(4, "CountDownTimer", StringBuilderCache.release(sb));
            this.LJII = timerState2;
            LIZ();
            InterfaceC1137460fb3 interfaceC1137460fb3 = this.LIZ;
            if (interfaceC1137460fb3 != null) {
                interfaceC1137460fb3.onStopped();
                return;
            }
            return;
        }
        C1137170faa.LIZ(6, "CountDownTimer", "Stop failed: timer has already stopped");
    }

    public final void LJI() {
        if (this.LJII != TimerState.IDLE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Start rejected: invalid state (");
            sb.append(this.LJII);
            sb.append(')');
            C1137170faa.LIZ(6, "CountDownTimer", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Timer started with duration: ");
        sb2.append(this.LIZIZ);
        sb2.append(" ms, rate: ");
        sb2.append(this.LJ);
        C1137170faa.LIZ(4, "CountDownTimer", StringBuilderCache.release(sb2));
        this.LJII = TimerState.RUNNING;
        InterfaceC1137460fb3 interfaceC1137460fb3 = this.LIZ;
        if (interfaceC1137460fb3 != null) {
            interfaceC1137460fb3.onStart();
        }
        LJFF(this.LIZIZ);
    }

    public final void LJIIIIZZ(float f) {
        if (f < 0.0f) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        this.LJFF = (long) (this.LIZIZ * (1.0f - f));
    }

    public final void LIZIZ(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Attempting to change rate to: ");
        sb.append(f);
        C1137170faa.LIZ(3, "CountDownTimer", StringBuilderCache.release(sb));
        if (f <= 0.0f) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Rate change failed: rate cannot be zero or negative (");
            sb2.append(f);
            sb2.append(')');
            C1137170faa.LIZ(6, "CountDownTimer", StringBuilderCache.release(sb2));
            return;
        }
        this.LJ = f;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Rate changed to: ");
        sb3.append(this.LJ);
        C1137170faa.LIZ(4, "CountDownTimer", StringBuilderCache.release(sb3));
    }

    public final synchronized void LJFF(long j) {
        boolean z;
        if (this.LJI == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            C1137170faa.LIZ(6, "CountDownTimer", "Schedule warning: previous scheduled task not null");
        }
        ScheduledFuture<?> scheduledFuture = this.LJI;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        this.LJFF = j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Scheduling at fixed rate: duration=");
        sb.append(j);
        sb.append(" ms, interval=");
        sb.append(this.LIZJ);
        sb.append(" ms");
        C1137170faa.LIZ(4, "CountDownTimer", StringBuilderCache.release(sb));
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        this.LJI = ((ScheduledExecutorService) this.LJIIIIZZ.getValue()).scheduleAtFixedRate(new Runnable() { // from class: X.0far
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1137320fap c1137320fap = this.a;
                TimerState timerState = c1137320fap.LJII;
                TimerState timerState2 = TimerState.RUNNING;
                if (timerState == timerState2) {
                    c1137320fap.LJFF = MathKt__MathJVMKt.roundToLong(c1137320fap.LJFF - (c1137320fap.LIZJ * c1137320fap.LJ));
                    C1137320fap c1137320fap2 = this.a;
                    if (c1137320fap2.LJFF <= 0) {
                        if (c1137320fap2.LJII == timerState2) {
                            c1137320fap2.LIZ();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Timer finished, time remaining: ");
                            sb2.append(this.a.LJFF);
                            sb2.append(" ms");
                            C1137170faa.LIZ(4, "CountDownTimer", StringBuilderCache.release(sb2));
                            C1137320fap c1137320fap3 = this.a;
                            c1137320fap3.LJII = TimerState.FINISHED;
                            InterfaceC1137460fb3 interfaceC1137460fb3 = c1137320fap3.LIZ;
                            if (interfaceC1137460fb3 != null) {
                                interfaceC1137460fb3.onFinish();
                                return;
                            }
                            return;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Finish failed: invalid state (");
                        sb3.append(this.a.LJII);
                        sb3.append(')');
                        C1137170faa.LIZ(6, "CountDownTimer", StringBuilderCache.release(sb3));
                        return;
                    }
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    if (booleanRef2.element) {
                        booleanRef2.element = false;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("First tick, time remaining: ");
                        sb4.append(this.a.LJFF);
                        sb4.append(" ms");
                        C1137170faa.LIZ(3, "CountDownTimer", StringBuilderCache.release(sb4));
                    }
                    C1137320fap c1137320fap4 = this.a;
                    InterfaceC1137460fb3 interfaceC1137460fb32 = c1137320fap4.LIZ;
                    if (interfaceC1137460fb32 == null) {
                        return;
                    }
                    interfaceC1137460fb32.onTick(c1137320fap4.LJFF);
                    return;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("Scheduled task running in invalid state (");
                sb5.append(this.a.LJII);
                sb5.append(')');
                C1137170faa.LIZ(6, "CountDownTimer", StringBuilderCache.release(sb5));
            }
        }, 0L, this.LIZJ, TimeUnit.MILLISECONDS);
    }

    public final void LJ(long j, long j2) {
        if (this.LJII == TimerState.RUNNING) {
            LJII();
        }
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LJFF = -1L;
        this.LJII = TimerState.IDLE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Timer reset with new duration: ");
        sb.append(this.LIZIZ);
        sb.append(" ms, rate: ");
        sb.append(this.LJ);
        C1137170faa.LIZ(4, "CountDownTimer", StringBuilderCache.release(sb));
    }

    public C1137320fap(PlayVideoTask$updateCountDownData$1 playVideoTask$updateCountDownData$1, long j, long j2, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = playVideoTask$updateCountDownData$1;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = from;
        this.LJ = 1.0f;
        this.LJFF = -1L;
        this.LJII = TimerState.IDLE;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 129));
    }
}
