package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONObject;

/* renamed from: X.0H1H, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0H1H implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0H1G a;

    @Override // java.lang.Runnable
    public final void run() {
        final C0H12 c0h12;
        try {
            C0H1J c0h1j = this.a.LIZLLL;
            c0h1j.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c0h1j.LIZ);
            sb.append("/video/live/qos/v2/ipSettings");
            c0h12 = new C0H12(new JSONObject(c0h1j.LIZIZ.executeGet(C0H1J.LIZ(StringBuilderCache.release(sb), c0h1j.LIZJ))));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.optimizer.l.sd.ba.LiveSettingsApi$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            c0h12 = null;
        }
        this.a.LIZIZ.post(new Runnable() { // from class: X.0H1F
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final C0H1G c0h1g = this.b.a;
                c0h1g.LJFF = false;
                C0H12 c0h122 = c0h12;
                if (c0h122 == null) {
                    int i = c0h1g.LJI + 1;
                    c0h1g.LJI = i;
                    if (i > c0h1g.LJIIIIZZ) {
                        return;
                    }
                    long j = c0h1g.LJII;
                    QmiHandler.removeCallbacksAndMessages2(c0h1g.LIZIZ, null);
                    c0h1g.LIZIZ.postDelayed(new Runnable() { // from class: X.0H1E
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c0h1g.LIZ();
                        }
                    }, j);
                    return;
                }
                c0h1g.LJI = 0;
                c0h1g.LJ = c0h122;
                Iterator it = ((HashSet) c0h1g.LIZ).iterator();
                while (it.hasNext()) {
                    ((C0H1A) it.next()).LIZ(this.b.a.LJ);
                }
            }
        });
    }

    public C0H1H(C0H1G c0h1g) {
        this.a = c0h1g;
    }
}
