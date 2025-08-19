package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18NH, reason: invalid class name */
/* loaded from: classes40.dex */
public abstract class C18NH {
    public C18NG LIZ;

    public abstract String LIZJ();

    public abstract void LIZLLL();

    public abstract List<AbstractC21287518Cg> LJ();

    public final void LIZIZ() {
        final C18NG c18ng = this.LIZ;
        if (c18ng != null) {
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.13Ho
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C18NH c18nh = this.a;
                        C18NG c18ng2 = c18ng;
                        c18nh.getClass();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        c18ng2.LIZIZ(linkedHashMap);
                        c18nh.LIZLLL();
                        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", c18nh.LIZJ(), null, null, null, null, null, 124));
                        c1570200qr1LIZ.LJIILIIL.LIZ(linkedHashMap);
                        c1570200qr1LIZ.LIZIZ();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.log.AbsTracer$end$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                    }
                }
            });
        }
        this.LIZ = null;
    }

    public final void LJFF(C18NI c18ni) {
        if (this.LIZ != null) {
            return;
        }
        if (c18ni == null) {
            c18ni = new C18NI();
        }
        this.LIZ = new C18NG(c18ni, LJ());
    }

    public final void LIZ(C21288218Cn tracePoint) {
        Intrinsics.checkNotNullParameter(tracePoint, "tracePoint");
        C18NG c18ng = this.LIZ;
        if (c18ng != null) {
            c18ng.LIZ(tracePoint);
            SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
            String strLIZJ = LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(tracePoint.LIZ);
            sb.append(": ");
            sb.append(tracePoint.LIZ());
            splashAdLogger.i(strLIZJ, StringBuilderCache.release(sb));
        }
    }
}
