package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.minigame.merge.appbase.base.thread.Scheduler;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;

/* renamed from: X.0J9U, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J9U {
    public static boolean LIZ() {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(Runnable runnable) {
        if (LIZ()) {
            ThreadPools.defaults().execute(runnable);
        } else {
            BdpPool.directRun(runnable);
        }
    }

    public static void LJ(Runnable runnable) {
        if (LIZ()) {
            BdpPool.directRun(runnable);
            return;
        }
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.head();
        builder.onMain();
        builder.runnable(runnable);
        builder.start();
    }

    public static void LIZJ(Runnable runnable, long j) {
        if (j <= 0) {
            BdpPool.runOnMain(runnable);
        } else {
            BdpPool.postMain(j, runnable);
        }
    }

    public static void LIZLLL(Runnable runnable, boolean z) {
        if (LIZ() && z) {
            BdpPool.directRun(runnable);
        } else {
            BdpPool.runOnMain(runnable);
        }
    }

    public static void LJFF(Runnable runnable, Scheduler scheduler, boolean z) {
        if (!z && !LIZ()) {
            BdpPool.directRun(runnable);
        } else {
            scheduler.execute(runnable);
        }
    }
}
