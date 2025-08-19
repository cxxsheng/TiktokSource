package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.base.Throwables;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Jji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504510Jji {
    @JvmStatic
    public static final void LIZIZ(String serviceName) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        try {
            TerminalMonitor.monitorStatusRate(serviceName, 0, new JSONObject());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.vec1.cov8", "moimupsuc", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void LIZ(String serviceName, Throwable t2) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(t2, "t");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, Throwables.getStackTraceAsString(t2));
            TerminalMonitor.monitorStatusRate(serviceName, 1, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.vec1.cov8", "moimupfa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
