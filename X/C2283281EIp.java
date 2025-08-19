package X;

import android.os.Message;
import android.view.ViewGroup;
import androidx.core.util.Pools;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layout.LiveAsyncLayoutInflater;
import com.bytedance.android.live.core.tetris.utils.TetrisOptABHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import java.util.concurrent.ArrayBlockingQueue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EIp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2283281EIp extends TransmitThread {
    public static final C2283281EIp w;
    public CallbackRunnable _d_p;
    public final ArrayBlockingQueue<C2283301EIr> u = new ArrayBlockingQueue<>(10);
    public final Pools.SynchronizedPool<C2283301EIr> v = new Pools.SynchronizedPool<>(10);

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            LIZLLL();
            throw null;
        } catch (Throwable th) {
            StackCarrier.restore((IContextGetter) this);
            throw th;
        }
    }

    static {
        C2283281EIp c2283281EIp = new C2283281EIp();
        w = c2283281EIp;
        ThreadMethodProxy.start(c2283281EIp);
    }

    public final void LIZLLL() throws InterruptedException {
        ViewGroup viewGroup;
        WeakReference<LiveAsyncLayoutInflater> weakReference;
        Lifecycle lifecycle;
        LiveAsyncLayoutInflater liveAsyncLayoutInflater;
        C2283251EIm c2283251EIm;
        Lifecycle lifecycle2;
        while (true) {
            Boolean fixLeak = TetrisOptABHelper.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(fixLeak, "fixLeak");
            if (fixLeak.booleanValue()) {
                try {
                    C2283301EIr c2283301EIrTake = this.u.take();
                    if (c2283301EIrTake != null) {
                        try {
                            weakReference = c2283301EIrTake.LIZIZ;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.co.tet.lay.liv55", "ruinnwea", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        if (weakReference == null || weakReference.get() == null || c2283301EIrTake.LIZIZ.get().LIZ == null || !(c2283301EIrTake.LIZIZ.get().LIZ.getContext() instanceof LifecycleOwner) || (lifecycle = ((LifecycleOwner) c2283301EIrTake.LIZIZ.get().LIZ.getContext()).getLifecycle()) == null || lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
                            try {
                                WeakReference<LiveAsyncLayoutInflater> weakReference2 = c2283301EIrTake.LIZIZ;
                                if (weakReference2 != null && weakReference2.get() != null && c2283301EIrTake.LIZIZ.get().LIZ != null) {
                                    WeakReference<ViewGroup> weakReference3 = c2283301EIrTake.LIZJ;
                                    if (weakReference3 != null) {
                                        viewGroup = weakReference3.get();
                                    } else {
                                        viewGroup = null;
                                    }
                                    c2283301EIrTake.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(c2283301EIrTake.LIZIZ.get().LIZ, c2283301EIrTake.LJ, viewGroup, false);
                                }
                            } catch (RuntimeException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.l.co.tet.lay.liv55", "ruinnwea", "java/lang/RuntimeException", ProfileManager.VERSION);
                            }
                            try {
                                WeakReference<LiveAsyncLayoutInflater> weakReference4 = c2283301EIrTake.LIZIZ;
                                if (weakReference4 != null && weakReference4.get() != null && c2283301EIrTake.LIZIZ.get().LIZJ != null) {
                                    Message.obtain(c2283301EIrTake.LIZIZ.get().LIZJ, 0, c2283301EIrTake).sendToTarget();
                                }
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.b.a.l.co.tet.lay.liv55", "ruinnwea", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    }
                } catch (InterruptedException e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.a.l.co.tet.lay.liv55", "ruinnwea", "java/lang/InterruptedException", ProfileManager.VERSION);
                }
            } else {
                try {
                    C2283301EIr c2283301EIrTake2 = this.u.take();
                    if (c2283301EIrTake2 == null || (liveAsyncLayoutInflater = c2283301EIrTake2.LIZ) == null || (c2283251EIm = liveAsyncLayoutInflater.LIZ) == null || !(c2283251EIm.getContext() instanceof LifecycleOwner) || (lifecycle2 = ((LifecycleOwner) c2283301EIrTake2.LIZ.LIZ.getContext()).getLifecycle()) == null || lifecycle2.getCurrentState() != Lifecycle.State.DESTROYED) {
                        try {
                            c2283301EIrTake2.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(c2283301EIrTake2.LIZ.LIZ, c2283301EIrTake2.LJ, c2283301EIrTake2.LIZLLL, false);
                        } catch (RuntimeException e5) {
                            CatcherTrace.reportThrowable(e5, "c.b.a.l.co.tet.lay.liv55", "ruinn", "java/lang/RuntimeException", ProfileManager.VERSION);
                        }
                        Message.obtain(c2283301EIrTake2.LIZ.LIZJ, 0, c2283301EIrTake2).sendToTarget();
                    }
                } catch (InterruptedException e6) {
                    CatcherTrace.reportThrowable(e6, "c.b.a.l.co.tet.lay.liv55", "ruinn", "java/lang/InterruptedException", ProfileManager.VERSION);
                }
            }
        }
    }
}
