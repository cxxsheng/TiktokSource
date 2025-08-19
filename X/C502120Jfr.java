package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONObject;

/* renamed from: X.0Jfr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C502120Jfr {
    public static void LIZ() {
        boolean zIsAppBackGround = ActivityStack.isAppBackGround();
        try {
            TerminalMonitor.monitorStatusRate("surface_view_close", zIsAppBackGround ? 1 : 0, new JSONObject());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.avs4", "mosurvclo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZIZ() {
        boolean zIsAppBackGround = ActivityStack.isAppBackGround();
        try {
            TerminalMonitor.monitorStatusRate("surface_view_open", zIsAppBackGround ? 1 : 0, new JSONObject());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.avs4", "mosurvop", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
