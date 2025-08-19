package X;

import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.opt.DelayRenderModule;
import com.bytedance.locallife.aweme.groupon.bizmodule.opt.FeedRenderTriggerReason;
import com.ss.android.ugc.aweme.basic.experiment.NearbyCommonHalfTTIOpt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0byo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C998430byo implements InterfaceC998360byh {
    public final InterfaceC998410bym LIZ;
    public final C1001530c3o LIZIZ;
    public final Handler LIZJ;
    public final DelayRenderModule LIZLLL;
    public boolean LJ;
    public RunnableC998420byn LJFF;
    public int LJI;

    @Override // X.InterfaceC998360byh
    public final int LIZJ() {
        return this.LJI;
    }

    @Override // X.InterfaceC998360byh
    public final DelayRenderModule LJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC998360byh
    public final boolean LIZ() {
        Integer numValueOf;
        C1001530c3o c1001530c3o = this.LIZIZ;
        if (c1001530c3o != null) {
            numValueOf = Integer.valueOf(c1001530c3o.LJ());
        } else {
            numValueOf = null;
        }
        if ((C547560LSt.LIZIZ(0, numValueOf) <= 0 && !NearbyCommonHalfTTIOpt.LIZ()) || this.LJ) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC998360byh
    public final void LIZLLL(final FeedRenderTriggerReason reason) {
        RunnableC998420byn runnableC998420byn;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            if (LIZ() && (runnableC998420byn = this.LJFF) != null) {
                runnableC998420byn.run();
                return;
            }
            return;
        }
        this.LIZJ.post(new Runnable(reason) { // from class: X.0byr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RunnableC998420byn runnableC998420byn2;
                C998430byo c998430byo = this.a;
                if (c998430byo.LIZ() && (runnableC998420byn2 = c998430byo.LJFF) != null) {
                    runnableC998420byn2.run();
                }
            }
        });
    }

    public C998430byo(InterfaceC998410bym renderCallback, C1001530c3o c1001530c3o, Handler handler) {
        Intrinsics.checkNotNullParameter(renderCallback, "renderCallback");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZ = renderCallback;
        this.LIZIZ = c1001530c3o;
        this.LIZJ = handler;
        this.LIZLLL = DelayRenderModule.DIAMOND;
    }

    @Override // X.InterfaceC998360byh
    public final void LIZIZ(int i, Runnable renderTask, NearbyC2FmpManager nearbyC2FmpManager) {
        Intrinsics.checkNotNullParameter(renderTask, "renderTask");
        if (LIZ()) {
            this.LJI = i;
            this.LJFF = new RunnableC998420byn(this, renderTask, nearbyC2FmpManager);
            C1001530c3o c1001530c3o = this.LIZIZ;
            if (c1001530c3o != null) {
                this.LIZJ.postDelayed(new Runnable() { // from class: X.0byt
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZLLL(FeedRenderTriggerReason.TIMEOUT);
                    }
                }, c1001530c3o.LIZ());
            }
        }
    }
}
