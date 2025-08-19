package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.TimeUnit;

/* renamed from: X.13Mp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20040413Mp extends AbstractC20040313Mo {
    public AbstractC20040313Mo LIZIZ;
    public AbstractC20040313Mo LIZJ;

    @Override // X.AbstractC20040313Mo
    public final int LIZIZ() {
        return this.LIZIZ.LIZIZ();
    }

    @Override // X.AbstractC20040313Mo
    public final boolean LIZLLL() {
        return this.LIZIZ.LIZLLL();
    }

    @Override // X.AbstractC20040313Mo
    public final void LIZJ(int i) {
        this.LIZIZ.LIZJ(i);
    }

    public C20040413Mp(int i) {
        super(i);
        this.LIZIZ = AbstractC20040313Mo.LIZ(i);
        this.LIZJ = AbstractC20040313Mo.LIZ(1);
    }

    public final void LJI(int i) {
        if (this.LIZIZ.LIZIZ() != i) {
            this.LIZJ = this.LIZIZ;
            this.LIZIZ = AbstractC20040313Mo.LIZ(i);
        }
    }

    @Override // X.AbstractC20040313Mo
    public final void LJFF(int i) {
        try {
            this.LIZIZ.LJFF(i);
        } catch (IllegalMonitorStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ut.abl1", "unl1", "java/lang/IllegalMonitorStateException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            try {
                this.LIZJ.LJFF(i);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.tt.ut.abl1", "unl1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
    }

    @Override // X.AbstractC20040313Mo
    public final boolean LJ(long j, TimeUnit timeUnit) {
        return this.LIZIZ.LJ(j, timeUnit);
    }
}
