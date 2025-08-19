package X;

import android.os.SystemClock;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.1GOi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2335731GOi extends C02K2 {
    public CallbackRunnable _d_p;
    public final /* synthetic */ long a;
    public final /* synthetic */ View b;
    public final /* synthetic */ AbstractC2335681GOd c;

    @Override // X.C02K1
    public final void LIZ() {
        C2335831GOs c2335831GOsLIZIZ = C2335831GOs.LIZIZ();
        long jUptimeMillis = SystemClock.uptimeMillis() - this.a;
        c2335831GOsLIZIZ.getClass();
        try {
            new JSONObject().put("cost", jUptimeMillis);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ad.adtracker.mon.bas12", "generateCostObj", "java/lang/Throwable", ProfileManager.VERSION);
        }
        C1GOZ.LIZ();
        C2335721GOh.LJIIJJI().LIZLLL.onTrackEvent(this.b, this.c);
    }

    public C2335731GOi(long j, View view, AbstractC2335681GOd abstractC2335681GOd) {
        this.a = j;
        this.b = view;
        this.c = abstractC2335681GOd;
    }
}
