package X;

import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.List;

/* renamed from: X.13Lr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20038013Lr {
    public static final String LJIILLIIL = ABManager.getInstance().getStringValue(true, "power_report_policy", 31744, "");
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public List<String> LJI;
    public C1281950jM6 LJII;
    public C199976136d LJIIIIZZ;
    public final HandlerC20155613mx LJIIIZ;
    public int LJIILIIL;
    public C20155713my LJIIJ = null;
    public Context LJIIJJI = null;
    public boolean LJIIL = false;
    public int LJIILJJIL = 0;
    public Keva LJIILL = null;

    public final void LIZIZ() {
        if (this.LJFF > 0) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            this.LJIIJJI = applicationContext;
            if (!this.LIZIZ && !this.LIZJ) {
                C1281950jM6 c1281950jM6LIZ = C1282060jMH.LIZ(applicationContext);
                c1281950jM6LIZ.start();
                this.LJII = c1281950jM6LIZ;
            } else if (C20153713me.LIZLLL()) {
                C1281950jM6 c1281950jM6LIZ2 = C1282060jMH.LIZ(this.LJIIJJI);
                c1281950jM6LIZ2.start();
                this.LJII = c1281950jM6LIZ2;
                this.LJIIIIZZ = C199978136f.LIZJ(this.LJIIJJI).LIZ(new InterfaceC199983136k() { // from class: X.136i
                    @Override // X.InterfaceC199983136k
                    public final void LIZ(C199979136g c199979136g) {
                    }

                    @Override // X.InterfaceC199983136k
                    public final C199975136c getConfig() {
                        C136X c136x = new C136X(60000, false);
                        c136x.LIZJ = true;
                        c136x.LIZLLL = true;
                        return c136x.LIZ();
                    }
                });
            } else {
                C1281970jM8 c1281970jM8 = new C1281970jM8();
                c1281970jM8.LIZJ = true;
                C1281950jM6 c1281950jM6LIZIZ = C1282060jMH.LIZIZ(this.LJIIJJI, c1281970jM8);
                c1281950jM6LIZIZ.start();
                this.LJII = c1281950jM6LIZIZ;
            }
            this.LJIIJ = new C20155713my(this);
            C20152713mU.LJI().LJIIIIZZ(this.LJIIIZ);
            this.LJIILL = Keva.getRepo("power_logger");
        }
    }

    public static LocalDateTime LIZ(long j) {
        LocalDateTime localDateTimeTruncatedTo = null;
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                localDateTimeTruncatedTo = LocalDateTime.ofInstant(Instant.ofEpochMilli(j), ZoneId.systemDefault()).truncatedTo(ChronoUnit.HOURS);
                return localDateTimeTruncatedTo;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.app1.pow2", "gnea2houdati", "java/lang/Exception", ProfileManager.VERSION);
        }
        return localDateTimeTruncatedTo;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C20038013Lr(android.os.Looper r15) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20038013Lr.<init>(android.os.Looper):void");
    }
}
