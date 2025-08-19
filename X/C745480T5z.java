package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONObject;

/* renamed from: X.0T5z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745480T5z {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(long j, boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 1;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", j);
            TerminalMonitor.monitorStatusRate("image_template_apply_tpl", i, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ima1.ut.ter4", "moimtemapp1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZIZ(long j, boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 1;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", j);
            TerminalMonitor.monitorStatusRate("image_template_panel_load", i, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ima1.ut.ter4", "moimtemlilo", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
