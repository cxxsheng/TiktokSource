package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.02Nj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C620402Nj implements InterfaceC620502Nk {
    @Override // X.InterfaceC620502Nk
    public final void report(String spaceName, Map<String, String> fields) {
        Intrinsics.checkNotNullParameter(spaceName, "spaceName");
        Intrinsics.checkNotNullParameter(fields, "fields");
        try {
            JSONObject jSONObject = new JSONObject();
            for (String str : fields.keySet()) {
                jSONObject.put(str, fields.get(str));
            }
            TerminalMonitor.monitorDuration(spaceName, new JSONObject().put("duration", 0), jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wa.wav2.ter5", "r", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
