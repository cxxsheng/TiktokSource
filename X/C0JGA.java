package X;

import Y.ARunnableS347S0100000_11;
import android.util.Pair;
import android.view.Choreographer;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0JGA, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JGA extends C0JGN implements Choreographer.FrameCallback {
    public long d;
    public int e;
    public final Choreographer f;
    public WeakReference<C305640Brj> g;
    public final LinkedList<Pair<Boolean, Integer>> h;
    public final AtomicInteger i;

    @Override // X.C0JGN
    public final void LIZ() {
        this.f.postFrameCallback(this);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (this.d == -1) {
            this.d = j;
            this.e = 0;
        }
        long j2 = j - this.d;
        if (j2 > TimeUnit.MILLISECONDS.toNanos(200L)) {
            int iRound = Math.round(((this.e * 1.0f) * TimeUnit.SECONDS.toNanos(1L)) / j2);
            this.h.offer(new Pair<>(Boolean.valueOf(!((MiniAppStatusService) this.a.getService(MiniAppStatusService.class)).getForeBackgroundManager().LIZIZ), Integer.valueOf(iRound)));
            if (this.h.size() > 30) {
                this.h.pollFirst();
            }
            this.i.set(iRound);
            this.d = -1L;
            if (this.g != null) {
                BdpPool.runOnMain(new ARunnableS347S0100000_11(this, 21));
                return;
            }
            return;
        }
        this.e++;
        this.f.postFrameCallback(this);
    }

    public C0JGA(BdpAppContext bdpAppContext, Choreographer choreographer) {
        this(bdpAppContext, choreographer, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
    }

    public final void LIZJ(C0JGH c0jgh, boolean z) {
        if (this.h.isEmpty()) {
            return;
        }
        Iterator<Pair<Boolean, Integer>> it = this.h.iterator();
        long jMin = 2147483647L;
        long jMax = -2147483648L;
        float f = 0.0f;
        int i = 0;
        while (it.hasNext()) {
            Pair<Boolean, Integer> next = it.next();
            if (next != null && ((Boolean) next.first).booleanValue() == z) {
                int iIntValue = ((Integer) next.second).intValue();
                long j = iIntValue;
                jMin = Math.min(jMin, j);
                jMax = Math.max(jMax, j);
                f += iIntValue;
                i++;
            }
        }
        if (i > 0) {
            c0jgh.LIZLLL = f / i;
            c0jgh.LJ = jMin;
            c0jgh.LJFF = jMax;
            c0jgh.LIZJ = i;
        }
    }

    public C0JGA(BdpAppContext bdpAppContext, Choreographer choreographer, long j) {
        super(bdpAppContext, j - 1);
        this.d = -1L;
        this.h = new LinkedList<>();
        this.i = new AtomicInteger(0);
        this.f = choreographer;
    }

    @Override // X.C0JGN
    public final synchronized void LIZIZ(C0JGH c0jgh, C0JGH c0jgh2, boolean z) {
        try {
            LIZJ(c0jgh, false);
            LIZJ(c0jgh2, true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.mon.FpsMonitorTask", "flu", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("flush error: ");
            sb.append(th.getMessage());
            BdpLogger.e("FpsMonitorTask", StringBuilderCache.release(sb));
        }
        this.h.clear();
    }
}
