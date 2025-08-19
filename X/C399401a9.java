package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONObject;

/* renamed from: X.01a9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C399401a9 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i) {
        try {
            TerminalMonitor.monitorStatusRate("ugc_publish_task_success_rate", i, new JSONObject());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.ugc10", "mopub", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
