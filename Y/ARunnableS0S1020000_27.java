package Y;

import X.C1258760ikh;
import X.C1260540inZ;
import X.C1260770inw;
import X.C1260810io0;
import X.C1261240ioh;
import X.InterfaceC1260750inu;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jarvis.trace.fps.JankFrameCollector;
import com.bytedance.jarvis.trace.fps.JankFrameMonitorConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.ColdBootLoggerLancet;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes21.dex */
public class ARunnableS0S1020000_27 implements Runnable {
    public final int $t;
    public String s0;
    public boolean z1;
    public boolean z2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS0S1020000_27 aRunnableS0S1020000_27) {
        String str = aRunnableS0S1020000_27.s0;
        boolean z = aRunnableS0S1020000_27.z1;
        boolean z2 = aRunnableS0S1020000_27.z2;
        try {
            C1258760ikh c1258760ikh = C1258760ikh.k;
            c1258760ikh.g = str;
            c1258760ikh.h = String.valueOf(z);
            c1258760ikh.i = String.valueOf(z2);
            c1258760ikh.j = ColdBootLoggerLancet.getPhase();
            c1258760ikh.LJIILLIIL();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.app24.AwemeApplicationImpl$4", "lambda$onReport$0", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static final void run$0(ARunnableS0S1020000_27 aRunnableS0S1020000_27) {
        String str = aRunnableS0S1020000_27.s0;
        boolean z = aRunnableS0S1020000_27.z1;
        boolean z2 = aRunnableS0S1020000_27.z2;
        C1260770inw c1260770inw = C1260770inw.LIZJ;
        c1260770inw.getClass();
        C1260540inZ c1260540inZ = C1260540inZ.LIZIZ;
        C1260810io0 c1260810io0 = C1260770inw.LIZIZ;
        JankFrameCollector jankFrameCollector = JankFrameCollector.INSTANCE;
        jankFrameCollector.setMonitorMarker(c1260810io0);
        jankFrameCollector.setJankListener(c1260770inw.LIZ);
        JankFrameMonitorConfig jankFrameMonitorConfig = c1260540inZ.LIZ;
        if (jankFrameMonitorConfig != null && jankFrameMonitorConfig.isOpen()) {
            jankFrameCollector.start();
        }
        new InterfaceC1260750inu() { // from class: X.0inv
            @Override // X.InterfaceC1260750inu
            public final int getFrameDropLevel() {
                return -1;
            }

            @Override // X.InterfaceC1260750inu
            public final void onFrameEnd(C1260800inz c1260800inz) {
            }

            {
                new AtomicBoolean();
            }
        }.getClass();
        C1261240ioh.LIZ("FpsMonitor not open", new Object[0]);
        ThreadPoolHelper.getDefaultExecutor().execute(new ARunnableS0S1020000_27(str, z, z2, 1));
    }

    public ARunnableS0S1020000_27(String str, boolean z, boolean z2, int i) {
        this.$t = i;
        this.s0 = str;
        this.z1 = z;
        this.z2 = z2;
    }
}
