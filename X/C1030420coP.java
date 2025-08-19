package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0coP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030420coP {
    public static volatile C1030420coP LJII;
    public final TransmitHandler LIZ;
    public Aweme LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public Runnable LJFF;
    public RunnableC1030430coQ LJI;

    public C1030420coP() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PlayVideoHelper_<init>_mMainHandler");
        this.LIZ = transmitHandler;
    }

    public static C1030420coP LIZJ() {
        if (LJII == null) {
            synchronized (C1030420coP.class) {
                if (LJII == null) {
                    LJII = new C1030420coP();
                }
            }
        }
        return LJII;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0coQ, java.lang.Runnable] */
    public final void LIZLLL(int i) {
        this.LIZJ = i;
        if (i == this.LIZLLL) {
            ?? r1 = new Runnable() { // from class: X.0coQ
                public CallbackRunnable _d_p;
                public final Aweme a;
                public long b;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a == this.c.LIZIZ) {
                        long currentPosition = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
                        if (currentPosition < 0) {
                            currentPosition = 0;
                        }
                        C1030420coP c1030420coP = this.c;
                        if (currentPosition >= c1030420coP.LJ || (currentPosition < this.b && c1030420coP.LIZJ > 0)) {
                            Runnable runnable = c1030420coP.LJFF;
                            if (runnable != null) {
                                try {
                                    runnable.run();
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.PlayVideoHelper", "invokeRunnable", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                            }
                            this.c.LJFF = null;
                            return;
                        }
                        this.b = currentPosition;
                        c1030420coP.LIZ.postDelayed(this, 1000L);
                    }
                }

                {
                    this.a = this.c.LIZIZ;
                }
            };
            this.LJI = r1;
            this.LIZ.post(r1);
        }
    }

    public static long LIZIZ(Aweme aweme) {
        long duration = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration();
        if (duration > 0) {
            return duration;
        }
        if (aweme != null && aweme.getVideo() != null && aweme.getVideo().getDuration() > 0) {
            return aweme.getVideo().getDuration();
        }
        return 1L;
    }

    public final void LIZ(int i, Runnable runnable) {
        Aweme aweme = this.LIZIZ;
        if (aweme == null) {
            return;
        }
        long jLIZIZ = LIZIZ(aweme);
        long j = i;
        this.LIZLLL = (int) (j / jLIZIZ);
        this.LJ = (int) (j % jLIZIZ);
        this.LJFF = runnable;
        LIZLLL(0);
    }
}
