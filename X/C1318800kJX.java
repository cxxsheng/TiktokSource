package X;

import android.os.Handler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.countdown.task.state.CountDownCancelToken;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.countdown.task.state.CountDownTaskState;
import com.ss.android.ugc.aweme.compliance.protection.timingclose.countdown.task.state.CountDownTaskType;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0kJX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1318800kJX {
    public final long LIZ;
    public final Handler LIZIZ;
    public final CountDownTaskType LIZJ;
    public final InterfaceC1318900kJh LIZLLL;
    public CountDownTaskState LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public final RunnableC1318830kJa LJIIIIZZ;

    public final long LIZ() {
        long jLIZ = C1106210eme.LIZ() - this.LJFF;
        long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(this.LJI - jLIZ, 0L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ.getTag());
        sb.append(" 本次倒计时已经过时间 ");
        sb.append(jLIZ);
        sb.append(" 倒计时剩余时间 ");
        sb.append(jCoerceAtLeast);
        sb.append(" ms");
        C1318880kJf.LIZ(StringBuilderCache.release(sb));
        return jCoerceAtLeast;
    }

    public final long LIZJ() {
        int i = C0ULJ.LIZ[this.LJ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return 0L;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return this.LJI;
            }
            return LIZ();
        }
        return this.LIZ;
    }

    public final void LIZLLL() {
        if (this.LJ == CountDownTaskState.RUNNING) {
            this.LJ = CountDownTaskState.PAUSED;
            QmiHandler.removeCallbacks2(this.LIZIZ, this.LJIIIIZZ);
            this.LJI = LIZ();
            this.LJII = C1106210eme.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZJ.getTag());
            sb.append(" 暂停倒计时 ");
            C1318880kJf.LIZ(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZJ.getTag());
        sb2.append(" 只有在 RUNNING 状态才能暂停倒计时");
        C1318880kJf.LIZ(StringBuilderCache.release(sb2));
    }

    public final void LJ() {
        if (this.LJ == CountDownTaskState.PAUSED) {
            this.LJ = CountDownTaskState.RUNNING;
            this.LJFF = C1106210eme.LIZ();
            this.LIZIZ.postDelayed(this.LJIIIIZZ, this.LJI);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZJ.getTag());
            sb.append(" 恢复倒计时 当前时间 ");
            sb.append(this.LJFF);
            sb.append(" 倒计时剩余时间 ");
            sb.append(this.LJI);
            sb.append(" ms");
            C1318880kJf.LIZ(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZJ.getTag());
        sb2.append(" 只有在 PAUSED 状态才能恢复倒计时");
        C1318880kJf.LIZ(StringBuilderCache.release(sb2));
    }

    public final void LJFF() {
        if (this.LJ == CountDownTaskState.INIT) {
            this.LJ = CountDownTaskState.RUNNING;
            this.LJFF = C1106210eme.LIZ();
            long j = this.LIZ;
            this.LJI = j;
            this.LIZIZ.postDelayed(this.LJIIIIZZ, j);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZJ.getTag());
            sb.append(" 开始倒计时任务 当前时间 ");
            sb.append(this.LJFF);
            sb.append(" 倒计时总时间 ");
            sb.append(this.LJI);
            sb.append(" ms");
            C1318880kJf.LIZ(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZJ.getTag());
        sb2.append(" 只有在 INIT 状态才能开始倒计时状态, 当前状态 ");
        sb2.append(this.LJ);
        C1318880kJf.LIZ(StringBuilderCache.release(sb2));
    }

    public final void LIZIZ(CountDownCancelToken why) {
        Intrinsics.checkNotNullParameter(why, "why");
        QmiHandler.removeCallbacks2(this.LIZIZ, this.LJIIIIZZ);
        this.LJ = CountDownTaskState.END;
        this.LJFF = 0L;
        this.LJI = 0L;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ.getTag());
        sb.append(" 倒计时任务被取消,原因: ");
        sb.append(why.getReason());
        C1318880kJf.LIZ(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0kJa] */
    public C1318800kJX(long j, TransmitHandler mainThreadHandler, CountDownTaskType type, C1318890kJg countDownListener) {
        Intrinsics.checkNotNullParameter(mainThreadHandler, "mainThreadHandler");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(countDownListener, "countDownListener");
        this.LIZ = j;
        this.LIZIZ = mainThreadHandler;
        this.LIZJ = type;
        this.LIZLLL = countDownListener;
        this.LJ = CountDownTaskState.INIT;
        this.LJIIIIZZ = new Runnable() { // from class: X.0kJa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJ = CountDownTaskState.END;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.a.LIZJ.getTag());
                sb.append(" 倒计时结束");
                C1318880kJf.LIZ(StringBuilderCache.release(sb));
                this.a.LIZLLL.onFinish();
            }
        };
    }
}
