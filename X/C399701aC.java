package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONObject;

/* renamed from: X.01aC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C399701aC {
    public static final void LIZ(int i) {
        long j = i;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", j);
            TerminalMonitor.monitorDuration("image_collection_publish_duration", new JSONObject().put("duration", 0), jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.pub6.ima5.ima83", "mopubdu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
