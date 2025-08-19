package X;

import O.O;
import Y.ARunnableS388S0100000_52;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1ICz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2383741ICz {
    public static volatile C2383741ICz LJJIJL;
    public static final AtomicInteger LJJIJLIJ = new AtomicInteger(0);
    public MessageQueue LIZIZ;
    public Object LIZJ;
    public int LIZLLL;
    public C2383711ICw LJFF;
    public C1F16 LJI;
    public volatile TransmitHandler LJIIIIZZ;
    public Method LJJIFFI;
    public Method LJJII;
    public long LJJIIJ;
    public long LJJIIJZLJL;
    public final C2383731ICy LJJIJIL;
    public final C02QC LIZ = new C02QC();
    public volatile boolean LJ = false;
    public volatile boolean LJII = false;
    public volatile long LJIIIZ = -1;
    public volatile long LJIIJ = 0;
    public volatile long LJIIJJI = 0;
    public long LJIIL = 10;
    public int LJIILIIL = 0;
    public long LJIILJJIL = 0;
    public double LJIILL = 1.0d;
    public float LJIILLIIL = 1.0f;
    public long LJIIZILJ = 2000000000;
    public boolean LJIJ = false;
    public boolean LJIJI = true;
    public volatile int LJIJJ = -1;
    public volatile long LJIJJLI = -1;
    public volatile long LJIL = -1;
    public volatile boolean LJJ = false;
    public final C1ID3 LJJI = new C1ID3();
    public TransmitHandler LJJIII = null;
    public boolean LJJIIZ = false;
    public final C1ID0 LJJIIZI = new Choreographer.FrameCallback() { // from class: X.1ID0
        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j) {
            C2383741ICz c2383741ICz = this.a;
            if (c2383741ICz.LJJI.LIZJ()) {
                C1ID3 c1id3 = c2383741ICz.LJJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("do frame ");
                sb.append(j);
                String strRelease = StringBuilderCache.release(sb);
                if (c1id3.LIZJ()) {
                    c1id3.LIZIZ.v(strRelease);
                }
            }
            if (c2383741ICz.LJIIL > 0 && c2383741ICz.LJIIIZ > 0) {
                long j2 = j - c2383741ICz.LJIIIZ;
                if (j2 > 0) {
                    int i = c2383741ICz.LJIILIIL;
                    if (i < c2383741ICz.LJIIL) {
                        c2383741ICz.LJIILIIL = i + 1;
                    }
                    long j3 = c2383741ICz.LJIILJJIL;
                    c2383741ICz.LJIILJJIL = ((j3 * (r7 - 1)) + j2) / c2383741ICz.LJIILIIL;
                    c2383741ICz.LJIIJ = c2383741ICz.LJIIJJI + c2383741ICz.LJIILJJIL;
                    if (c2383741ICz.LJJI.LIZJ()) {
                        C1ID3 c1id32 = c2383741ICz.LJJI;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Dynamic Interval update : ");
                        sb2.append(c2383741ICz.LJIILJJIL);
                        sb2.append("; new frame duration : ");
                        sb2.append(j2);
                        c1id32.LIZ("FWatchDog", StringBuilderCache.release(sb2));
                    }
                }
            }
            c2383741ICz.LJIIIZ = j;
            if (c2383741ICz.LJII(c2383741ICz.LJIJJ)) {
                c2383741ICz.LJIJJ = -1;
            }
            if (this.a.LJ) {
                Choreographer.getInstance().postFrameCallback(this.a.LJJIIZI);
            }
        }
    };
    public final ARunnableS388S0100000_52 LJJIJ = new ARunnableS388S0100000_52(this, 14);
    public final ARunnableS388S0100000_52 LJJIJIIJI = new ARunnableS388S0100000_52(this, 15);
    public final ARunnableS388S0100000_52 LJJIJIIJIL = new ARunnableS388S0100000_52(this, 16);

    public static C2383741ICz LJ() {
        if (LJJIJL == null) {
            synchronized (C2383741ICz.class) {
                if (LJJIJL == null) {
                    LJJIJL = new C2383741ICz();
                }
            }
        }
        return LJJIJL;
    }

    public final Handler LJFF() {
        if (this.LJJIII == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "FWatchDog_getMainHandler_mMainHandler");
            this.LJJIII = transmitHandler;
        }
        return this.LJJIII;
    }

    public final Object LIZLLL() {
        if (this.LIZJ == null) {
            try {
                this.LIZJ = new C623502Oo(Choreographer.getInstance()).LIZLLL("mDisplayEventReceiver", new Class[0]).LIZ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.fw.fwa", "gdis1erec4", "java/lang/Exception", ProfileManager.VERSION);
                this.LJJI.LIZIZ(e.getMessage());
            }
        }
        return this.LIZJ;
    }

    public final MessageQueue LJI() {
        if (this.LIZIZ == null) {
            try {
                this.LIZIZ = (MessageQueue) new C623502Oo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).LIZLLL("mQueue", new Class[0]).LIZ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.fw.fwa", "gmequ", "java/lang/Exception", ProfileManager.VERSION);
                this.LJJI.LIZIZ(e.getMessage());
            }
        }
        return this.LIZIZ;
    }

    public final void LJIIIZ() {
        try {
            this.LJII = false;
            C1F16 c1f16 = this.LJI;
            if (c1f16 != null) {
                c1f16.quitSafely();
                this.LJI = null;
            }
            if (this.LJIIIIZZ != null) {
                QmiHandler.removeCallbacks2(this.LJIIIIZZ, this.LJJIJIL);
                this.LJIIIIZZ = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.fw.fwa", "stopWorkHandlerThread", "java/lang/Exception", ProfileManager.VERSION);
            this.LJJI.LIZIZ(e.getMessage());
        }
    }

    public final void LJIIJ() {
        try {
            C2383711ICw c2383711ICw = this.LJFF;
            if (c2383711ICw != null) {
                c2383711ICw.x = true;
                this.LJFF.interrupt();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.fw.fwa", "stoworth", "java/lang/Exception", ProfileManager.VERSION);
            this.LJJI.LIZIZ(e.getMessage());
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.1ID0] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.1ICy] */
    public C2383741ICz() {
        new C1ID4() { // from class: X.1GKL
            @Override // X.C1ID4
            public final void LIZ(Map<String, String> map) {
            }

            @Override // X.C1ID4
            public final void d(String str, String str2) {
            }

            @Override // X.C1ID4
            public final void e(String str) {
            }

            @Override // X.C1ID4
            public final void v(String str) {
            }

            @Override // X.C1ID4
            public final void w() {
            }
        };
        this.LJJIJIL = new RunnableC2383721ICx(this.LJIILL, this.LJIILLIIL) { // from class: X.1ICy
            public CallbackRunnable _d_p;

            @Override // X.RunnableC2383721ICx, java.lang.Runnable
            public final void run() {
                TransmitHandler transmitHandler;
                try {
                    super.run();
                    if (this.d.LJII && (transmitHandler = this.d.LJIIIIZZ) != null) {
                        transmitHandler.postDelayed(this.d.LJJIJIL, this.a);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.fw.FWatchDog$3", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    this.d.LJJI.LIZIZ(O.C("timerMonitorRunnable error ", e.getMessage()));
                }
            }
        };
    }

    public final void LIZ() {
        try {
            this.LJJI.LIZ("FWatchDog", "check and remove invalidate barrier!");
            MessageQueue messageQueueLJI = LJI();
            if (messageQueueLJI != null) {
                for (Message message = (Message) new C623502Oo(messageQueueLJI).LIZLLL("mMessages", new Class[0]).LIZ; message != null; message = (Message) new C623502Oo(message).LIZLLL("next", new Class[0]).LIZ) {
                    if (message.getWhen() <= 1) {
                        if (message.getTarget() == null) {
                            LJII(message.arg1);
                        }
                    } else {
                        return;
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.fw.fwa", "chandreminv6bar1", "java/lang/Exception", ProfileManager.VERSION);
            this.LJJI.LIZIZ(O.C("check invalidate barrier error! ", e.getMessage()));
        }
    }

    public final int LIZIZ(Object obj) throws SecurityException {
        if (this.LJIJI) {
            if (this.LJJIFFI == null) {
                try {
                    Method methodLJI = new C623502Oo(obj).LJI("postSyncBarrier", new Class[]{Long.class});
                    this.LJJIFFI = methodLJI;
                    if (methodLJI != null) {
                        methodLJI.setAccessible(true);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.fw.fwa", "doPostSyncBarrierMethod", "java/lang/Exception", ProfileManager.VERSION);
                    this.LJJI.LIZIZ("getPostSyncBarrierMethod error!");
                }
            }
            Method method = this.LJJIFFI;
            if (method != null) {
                return ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{1L})).intValue();
            }
            return -1;
        }
        return ((Integer) new C623502Oo(obj).LIZIZ("postSyncBarrier", new Class[]{Long.class}, 1L).LIZ).intValue();
    }

    public final boolean LJII(int i) {
        MessageQueue messageQueueLJI;
        if (i >= 0) {
            try {
                messageQueueLJI = LJI();
                if (messageQueueLJI != null) {
                    try {
                        LIZJ(i, messageQueueLJI);
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.b.fw.fwa", "remsybar1", "java/lang/Exception", ProfileManager.VERSION);
                        try {
                            C02QC c02qc = this.LIZ;
                            if (c02qc.LJFF == null) {
                                c02qc.LJFF = c02qc.LIZLLL(MessageQueue.class, "removeSyncBarrier", Integer.class);
                            }
                            Method method = c02qc.LJFF;
                            if (method != null && messageQueueLJI != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, messageQueueLJI, new Object[]{Integer.valueOf(i)});
                                C1ID3 c1id3 = this.LJJI;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("remove a barrier, token : ");
                                sb.append(i);
                                c1id3.LIZIZ(StringBuilderCache.release(sb));
                                return true;
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.fw.fwa", "remsybar1", "java/lang/Exception", ProfileManager.VERSION);
                            this.LJJI.LIZIZ("remove barrier error!");
                        }
                        return false;
                    }
                }
                C1ID3 c1id32 = this.LJJI;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("remove a barrier, token : ");
                sb2.append(i);
                c1id32.LIZIZ(StringBuilderCache.release(sb2));
                return true;
            } catch (Exception e3) {
                e = e3;
                messageQueueLJI = null;
            }
        }
        return false;
    }

    public final void LJIIIIZZ(int i) {
        if (i < 0) {
            return;
        }
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            if (this.LIZLLL != i || !this.LJ) {
                return;
            }
            this.LJ = false;
            this.LJJI.LIZ("FWatchDog", "stopWatchDog");
            if (this.LJIJ) {
                LJIIIZ();
            } else {
                LJIIJ();
            }
            Choreographer.getInstance().removeFrameCallback(this.LJJIIZI);
            QmiHandler.removeCallbacks2(LJFF(), this.LJJIJ);
            QmiHandler.removeCallbacks2(LJFF(), this.LJJIJIIJI);
            QmiHandler.removeCallbacks2(LJFF(), this.LJJIJIIJIL);
            LJII(this.LJIJJ);
            LIZ();
            this.LJIIIZ = -1L;
            this.LJIILJJIL = 0L;
            this.LJIILIIL = 0;
            this.LJIIL = 10L;
            this.LJIJJLI = -1L;
            this.LJIJJ = -1;
            this.LJIL = -1L;
            this.LJJ = false;
            this.LJFF = null;
            this.LJJIII = null;
            this.LJJIIZ = false;
            return;
        }
        throw new IllegalThreadStateException("FWatchDog must stop from mainThread!");
    }

    public final void LIZJ(int i, Object obj) throws SecurityException {
        if (this.LJIJI) {
            if (this.LJJII == null) {
                try {
                    Method methodLJI = new C623502Oo(obj).LJI("removeSyncBarrier", new Class[]{Integer.class});
                    this.LJJII = methodLJI;
                    if (methodLJI != null) {
                        methodLJI.setAccessible(true);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.fw.fwa", "doRemoveSyncBarrierMethod", "java/lang/Exception", ProfileManager.VERSION);
                    this.LJJI.LIZIZ("getRemoveSyncBarrierMethod error!");
                }
            }
            Method method = this.LJJII;
            if (method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{Integer.valueOf(i)});
                return;
            }
            return;
        }
        new C623502Oo(obj).LIZIZ("removeSyncBarrier", new Class[]{Integer.class}, Integer.valueOf(i));
    }
}
