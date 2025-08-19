package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS7S0100200_16;
import org.json.JSONObject;

/* renamed from: X.0QQM, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QQM implements Function3<Integer, Integer, String, Unit> {
    public long a = -1;
    public long b = -1;

    @Override // kotlin.jvm.functions.Function3
    public final Unit invoke(Integer num, Integer num2, String str) {
        int iIntValue = num.intValue();
        int iIntValue2 = num2.intValue();
        if (iIntValue == 1060) {
            if (iIntValue2 == 1) {
                this.b = System.currentTimeMillis();
            } else if (iIntValue2 == 2) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = this.b;
                long j2 = jCurrentTimeMillis - j;
                long j3 = j - this.a;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("te_onstop_time", this.a);
                    jSONObject.put("te_call_func_cost", j3);
                    jSONObject.put("te_closed_cost", j2);
                    TerminalMonitor.monitorStatusRate("vesdk_event_mic_close", 1, jSONObject);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.sto39", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                CreativeMonitorExperiment.LJII("vesdk_event_mic_close", new ALambdaS7S0100200_16(this, j3, j2, 2));
                C530450KkS c530450KkS = C530450KkS.LIZIZ;
                C1G59.LIZLLL(c530450KkS, "te_onstop_time", String.valueOf(this.a));
                C1G59.LIZLLL(c530450KkS, "te_call_func_cost", String.valueOf(j3));
                C1G59.LIZLLL(c530450KkS, "te_closed_cost", String.valueOf(j2));
            }
        }
        return Unit.INSTANCE;
    }
}
