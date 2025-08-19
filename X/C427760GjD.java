package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0GjD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C427760GjD {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(int i) {
        try {
            TerminalMonitor.monitorStatusRate("poi_multi_style_changestyle_rate", i, new JSONObject());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.st.p.ef.eff7", "mochasty", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZJ(int i) {
        try {
            TerminalMonitor.monitorStatusRate("poi_multi_style_firstload_rate", i, new JSONObject());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.st.p.ef.eff7", "mofirlo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZ(InterfaceC737870SqE shortVideoContext, String str) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        CreativeMonitorExperiment.LJII("edit_locationsticker", new ALambdaS135S1100000_9(shortVideoContext, str, 90));
    }
}
