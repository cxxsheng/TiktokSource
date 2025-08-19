package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONObject;

/* renamed from: X.0Giz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C427620Giz {
    public static void LIZ() {
        try {
            TerminalMonitor.monitorStatusRate("edit_auto_show_template_success", 0, new JSONObject());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.cut1.mon.sma21", "rautstem", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZIZ(long j) {
        if (j < 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        C1G59.LJIILIIL(C433190Gry.LIZIZ, "reportShowTemplateTimeCost: cost " + jCurrentTimeMillis);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("cost_time", jCurrentTimeMillis);
            TerminalMonitor.monitorStatusRate("edit_auto_show_template_cost", 0, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.cut1.mon.sma21", "rautstemticos", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
