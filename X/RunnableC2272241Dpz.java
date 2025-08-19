package X;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Objects;

/* renamed from: X.1Dpz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class RunnableC2272241Dpz implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ long a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ C2272231Dpy d;

    @Override // java.lang.Runnable
    public final void run() {
        long jUptimeMillis = this.a - (SystemClock.uptimeMillis() - this.b);
        for (long j = this.c; C2272231Dpy.LJII.size() > 0 && j > 0 && C2272231Dpy.LJII.peek().LIZLLL - C2272231Dpy.LJII.peek().LIZJ < jUptimeMillis; j--) {
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            C2272231Dpy c2272231Dpy = this.d;
            C2272201Dpv c2272201DpvPoll = C2272231Dpy.LJII.poll();
            Objects.requireNonNull(c2272201DpvPoll);
            c2272231Dpy.getClass();
            try {
                int i = c2272201DpvPoll.LJ;
                if (i == C2272231Dpy.LJIILL) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(c2272201DpvPoll.LIZIZ);
                } else if (i == C2272231Dpy.LJIILLIIL) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(c2272201DpvPoll.LIZIZ);
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ap.lau.lau17", "int1lolib", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
            jUptimeMillis -= SystemClock.uptimeMillis() - jUptimeMillis2;
        }
    }

    public RunnableC2272241Dpz(C2272231Dpy c2272231Dpy, long j, long j2, int i) {
        this.d = c2272231Dpy;
        this.a = j;
        this.b = j2;
        this.c = i;
    }
}
