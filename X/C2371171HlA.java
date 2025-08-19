package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1HlA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2371171HlA extends AbstractC2371131Hl6 {
    public static final C2371171HlA LJ = new C2371171HlA();
    public static long LJFF;

    @Override // X.AbstractC2371131Hl6
    public final void LIZ(long j) {
        this.LIZLLL = true;
        this.LIZIZ.postDelayed(new Runnable() { // from class: X.1Hl8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RunnableC2334061GHx runnableC2334061GHxPoll;
                try {
                    runnableC2334061GHxPoll = C2371171HlA.LJ.LIZ.poll();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.nun.im.sch4.exe.DynamicIntervalDSExecutor$execute$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    runnableC2334061GHxPoll = null;
                }
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (runnableC2334061GHxPoll != null) {
                    runnableC2334061GHxPoll.run();
                }
                C2371171HlA c2371171HlA = C2371171HlA.LJ;
                C2371171HlA.LJFF = SystemClock.uptimeMillis() - jUptimeMillis;
                C2371171HlA c2371171HlA2 = C2371171HlA.LJ;
                if (c2371171HlA2.LIZ.size() > 0) {
                    c2371171HlA2.LIZ(RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(C2371171HlA.LJFF * 2, c2371171HlA2.LIZJ.LIZ()), c2371171HlA2.LIZJ.LJI()));
                } else {
                    c2371171HlA2.LIZLLL = false;
                }
            }
        }, j);
    }
}
