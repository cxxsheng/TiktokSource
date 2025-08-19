package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitor;

/* renamed from: X.0s27, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1615520s27 {
    public static final LiveTracingMonitor.EventModule LIZIZ = LiveTracingMonitor.EventModule.ACTIVITY;
    public final boolean LIZ;

    public C1615520s27(boolean z) {
        this.LIZ = z;
    }

    public final void LIZ(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C944720aaB c944720aaB = new C944720aaB("ttlive_live_load_interactive_banner", LIZIZ);
        c944720aaB.LJIIIZ(jCurrentTimeMillis - 0);
        AnonymousClass0701.LJIIIIZZ().LJIILL();
        c944720aaB.LJIILIIL(-1);
        c944720aaB.LIZJ(String.valueOf(this.LIZ));
        c944720aaB.LJIIIIZZ(str, "url");
        c944720aaB.LJIIIIZZ("", "msg");
        c944720aaB.LIZ().LIZ();
    }
}
