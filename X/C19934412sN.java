package X;

import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.AppMonitorProcessHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;

/* renamed from: X.12sN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19934412sN {
    public static boolean LIZ;
    public static long LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static int LJ;
    public static int LJFF;
    public static int LJI;
    public static boolean LJIIIIZZ;
    public static Disposable LJIIIZ;
    public static Disposable LJIIJJI;
    public static boolean LJIIL;
    public static String LJII = "";
    public static final C19934712sQ LJIIJ = C19934712sQ.a;
    public static final C19934812sR LJIILIIL = C19934812sR.a;

    public static void LIZ() {
        AppMonitorProcessHelper processHelper;
        Observable<Boolean> observableLJ;
        if (LJIIJJI == null && !LJIIL && (processHelper = AppMonitor.INSTANCE.getProcessHelper()) != null && (observableLJ = processHelper.LJ()) != null) {
            LJIIL = true;
            if (LJIIJJI == null) {
                LJIIJJI = observableLJ.subscribe(LJIILIIL);
            }
        }
    }

    public static void LIZIZ(final boolean z) {
        Boolean boolValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAppForegroundBackgroundSwitch isBackground:");
        sb.append(z);
        sb.append(" AppMonitor.isAppBackground():");
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        sb.append(appMonitor.isAppBackground());
        sb.append(" isProcessAppForeground:");
        AppMonitorProcessHelper processHelper = appMonitor.getProcessHelper();
        if (processHelper != null) {
            boolValueOf = Boolean.valueOf(processHelper.LJI());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C20011913Bq.LIZIZ(100L, new Runnable() { // from class: X.12sO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final boolean z2 = z;
                final long j = jCurrentTimeMillis;
                C19946012uF.LIZ(new Runnable() { // from class: X.12sL
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Removed duplicated region for block: B:87:0x023c  */
                    /* JADX WARN: Removed duplicated region for block: B:93:0x026a  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void run() throws org.json.JSONException {
                        /*
                            Method dump skipped, instructions count: 910
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC19934212sL.run():void");
                    }
                });
            }
        });
    }
}
