package X;

import Y.ACallableS389S0100000_1;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.concurrent.Callable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import org.json.JSONObject;

/* renamed from: X.03DF, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03DF {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(Effect effect) {
        Task.call(new ACallableS389S0100000_1(effect, 46), ThreadPoolHelper.getBackgroundExecutor());
    }

    @JvmStatic
    public static final void LIZ(final Effect effect, final long j) {
        Task.call(new Callable() { // from class: X.03DE
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String effectId;
                Effect effect2 = effect;
                long j2 = j;
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (effect2 != null) {
                        effectId = effect2.getEffectId();
                    } else {
                        effectId = null;
                    }
                    jSONObject.put("effect_id", effectId);
                    jSONObject.put("time", j2);
                    TerminalMonitor.monitorStatusRate("tc_fetch_effect", 1, jSONObject);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    return null;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.tc.mon.TCMonitorHelper$monitorDownloadEffectFailed$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return null;
                }
            }
        }, ThreadPoolHelper.getBackgroundExecutor());
    }

    @JvmStatic
    public static final void LIZJ(final long j, final Effect effect, final boolean z) {
        Task.call(new Callable() { // from class: X.03DG
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String effectId;
                int i;
                Effect effect2 = effect;
                long j2 = j;
                boolean z2 = z;
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (effect2 != null) {
                        effectId = effect2.getEffectId();
                    } else {
                        effectId = null;
                    }
                    jSONObject.put("effect_id", effectId);
                    jSONObject.put("time", j2);
                    if (z2) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    jSONObject.put("cache", i);
                    TerminalMonitor.monitorStatusRate("tc_fetch_effect", 0, jSONObject);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    return null;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.tc.mon.TCMonitorHelper$monitorDownloadEffectSuccess$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return null;
                }
            }
        }, ThreadPoolHelper.getBackgroundExecutor());
    }
}
