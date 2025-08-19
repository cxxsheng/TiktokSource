package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* renamed from: X.1H06, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1H06 extends TransmitThread {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean I;
    public C1H0B L;
    public final WeakReference<C1H05> M;
    public CallbackRunnable _d_p;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    /* renamed from: J, reason: collision with root package name */
    public final ArrayList<Runnable> f4953J = new ArrayList<>();
    public boolean K = true;
    public int E = 0;
    public int F = 0;
    public boolean H = true;
    public int G = 1;

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            LIZLLL();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public final void stopEglSurfaceLocked() {
        if (this.C) {
            this.C = false;
            this.L.LIZIZ();
        }
    }

    public final boolean readyToDraw() {
        if (!this.x && this.y && !this.z && this.E > 0 && this.F > 0) {
            if (this.H || this.G == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void stopEglContextLocked() {
        if (this.B) {
            this.L.LIZJ();
            this.B = false;
            C1H07 c1h07 = C1H05.l;
            if (c1h07.LJ == this) {
                c1h07.LJ = null;
            }
            c1h07.notifyAll();
        }
    }

    public final void LIZLLL() {
        ThreadMethodProxy.setName(this, "GLThread " + getId());
        try {
            guardedRun();
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.alp.glt1", "com_ss_android_ugc_aweme_live_alphaplayer_GLTextureView$GLThread_fork_by_async_run", "java/lang/InterruptedException", ProfileManager.VERSION);
        } catch (Throwable th) {
            C1H05.l.LIZLLL(this);
            throw th;
        }
        C1H05.l.LIZLLL(this);
    }

    public final void requestExitAndWait() {
        C1H07 c1h07 = C1H05.l;
        synchronized (c1h07) {
            this.u = true;
            c1h07.notifyAll();
            while (!this.v) {
                try {
                    C1H05.l.wait();
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.alp.glt1", "reexiandwa", "java/lang/InterruptedException", ProfileManager.VERSION);
                    ThreadMethodProxy.currentThread().interrupt();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:200:0x0124 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x013d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void guardedRun() {
        /*
            Method dump skipped, instructions count: 584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1H06.guardedRun():void");
    }

    public C1H06(WeakReference<C1H05> weakReference) {
        this.M = weakReference;
    }

    public final void setRenderMode(int i) {
        if (i >= 0 && i <= 1) {
            C1H07 c1h07 = C1H05.l;
            synchronized (c1h07) {
                this.G = i;
                c1h07.notifyAll();
            }
            return;
        }
        throw new IllegalArgumentException("renderMode");
    }
}
