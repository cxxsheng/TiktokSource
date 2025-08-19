package X;

import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;

/* renamed from: X.1ICw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2383711ICw extends TransmitThread {
    public CallbackRunnable _d_p;
    public final double u;
    public double v;
    public long w;
    public volatile boolean x;
    public final /* synthetic */ C2383741ICz y;

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            LJFF();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public final void LJFF() throws InterruptedException {
        while (!this.x) {
            try {
                Thread.sleep(this.w);
                LJ();
                LIZLLL();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.fw.fwa1", "com_bytedance_fwatchdog_FWatchDog$FWatchDogWorkThread_fork_by_async_run", "java/lang/Exception", ProfileManager.VERSION);
                this.x = true;
            }
        }
        this.y.LJJI.LIZ("FWatchDog", "work thread stop success!");
    }

    public final void LIZLLL() {
        long jNanoTime = System.nanoTime();
        if (this.y.LJIIIZ >= 0 && jNanoTime - this.y.LJIIIZ > this.y.LJIIJ) {
            C1ID3 c1id3 = this.y.LJJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("1: drop frame， current ");
            sb.append(jNanoTime);
            c1id3.LIZIZ(StringBuilderCache.release(sb));
            if (this.y.LJIIIZ != this.y.LJIJJLI) {
                C2383741ICz c2383741ICz = this.y;
                c2383741ICz.LJIJJLI = c2383741ICz.LJIIIZ;
                AsyncStackHandler.postAtFrontOfQueue(this.y.LJFF(), this.y.LJJIJ);
            }
        }
    }

    public final void LJ() {
        long jNanoTime = System.nanoTime();
        if (this.y.LJIL > 0) {
            C2383741ICz c2383741ICz = this.y;
            if (c2383741ICz.LJIIZILJ > 0) {
                long j = jNanoTime - c2383741ICz.LJIL;
                C2383741ICz c2383741ICz2 = this.y;
                if (j > c2383741ICz2.LJIIZILJ && !c2383741ICz2.LJJ) {
                    this.y.LJJ = true;
                    AsyncStackHandler.sendMessageAtFrontOfQueue(this.y.LJFF(), Message.obtain(this.y.LJFF(), this.y.LJJIJIIJIL));
                    this.y.LJJI.LIZIZ("ooooooo! discover a ANR!");
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2383711ICw(C2383741ICz c2383741ICz, double d, float f) {
        super("FWatchDogWorkThread");
        this.y = c2383741ICz;
        this.u = d;
        double d2 = f;
        this.v = d2;
        this.w = Math.max((long) (c2383741ICz.LJJIIJZLJL * d * d2), 1L);
        C1ID3 c1id3 = c2383741ICz.LJJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current device frame time nano : ");
        sb.append(c2383741ICz.LJIIJJI);
        sb.append("; check interval : ");
        sb.append(this.w);
        sb.append("; check interval time : ");
        sb.append(this.v);
        c1id3.LIZ("FWatchDog", StringBuilderCache.release(sb));
    }
}
